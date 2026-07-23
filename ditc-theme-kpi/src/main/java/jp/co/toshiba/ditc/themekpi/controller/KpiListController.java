package jp.co.toshiba.ditc.themekpi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto;
import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import jp.co.toshiba.ditc.themekpi.util.FiscalYear;

/**
 * 全テーマ指標情報一覧に関するHTTPリクエストを処理するコントローラ。
 * 
 * <p>{@code /themeKpi/kpiList}以下のリクエストを処理するコントローラ。</p>
 * 
 * <p>主な機能：</p>
 * <ul>
 *   <li>GET {@code /themeKpi/kpiList} - 全テーマ指標情報一覧画面の表示</li>
 * </ul>
 */
@Controller
@RequestMapping("/themeKpi/kpiList")
public class KpiListController {
    @Autowired private ThemeKpiService themeKpiService;

    @GetMapping
    public String getKpiListWithoutYear(
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        int fiscalYear = FiscalYear.current().getValue();
        redirectAttributes.addFlashAttribute("error", model.getAttribute("error"));
        return "redirect:/themeKpi/kpiList/" + fiscalYear; // デフォルトで現在年度のKPI一覧にリダイレクト
    }
    
    /**
     * 全テーマ指標一覧画面を表示する。
     * @param fiscalYear 年度
     * @param model モデルオブジェクト
     * @return テーマ指標情報一覧画面のテンプレートファイルパス
     */
    @GetMapping("/{fiscalYear}")
    public String getKpiList(@PathVariable("fiscalYear") Integer fiscalYear, Model model, RedirectAttributes redirectAttributes) {
        // KPI一覧を取得してモデルに追加する処理をここに実装

        try{
            ThemeSearchDto themeSearchDto = themeKpiService.getThemeSearch(fiscalYear); // フィルタリング用の分類項目をDTOにセット
            List<KpiListItemDto> kpiLItemDtos = themeKpiService.getKpiListItems(fiscalYear); // KPI一覧をDTOにセット

            model.addAttribute("fiscalYears", themeSearchDto.getFiscalYears()); // 年度リスト
            model.addAttribute("categories", themeSearchDto.getCategories()); // 分類項目リスト
            model.addAttribute("majorThemes", themeSearchDto.getMajorThemeCategories()); // 大テーマリスト
            model.addAttribute("segments", themeSearchDto.getSegments()); // セグメントリスト
            model.addAttribute("techDomains", themeSearchDto.getTechDomains()); // 技術領域リスト
            model.addAttribute("lifeCycles", themeSearchDto.getLifeCycles()); // ライフサイクルリスト
            model.addAttribute("themeDivisions", themeSearchDto.getThemeDivisions()); // 主担当部門リスト
            model.addAttribute("policies", themeSearchDto.getPolicies()); // 方針リスト
            model.addAttribute("ditcMembers", themeSearchDto.getDitcMembers()); // DITCメンバーリスト
            model.addAttribute("outcomeDefinitions", themeSearchDto.getOutcomeDefinitions()); // 成果KPI定義リスト

            model.addAttribute("kpiList", kpiLItemDtos); // KPI一覧

            return "kpiList"; // kpiList.htmlテンプレートを返す

        }catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/themeList";
        }

        
    }
}