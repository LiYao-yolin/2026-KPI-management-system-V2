package jp.co.toshiba.ditc.themekpi.service;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.LifeCycle;
import jp.co.toshiba.ditc.themekpi.entity.MajorThemeCategory;
import jp.co.toshiba.ditc.themekpi.entity.Policy;
import jp.co.toshiba.ditc.themekpi.entity.Segment;
import jp.co.toshiba.ditc.themekpi.entity.TechDomain;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.entity.ThemeDivision;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.DitcMemberRepository;
import jp.co.toshiba.ditc.themekpi.repository.LifeCycleRepository;
import jp.co.toshiba.ditc.themekpi.repository.MajorThemeCategoryRepository;
import jp.co.toshiba.ditc.themekpi.repository.PolicyRepository;
import jp.co.toshiba.ditc.themekpi.repository.SegmentRepository;
import jp.co.toshiba.ditc.themekpi.repository.TechDomainRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeDivisionRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.util.StringUtil;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;

/**
 * テーマに関するビジネスロジックを提供するサービスクラス。
 *
 * <p>このサービスクラスは以下の機能を実装する。</p>
 * <ul>
 *  <li>テーマの登録・更新</li>
 *  <li>テーマの削除</li>
 *  <li>テーマ基本情報の選択式項目の取得</li>
 *  <li>テーマ基本情報の取得</li>
 *  <li>テーマ部分情報の取得</li>
 * </ul>
 */
@Transactional
@Retryable(
    value = {
        org.springframework.dao.RecoverableDataAccessException.class,
        java.net.SocketTimeoutException.class,
        java.io.IOException.class,
    }, 
    maxAttempts = 3,
    backoff = @Backoff(delay = 1000, random = true, maxDelay = 1500)
)
@Service
public class ThemeService {
    @Autowired private ThemeRepository themeRepository;
    @Autowired private DitcMemberRepository ditcMemberRepository;
    @Autowired private LifeCycleRepository lifeCycleRepository;
    @Autowired private MajorThemeCategoryRepository majorThemeCategoryRepository;
    @Autowired private PolicyRepository policyRepository;
    @Autowired private SegmentRepository segmentRepository;
    @Autowired private TechDomainRepository techDomainRepository;
    @Autowired private ThemeDivisionRepository themeDivisionRepository;

    /**
     * テーマの基本情報の登録や更新を行う。
     * 
     * @param theme Themeエンティティ
     * @return {@code "/themeKpi/" + encodedThemeId} テーマKPI詳細画面へのリダイレクトURL
     */
    public String registerTheme(Theme theme) {
        validateTheme(theme);
        try {
            if (theme.getDitcMember() != null) {
                String memberName = theme.getDitcMember().getName().replaceAll("\\s|\\u3000", ""); // 全角・半角スペースを除去
                if (memberName.isEmpty()) {
                    theme.setDitcMember(null);
                } else {
                    List<DitcMember> member = ditcMemberRepository.findByName(memberName);
                    if (member != null && !member.isEmpty()) {
                        theme.setDitcMember(member.get(0));
                    } else {
                        DitcMember newMember = new DitcMember();
                        newMember.setName(memberName);
                        DitcMember savedMember = ditcMemberRepository.save(newMember);
                        theme.setDitcMember(savedMember);
                    }
                }
            }
            theme.setCustomId(StringUtil.trimToNull(theme.getCustomId()));
            theme.setName(StringUtil.trimToNull(theme.getName()));
            theme.setOverview(StringUtil.trimToNull(theme.getOverview()));
            theme.setExpectedOutcome(StringUtil.trimToNull(theme.getExpectedOutcome()));
            Theme saved = themeRepository.save(theme);
            if (saved == null || saved.getId() == null) {
                throw new ThemeRegistrationException("テーマの登録に失敗しました。");
            }
            String encodedThemeId = URLEncoder.encode(saved.getId().toString(), "UTF-8");
            return "/themeKpi/" + encodedThemeId;
        } catch (UnsupportedEncodingException e) {
            throw new ThemeRegistrationException("URLエンコードに失敗しました", e);
        } catch (Exception e) {
            throw new ThemeRegistrationException("テーマの登録中にエラーが発生しました", e);
        }
    }

    /**
     * テーマを削除する。
     * JPA cascade設定により、関連するOutcomeKpi、MiddleKpi、KpiTarget、LeadingKpiも自動削除される。
     * 
     * @param themeId テーマID
     */
    public void deleteTheme(Integer themeId) {
        try {
            if (!themeRepository.existsById(themeId)) {
                throw new ThemeNotFoundException("テーマID " + themeId + " のテーマが見つかりません。");
            }
            // cascade設定により関連エンティティも自動削除される
            themeRepository.deleteById(themeId);
        } catch (ThemeNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ThemeRegistrationException("テーマの削除中にエラーが発生しました", e);
        }
    }

    /**
     * テーマ基本情報の選択式項目を取得する。
     * @param fiscalYear 年度
     * @return テーマ基本情報の選択式項目
     */
    public ThemeDropdownAttributesDto getThemeDropdownAttributes(int fiscalYear) {
        // テーマ登録画面用の選択式項目の基本情報を取得してDTOに変換する
        List<TechDomain> techDomain = techDomainRepository.findByYearRange(fiscalYear);
        List<MajorThemeCategory> majorThemeCategory = majorThemeCategoryRepository.findByYearRange(fiscalYear);
        List<ThemeDivision> themeDivision = themeDivisionRepository.findByYearRange(fiscalYear);
        List<Segment> segment = segmentRepository.findByYearRange(fiscalYear);
        List<LifeCycle> lifeCycle = lifeCycleRepository.findByYearRange(fiscalYear);
        List<Policy> policy = policyRepository.findByYearRange(fiscalYear);

        int minYear = Math.min(Math.max(1875, fiscalYear - 5), 2100 - 10);
        List<Integer> fiscalYears = IntStream.rangeClosed(minYear, minYear + 10).boxed().collect(Collectors.toList());

        ThemeDropdownAttributesDto dto = ThemeDropdownAttributesDto.fromAttributesEntities(
            majorThemeCategory,
            segment,
            fiscalYears,
            techDomain,
            lifeCycle,
            themeDivision,
            policy
        );

        return dto;
    }

    /**
     * テーマ基本情報を取得する。
     * 
     * @param themeId テーマID
     * @return テーマ基本情報
     */
    public Theme getTheme(Integer themeId) {
        java.util.Optional<Theme> themeOpt = themeRepository.findById(themeId);
        if (themeOpt.isEmpty()) {
            throw new jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException("テーマID " + themeId + " が見つかりません。");
        }
        return themeOpt.get();
    }

    /**
     * テーマ部分情報を取得する。
     * @param themeId テーマID
     * @return テーマ部分情報
     */
    public ThemeInfoDto getThemeInfo(Integer themeId) {
        Optional<ThemeInfoDto> dtoOpt = themeRepository.getThemeInfoDtoById(themeId);
        if (dtoOpt.isPresent()) {
            return dtoOpt.get();
        } else {
            throw new jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException();
        }
    }

    /**
     * テーマ登録時のバリデーションを行う。
     * @param theme
     * @throws ThemeRegistrationException
     */
    private void validateTheme(Theme theme) throws ThemeRegistrationException {
        try {
            ValidationUtil.validateThemeEntity(theme);
        } catch (IllegalArgumentException e) {
            throw new ThemeRegistrationException(e.getMessage(), e);
        }

        if (theme.getId() != null && !themeRepository.existsById(theme.getId())) {
            throw new ThemeRegistrationException("テーマ（ID：" + theme.getId() + "）は存在しません。");
        }

        int fiscalYear = theme.getFiscalYear();
        if (theme.getTechDomain() != null && !techDomainRepository.isValidForYear(theme.getTechDomain().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択された技術ドメインは" + fiscalYear + "年度において有効ではありません。");
        }
        if (theme.getThemeDivision() != null && !themeDivisionRepository.isValidForYear(theme.getThemeDivision().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択された主担当部門は" + fiscalYear + "年度において有効ではありません。");
        }
        if (theme.getSegment() != null && !segmentRepository.isValidForYear(theme.getSegment().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択されたセグメントは" + fiscalYear + "年度において有効ではありません。");
        }
        if (theme.getMajorThemeCategory() != null && !majorThemeCategoryRepository.isValidForYear(theme.getMajorThemeCategory().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択された大テーマは" + fiscalYear + "年度において有効ではありません。");
        }
        if (theme.getLifeCycle() != null && !lifeCycleRepository.isValidForYear(theme.getLifeCycle().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択されたライフサイクルは" + fiscalYear + "年度において有効ではありません。");
        }
        if (theme.getPolicy() != null && !policyRepository.isValidForYear(theme.getPolicy().getId(), fiscalYear)) {
            throw new ThemeRegistrationException("選択された骨太の方針は" + fiscalYear + "年度において有効ではありません。");
        }
    }
}
