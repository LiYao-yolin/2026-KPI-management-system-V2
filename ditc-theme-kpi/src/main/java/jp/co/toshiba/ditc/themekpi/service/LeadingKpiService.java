package jp.co.toshiba.ditc.themekpi.service;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.exception.LeadingKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.LeadingKpiRepository;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import jp.co.toshiba.ditc.themekpi.util.StringUtil;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;

/**
 * 先行指標に関するビジネスロジックを提供するサービスクラス。
 *
 * <p>このサービスクラスは以下の機能を実装する。</p>
 * <ul>
 *  <li>先行指標の登録</li>
 *  <li>先行指標の実績値更新</li>
 *  <li>先行指標の削除</li>
 *  <li>先行指標部分情報の取得</li>
 *  <li>先行指標実績値の取得</li>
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
public class LeadingKpiService {

    @Autowired private ThemeRepository themeRepository;
    @Autowired private LeadingKpiRepository leadingKpiRepository;

    // Integer themeId; // エラー対策の仮のテーマID。実装の際は削除。
    // Integer middleKpiId; // エラー対策の仮の中間KPI ID。実装の際は削除。
    // Integer leadingKpiId; // エラー対策の仮の先行KPI ID。実装の際は削除。

    /**
     * 先行指標を登録する。
     * @param themeId テーマID
     * @param leadingKpiInfoDto 中間指標部分情報DTO
     * @param proceedResultEditPage 実績値入力画面に遷移するかどうかのフラグ
     * @return {@code "/themeKpi/" + encodedThemeId} もしくは {@code "/themeKpi/" + encodedThemeId + "/leadingKpis/" + encodedLeadingKpiId + "/result"}
     * 
     */
    public String registerLeadingKpi(Integer themeId, LeadingKpiInfoDto leadingKpiInfoDto, boolean proceedResultEditPage) {
        leadingKpiInfoDto.setLeadingKpiDefinition(StringUtil.trimToNull(leadingKpiInfoDto.getLeadingKpiDefinition()));
        leadingKpiInfoDto.setMeasurementItem(StringUtil.trimToNull(leadingKpiInfoDto.getMeasurementItem()));
        leadingKpiInfoDto.setUnit(StringUtil.trimToNull(leadingKpiInfoDto.getUnit()));
        try {
            ValidationUtil.validateLeadingKpiInfoDto(leadingKpiInfoDto);
        } catch (IllegalArgumentException e) {
            throw new ThemeRegistrationException(e.getMessage(), e);
        }
        try {
            LeadingKpi leadingKpi;
            
            // 先行指標IDがあれば取り出し、なければ新規作成（中間指標IDがデータベース上に存在するかどうかのチェックも行う）
            if(leadingKpiInfoDto.getLeadingKpiId() != null){
                Optional<LeadingKpi> leadingKpiOpt = leadingKpiRepository.findById(leadingKpiInfoDto.getLeadingKpiId());
                if (leadingKpiOpt.isPresent()) {
                    leadingKpi = leadingKpiOpt.get();
                } else {
                    throw new LeadingKpiNotFoundException("先行指標ID " + leadingKpiInfoDto.getLeadingKpiId() + " が見つかりません。");
                }
            } else {
                leadingKpi = new LeadingKpi();
                Optional<Theme> themeOpt = themeRepository.findById(themeId);
                if (themeOpt.isPresent()) {
                    leadingKpi.setTheme(themeOpt.get());
                } else {
                    throw new ThemeNotFoundException("テーマID " + themeId + " が見つかりません。");
                }
            }

            // 先行指標のセット
            leadingKpi.setDefinition(leadingKpiInfoDto.getLeadingKpiDefinition());
            leadingKpi.setMeasurementItem(leadingKpiInfoDto.getMeasurementItem());
            leadingKpi.setUnit(leadingKpiInfoDto.getUnit());
            leadingKpi.setBaselineValue(leadingKpiInfoDto.getBaselineValue());
            leadingKpi.setLastYearValue(leadingKpiInfoDto.getLastYearValue());
            leadingKpi.setFirstHalfTarget(leadingKpiInfoDto.getFirstHalfTarget());
            leadingKpi.setAnnualTarget(leadingKpiInfoDto.getAnnualTarget());

            // 新規登録あるいは更新
            leadingKpi = leadingKpiRepository.save(leadingKpi);

            if(proceedResultEditPage){
                String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
                String encodedLeadingKpiId = URLEncoder.encode(leadingKpi.getId().toString(), "UTF-8");
                return "/themeKpi/" + encodedThemeId + "/leadingKpi/" + encodedLeadingKpiId + "/result"; // 実績値入力画面のパスを返す。
            }else{
                String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
                return "/themeKpi/" + encodedThemeId;  //登録したテーマの詳細画面のパスを返す。
            }
        } catch (UnsupportedEncodingException e) {
            throw new ThemeRegistrationException("URLエンコードに失敗しました", e);
        } catch (Exception e) {
            throw new ThemeRegistrationException("先行指標の登録中にエラーが発生しました", e);
        }
    }

    /**
     * 先行指標の実績値更新を更新する。
     * @param themeId テーマID
     * @param leadingKpiResultDto 中間指標実績値DTO
     * @param leadingKpiId 先行指標ID
     * @return  {@code "/themeKpi/" + encodedThemeId + "/leadingKpi/" + encodedLeadingKpiId + "/edit"}  先行指標部分情報の編集画面へのリダイレクトURL
     * 
     */
    public String updateLeadingKpiResult(Integer themeId, Integer leadingKpiId, KpiResultDto leadingKpiResultDto) {
        try {
            ValidationUtil.validateKpiResultDto(leadingKpiResultDto);
        } catch (IllegalArgumentException e) {
            throw new ThemeRegistrationException(e.getMessage(), e);
        }
        try {
            LeadingKpi leadingKpi;

            Optional<LeadingKpi> leadingKpiOpt = leadingKpiRepository.findById(leadingKpiId);
            if (leadingKpiOpt.isPresent()) {
                leadingKpi = leadingKpiOpt.get();
            } else {
                throw new LeadingKpiNotFoundException("先行指標ID " + leadingKpiId + " が見つかりません。");
            }

            // 先行指標の実績値のセット
            leadingKpi.setQ1Result(leadingKpiResultDto.getQ1Result());
            leadingKpi.setQ2Result(leadingKpiResultDto.getQ2Result());
            leadingKpi.setQ3Result(leadingKpiResultDto.getQ3Result());
            leadingKpi.setQ4Result(leadingKpiResultDto.getQ4Result());
            leadingKpiRepository.save(leadingKpi);

            String encodedThemeId = URLEncoder.encode(themeId.toString(), "UTF-8");
            String encodedLeadingKpiId = URLEncoder.encode(leadingKpiId.toString(), "UTF-8");
            return "/themeKpi/" + encodedThemeId + "/leadingKpi/" + encodedLeadingKpiId + "/edit";  // 先行指標の情報入力画面へのリダイレクトURL
        } catch (UnsupportedEncodingException e) {
            throw new ThemeRegistrationException("URLエンコードに失敗しました", e);
        } catch (Exception e) {
            throw new ThemeRegistrationException("先行指標の更新中にエラーが発生しました", e);
        }
    }

    /**
     * 先行指標を削除する。
     * 
     * @param leadingKpiId 先行指標ID
     */
    public void deleteLeadingKpi(Integer leadingKpiId) {
       //leadingKpiIdをもとに先行指標を削除する
        try {
            Optional<LeadingKpi> leadingKpiOpt = leadingKpiRepository.findById(leadingKpiId);
            if (leadingKpiOpt.isPresent()) {
                leadingKpiRepository.deleteById(leadingKpiId);
            } else {
                throw new LeadingKpiNotFoundException("先行指標ID " + leadingKpiId + " が見つかりません。");
            }
        } catch (Exception e) {
            throw new ThemeRegistrationException("先行指標の削除中にエラーが発生しました", e);
        }
    }

    /**
     * 先行指標部分情報を取得する。
     * 
     * @param leadingKpiId 先行指標ID
     * @return 先行指標部分情報
     */
    public LeadingKpiInfoDto getLeadingKpiInfo(Integer leadingKpiId) {
        LeadingKpiInfoDto leadingKpiInfoDto = new LeadingKpiInfoDto();
        Optional<LeadingKpi> leadingKpiOpt = leadingKpiRepository.findById(leadingKpiId);
        LeadingKpi leadingKpi;
        if (leadingKpiOpt.isPresent()) {
            leadingKpi = leadingKpiOpt.get();
        } else {
            throw new LeadingKpiNotFoundException("先行指標ID " + leadingKpiId + " が見つかりません。");
        }

        leadingKpiInfoDto.setLeadingKpiId(leadingKpi.getId());
        leadingKpiInfoDto.setLeadingKpiDefinition(leadingKpi.getDefinition());
        leadingKpiInfoDto.setMeasurementItem(leadingKpi.getMeasurementItem());
        leadingKpiInfoDto.setUnit(leadingKpi.getUnit());
        leadingKpiInfoDto.setLastYearValue(leadingKpi.getLastYearValue());
        leadingKpiInfoDto.setFirstHalfTarget(leadingKpi.getFirstHalfTarget());
        leadingKpiInfoDto.setAnnualTarget(leadingKpi.getAnnualTarget());
        leadingKpiInfoDto.setBaselineValue(leadingKpi.getBaselineValue());
        return leadingKpiInfoDto;
    }

    /**
     * 先行指標実績値を取得する。
     * 
     * @param leadingKpiId 先行指標ID
     * @return 先行指標実績値
     */
    public KpiResultDto getLeadingKpiResult(Integer leadingKpiId) {
        KpiResultDto leadingKpiResultDto = new KpiResultDto();
        Optional<LeadingKpi> leadingKpiOpt = leadingKpiRepository.findById(leadingKpiId);
        LeadingKpi leadingKpi;
        if (leadingKpiOpt.isPresent()) {
            leadingKpi = leadingKpiOpt.get();
        } else {
            throw new LeadingKpiNotFoundException("先行指標ID " + leadingKpiId + " が見つかりません。");
        }

        leadingKpiResultDto.setQ1Result(leadingKpi.getQ1Result());
        leadingKpiResultDto.setQ2Result(leadingKpi.getQ2Result());
        leadingKpiResultDto.setQ3Result(leadingKpi.getQ3Result());
        leadingKpiResultDto.setQ4Result(leadingKpi.getQ4Result());
        return leadingKpiResultDto;
    }
}
