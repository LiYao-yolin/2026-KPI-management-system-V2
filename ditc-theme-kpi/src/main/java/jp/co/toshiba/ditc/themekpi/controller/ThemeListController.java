package jp.co.toshiba.ditc.themekpi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jp.co.toshiba.ditc.themekpi.dto.ThemeListItemDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto;
import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import jp.co.toshiba.ditc.themekpi.util.FiscalYear;

/**
 * テーマ一覧に関するHTTPリクエストを処理するコントローラ。
 *
 * <p>{@code /themeKpi/themeList}以下のリクエストを処理するコントローラ。</p>
 * <p>主な機能：</p>
 * <ul>
 *  <li>GET {@code /themeKpi/themeList} - テーマ一覧画面の表示</li>
 * </ul>
 */
@Controller
@RequestMapping("/themeKpi/themeList")
public class ThemeListController {

    @Autowired private ThemeKpiService themeKpiService;

    @GetMapping("")
    public String redirectToDefaultYear(
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        int fiscalYear = FiscalYear.current().getValue();
        redirectAttributes.addFlashAttribute("error", model.getAttribute("error"));
        redirectAttributes.addFlashAttribute("successMessage", model.getAttribute("successMessage"));
        redirectAttributes.addFlashAttribute("warningMessage", model.getAttribute("warningMessage"));
        return "redirect:/themeKpi/themeList/" + fiscalYear;
    }

    /**
     * テーマ一覧画面を表示する。
     * @param fiscalYear 年度,
     * @param sortField ソート対象フィールド（任意）
     * @param filterField フィルタ対象フィールド（任意）
     * @param filterValue フィルタ対象値（任意）
     * @param model モデルオブジェクト
     * @return テーマ一覧画面のテンプレートファイルパス
     */
    @GetMapping("/{fiscalYear}")
    public String getThemeList(
        @PathVariable("fiscalYear") Integer fiscalYear,
        Model model
    ) {

    ThemeSearchDto themeSearchDto = themeKpiService.getThemeSearch(fiscalYear); // フィルタリング用の分類項目をDTOにセット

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

    // テーマ一覧データを取得
    List<ThemeListItemDto> themeListItems = themeKpiService.getThemeListItems(fiscalYear);
    model.addAttribute("themeListItems", themeListItems);

    return "themeList";
    }

}