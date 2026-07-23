package jp.co.toshiba.ditc.themekpi.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.entity.KpiDefinition;
import jp.co.toshiba.ditc.themekpi.service.OutcomeMiddleKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;

/**
 * 中間指標に関するHTTPリクエストを処理するコントローラ。
 *
 * <p>
 * {@code /themeKpi/{themeId}/middleKpi}以下のリクエストを処理するコントローラ。
 * </p>
 *
 * <p>
 * 主な機能：
 * </p>
 * <ul>
 * <li>GET {@code /themeKpi/{themeId}/middleKpi/new} - 結果指標・中間指標の新規登録画面の表示</li>
 * <li>POST {@code /themeKpi/{themeId}/middleKpi} - 結果指標定義と中間指標部分情報の登録</li>
 * <li>GET {@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/edit} -
 * 結果指標定義と中間指標部分情報の編集画面の表示</li>
 * <li>POST {@code /themeKpi/{themeId}/middleKpi/{middleKpiId}} -
 * 結果指標定義と中間指標部分情報の更新</li>
 * <li>DELETE {@code /themeKpi/{themeId}/middleKpi/{middleKpiId}} - 中間指標の削除</li>
 * <li>GET {@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result} -
 * 中間指標の実績値入力画面の表示</li>
 * <li>POST {@code /themeKpi/{themeId}/middleKpi/{middleKpiId}/result} -
 * 中間指標の実績値の登録・更新</li>
 * </ul>
 */
@Controller
@RequestMapping("/themeKpi/{themeId}/middleKpi")
public class MiddleKpiController {

    @Autowired
    private ThemeService themeService;
    @Autowired
    private OutcomeMiddleKpiService outcomeMiddleKpiService;
    @Autowired
    private ThemeRepository themeRepository;

    /**
     * 結果指標と中間指標の部分情報の新規入力画面を表示する。
     *
     * @param themeId テーマID
     * @param model   モデルオブジェクト
     * @return 結果指標・中間指標の部分情報入力画面のテンプレートファイルパス
     */
    @GetMapping("/new")
    public String getNewOutcomeMiddleKpiPage(
            @PathVariable("themeId") Integer themeId,
            Model model) {
        // 結果指標と中間指標入力フォームを表示する処理をここに実装
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        List<KpiDefinition> kpiDefinitions = outcomeMiddleKpiService
                .getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear());
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = new OutcomeMiddleKpiInfoDto();
        outcomeMiddleKpiInfoDto.setBaselineValue(BigDecimal.ZERO);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("outcomeMiddleKpiInfo", outcomeMiddleKpiInfoDto);
        model.addAttribute("kpiDefinitions", kpiDefinitions);
        return "outcomeMiddleKpiInput";
    }

    /**
     * 結果指標と中間指標の部分情報の更新入力画面を表示する。
     *
     * @param themeId     テーマID
     * @param middleKpiId 中間指標ID
     * @param model       モデルオブジェクト
     * @return 結果指標中間指標の部分情報入力画面のテンプレートファイルパス
     */
    @GetMapping("/{middleKpiId}/edit")
    public String getEditOutcomeMiddleKpiInfoPage(
            @PathVariable("themeId") Integer themeId,
            @PathVariable("middleKpiId") Integer middleKpiId,
            Model model) {
        // 結果指標と中間指標入力フォームを表示する処理をここに実装
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        List<KpiDefinition> kpiDefinitions = outcomeMiddleKpiService
                .getOutcomeKpiDefinitions(themeInfoDto.getFiscalYear());
        OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto = outcomeMiddleKpiService.getOutcomeMiddleKpiInfo(middleKpiId);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("outcomeMiddleKpiInfo", outcomeMiddleKpiInfoDto);
        model.addAttribute("kpiDefinitions", kpiDefinitions);
        return "outcomeMiddleKpiInput";
    }

    /**
     * 結果指標と中間指標を登録する。
     *
     * @param themeId                 テーマID
     * @param outcomeMiddleKpiInfoDto 登録する結果指標・中間指標の部分情報
     * @param proceedResultEditPage   実績値入力画面へ遷移するかどうかのフラグ
     * @param model                   モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping()
    public String addNewOutcomeMiddleKpi(
            @PathVariable("themeId") Integer themeId,
            @ModelAttribute("outcomeMiddleKpiInfo") OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto,
            @RequestParam("proceedResultEditPage") boolean proceedResultEditPage,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            String path = outcomeMiddleKpiService.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto,
                    proceedResultEditPage);
            redirectAttributes.addFlashAttribute("successMessage", "中間指標を登録しました。");
            return "redirect:" + path;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            if(!themeRepository.existsById(themeId)) {
                return "redirect:/themeKpi/themeList";
            }
            return "redirect:/themeKpi/" + themeId; // エラー時はテーマKPI詳細画面にリダイレクト
        }
    }

    /**
     * 既存の結果指標または中間指標の部分情報を更新する。
     *
     * @param themeId                 テーマID
     * @param middleKpiId             中間指標ID
     * @param outcomeMiddleKpiInfoDto 更新する結果指標・中間指標の部分情報
     * @param proceedResultEditPage   実績値入力画面へ遷移するかどうかのフラグ
     * @param model                   モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping("/{middleKpiId}")
    public String editOutcomeMiddleKpiInfo(
            @PathVariable("themeId") Integer themeId,
            @PathVariable("middleKpiId") Integer middleKpiId,
            @ModelAttribute("outcomeMiddleKpiInfo") OutcomeMiddleKpiInfoDto outcomeMiddleKpiInfoDto,
            @RequestParam("proceedResultEditPage") boolean proceedResultEditPage,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            outcomeMiddleKpiInfoDto.setMiddleKpiId(middleKpiId);
            String path = outcomeMiddleKpiService.registerOutcomeMiddleKpi(themeId, outcomeMiddleKpiInfoDto,
                    proceedResultEditPage);
            redirectAttributes.addFlashAttribute("successMessage", "中間指標を更新しました。");
            return "redirect:" + path;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/" + themeId;
        }
    }

    /**
     * 中間指標を削除する。
     *
     * @param themeId     テーマID
     * @param middleKpiId 中間指標ID
     * @param model       モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping("/{middleKpiId}/delete")
    public String deleteMiddleKpi(
            @PathVariable("themeId") Integer themeId,
            @PathVariable("middleKpiId") Integer middleKpiId,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            outcomeMiddleKpiService.deleteMiddleKpi(middleKpiId);
            redirectAttributes.addFlashAttribute("successMessage", "中間指標を削除しました。");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/themeKpi/" + themeId;
    }

    /**
     * 中間指標の実績値入力画面を表示する。
     *
     * @param themeId     テーマID
     * @param middleKpiId 中間指標ID
     * @param model       モデルオブジェクト
     * @return 中間指標の実績値入力画面のテンプレートファイルパス
     */
    @GetMapping("/{middleKpiId}/result")
    public String getEditMiddleKpiResultPage(
            @PathVariable("themeId") Integer themeId,
            @PathVariable("middleKpiId") Integer middleKpiId,
            Model model) {
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        KpiResultDto middleKpiResultDto = outcomeMiddleKpiService.getMiddleKpiResult(middleKpiId);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("kpiId", middleKpiId);
        model.addAttribute("kpiResult", middleKpiResultDto);
        model.addAttribute("from", "middle");
        return "kpiResult";
    }

    /**
     * 中間指標の実績値を更新する。
     *
     * @param themeId            テーマID
     * @param middleKpiId        中間指標ID
     * @param middleKpiResultDto 中間指標実績値DTO
     * @param model              モデルオブジェクト
     * @return 中間指標の実績値入力画面のテンプレートファイルパス
     */
    @PostMapping("/{middleKpiId}/result")
    public String editMiddleKpiResult(
            @PathVariable("themeId") Integer themeId,
            @PathVariable("middleKpiId") Integer middleKpiId,
            @ModelAttribute("kpiResult") KpiResultDto middleKpiResultDto,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            String path = outcomeMiddleKpiService.updateMiddleKpiResult(themeId, middleKpiId, middleKpiResultDto);
            redirectAttributes.addFlashAttribute("successMessage", "中間指標の実績値を更新しました。");
            return "redirect:" + path;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/" + themeId;
        }
    }
}