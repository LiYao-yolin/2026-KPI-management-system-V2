package jp.co.toshiba.ditc.themekpi.controller;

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
import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeInfoDto;
import jp.co.toshiba.ditc.themekpi.service.LeadingKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;

/**
 * 先行指標に関するHTTPリクエストを処理するコントローラ。
 *
 * <p>{@code /themeKpi/{themeId}/leadingKpi}以下のリクエストを処理するコントローラ。</p>
 * 
 * <p>主な機能：</p>
 * <ul>
 *  <li>GET {@code /themeKpi/{themeId}/leadingKpi/new} - 先行指標の新規登録画面の表示</li>
 *  <li>POST {@code /themeKpi/{themeId}/leadingKpi} - 先行指標部分情報の登録</li>
 *  <li>GET {@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit} - 先行指標部分情報の編集画面の表示</li>
 *  <li>POST {@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}} - 先行指標部分情報の更新</li>
 *  <li>DELETE {@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}} - 先行指標の削除</li>
 *  <li>GET {@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result} - 先行指標の実績値入力画面の表示</li>
 *  <li>POST {@code /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result} - 先行指標の実績値の登録・更新</li>
 * </ul>
 */
@Controller
@RequestMapping("/themeKpi/{themeId}/leadingKpi")
public class LeadingKpiController {

    @Autowired private ThemeService themeService;
    @Autowired private LeadingKpiService leadingKpiService;
    @Autowired private ThemeRepository themeRepository;

    /**
     * 先行指標の部分情報入力画面を表示する（新規登録用）。
     * @param themeId テーマID
     * @param model モデルオブジェクト
     * @return 先行指標の部分情報入力画面のテンプレートファイルパス
     */
    @GetMapping("/new")
    public String getNewLeadingKpiPage(
        @PathVariable("themeId") Integer themeId, 
        Model model
        ){
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("leadingKpiInfo", new LeadingKpiInfoDto());
        return "leadingKpiInput"; 
    }

    /**
     * 先行指標の部分情報入力画面を表示する（登録済みの先行指標の編集用）。
     * @param themeId テーマID
     * @param leadingKpiId 先行指標ID
     * @param model モデルオブジェクト
     * @return 先行指標の部分情報入力画面のテンプレートファイルパス
     */
    @GetMapping("/{leadingKpiId}/edit")
    public String getEditLeadingKpiInfoPage(
        @PathVariable("themeId") Integer themeId, 
        @PathVariable("leadingKpiId") Integer leadingKpiId, 
        Model model
        ) {
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        LeadingKpiInfoDto leadingKpiInfoDto = leadingKpiService.getLeadingKpiInfo(leadingKpiId);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("leadingKpiInfo", leadingKpiInfoDto);
        return "leadingKpiInput";
    }

    /**
     * 先行指標を登録する。
     * @param themeId テーマID
     * @param leadingKpiInfoDto 登録する先行指標部分情報
     * @param proceedResultEditPage 実績値入力画面へ遷移するかどうかのフラグ
     * @param model モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping()
    public String addNewLeadingKpi(
        @PathVariable("themeId") Integer themeId, 
        @ModelAttribute("leadingKpiInfo") LeadingKpiInfoDto leadingKpiInfoDto,
        @RequestParam("proceedResultEditPage") boolean proceedResultEditPage,
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        try {
            String path = leadingKpiService.registerLeadingKpi(themeId, leadingKpiInfoDto, proceedResultEditPage);
            redirectAttributes.addFlashAttribute("successMessage", "先行指標を登録しました。");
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
     * 先行指標の部分情報を更新する。
     * @param themeId テーマID
     * @param leadingKpiId 先行指標ID
     * @param leadingKpiInfoDto 更新する先行指標部分情報
     * @param proceedResultEditPage 実績値入力画面へ遷移するかどうかのフラグ
     * @param model モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping("/{leadingKpiId}")
    public String editLeadingKpiInfo(
        @PathVariable("themeId") Integer themeId, 
        @PathVariable("leadingKpiId") Integer leadingKpiId, 
        @ModelAttribute("leadingKpiInfo") LeadingKpiInfoDto leadingKpiInfoDto,
        @RequestParam("proceedResultEditPage") boolean proceedResultEditPage,
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        try {
            leadingKpiInfoDto.setLeadingKpiId(leadingKpiId);
            String path = leadingKpiService.registerLeadingKpi(themeId, leadingKpiInfoDto, proceedResultEditPage);
            redirectAttributes.addFlashAttribute("successMessage", "先行指標を更新しました。");
            return "redirect:" + path;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/" + themeId; // エラー時はテーマKPI詳細画面にリダイレクト
        }
    }

    /**
     * 先行指標を削除する。
     * @param themeId テーマID
     * @param leadingKpiId 先行指標ID
     * @param model モデルオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping("/{leadingKpiId}/delete")
    public String deleteLeadingKpi(
        @PathVariable("themeId") Integer themeId,
        @PathVariable("leadingKpiId") Integer leadingKpiId,
        RedirectAttributes redirectAttributes,
         Model model
         ) {
        // leadingKpiId に基づいて先行指標を削除する処理をここに実装
        try{
            leadingKpiService.deleteLeadingKpi(leadingKpiId);
            redirectAttributes.addFlashAttribute("successMessage","先行指標を削除しました。" );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/themeKpi/" + themeId; 
    }

    /**
     * 先行指標の実績値入力画面を表示する。
     * @param themeId テーマID
     * @param leadingKpiId 先行指標ID
     * @param model モデルオブジェクト
     * @return 先行指標の実績値入力画面のテンプレートファイルパス
     */
    @GetMapping("/{leadingKpiId}/result")
    public String getEditLeadingKpiResultPage(
        @PathVariable("themeId") Integer themeId,
        @PathVariable("leadingKpiId") Integer leadingKpiId,
        Model model
        ) {
        // leadingKpiId に基づいて先行指標の実績値入力フォームを表示する処理をここに実装
        ThemeInfoDto themeInfoDto = themeService.getThemeInfo(themeId);
        KpiResultDto leadingKpiResultDto = leadingKpiService.getLeadingKpiResult(leadingKpiId);
        model.addAttribute("themeId", themeId);
        model.addAttribute("themeInfo", themeInfoDto);
        model.addAttribute("kpiId", leadingKpiId);
        model.addAttribute("kpiResult", leadingKpiResultDto);
        model.addAttribute("from", "leading");
        return "kpiResult"; 
    }

    /**
     * 先行指標の実績値を更新する。
     * @param themeId テーマID
     * @param leadingKpiId 先行指標ID
     * @param leadingKpiResultDto 登録する先行指標の実績値
     * @param model モデルオブジェクト
     * @return 先行指標の部分情報入力画面へのリダイレクトパス
     */
    @PostMapping("/{leadingKpiId}/result")
    public String editLeadingKpiResult(
        @PathVariable("themeId") Integer themeId, 
        @PathVariable("leadingKpiId") Integer leadingKpiId, 
        @ModelAttribute("kpiResult") KpiResultDto leadingKpiResultDto,
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        // leadingKpiId に基づいて実績値を更新する処理をここに実装
        try {
            String path = leadingKpiService.updateLeadingKpiResult(themeId, leadingKpiId, leadingKpiResultDto);
            redirectAttributes.addFlashAttribute("successMessage", "先行指標の実績値を更新しました。");
            return "redirect:" + path;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/" + themeId; // エラー時はテーマKPI詳細画面にリダイレクト
        }
    }
}