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

import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import jp.co.toshiba.ditc.themekpi.dto.ThemeKpiDetailsDto;
import jp.co.toshiba.ditc.themekpi.entity.Theme;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.service.ThemeKpiService;
import jp.co.toshiba.ditc.themekpi.service.ThemeService;
import jp.co.toshiba.ditc.themekpi.util.FiscalYear;



/**
 * テーマに関するHTTPリクエストを処理するコントローラ。
 *
 * <p>{@code /themeKpi} 以下のリクエストを処理する。</p>
 * 
 * <p>主な機能：</p>
 * <ul>
 *  <li>GET {@code /themeKpi/new} - テーマ基本情報登録画面の表示</li>
 *  <li>POST {@code /themeKpi} - テーマ基本情報の登録</li>
 *  <li>GET {@code /themeKpi/{themeId}} - テーマKPI詳細画面の表示</li>
 *  <li>GET {@code /themeKpi/{themeId}/edit} - テーマ基本情報編集画面の表示</li>
 *  <li>POST {@code /themeKpi/{themeId}} - テーマ基本情報の更新</li>
 *  <li>DELETE {@code /themeKpi/{themeId}} - テーマKPIの削除</li>
 * </ul>
 */
@Controller
@RequestMapping("/themeKpi")
public class ThemeController {

    @Autowired private ThemeKpiService themeKpiService;
    @Autowired private ThemeService themeService;

    /** 
     * テーマ基本情報登録画面を表示する。
     * @param fiscalYear テーマの年度（省略可能、指定がない場合は現在の年度）
     * @param model モデルオブジェクト
     * @return テーマ基本情報登録画面のテンプレートファイルパス
     */
    @GetMapping("/new")
    public String getNewThemePage(
        @RequestParam(name = "fiscalYear", required = false) Integer fiscalYear,
        Model model
    ) {
        Theme theme = new Theme();
        int fiscalYearValue;
        if (fiscalYear != null) {
            fiscalYearValue = fiscalYear;
        } else {
            fiscalYearValue = FiscalYear.current().getValue();
        }
        theme.setFiscalYear(fiscalYearValue);
        ThemeDropdownAttributesDto dropdownAttributes = themeService.getThemeDropdownAttributes(fiscalYearValue);
        model.addAttribute("theme", theme);
        model.addAttribute("dropdownAttributes", dropdownAttributes);
        return "themeInput"; 
    }

    /**
     * テーマ基本情報を登録する。
     * @param themeEntity テーマ情報
     * @param redirectAttributes エラー情報をリダイレクト先に渡すオブジェクト
     * @return テーマ一覧画面へのリダイレクトパス
     */
    @PostMapping
    public String addNewTheme(
        @ModelAttribute Theme theme,
        RedirectAttributes redirectAttributes
        ) {
        try {
            String path = themeService.registerTheme(theme);
            redirectAttributes.addFlashAttribute("successMessage", "テーマを登録しました。");
            return "redirect:" + path;
        } catch (ThemeRegistrationException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/themeList";
        }
    }

    /**
     * テーマKPI詳細を表示する。
     * @param themeId テーマID
     * @param model モデルオブジェクト
     * @param redirectAttributes エラー情報をリダイレクト先に渡すオブジェクト
     * @return テーマKPI詳細画面のテンプレートファイルパス
     */
    @GetMapping("/{themeId}")
    public String getThemeKpiDetails(
        @PathVariable("themeId") Integer themeId, 
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        try {
            ThemeKpiDetailsDto themeKpi = themeKpiService.getThemeKpiDetails(themeId);
            model.addAttribute("themeId", themeId);
            model.addAttribute("themeKpi", themeKpi);
        } catch (ThemeNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/themeList";
        }
        return "themeAndKpiDetail"; 
    }

    /**
     * テーマ基本情報編集画面を表示する（登録画面と同じ）。
     * @param themeId テーマID
     * @param model モデルオブジェクト
     * @param redirectAttributes エラー情報をリダイレクト先に渡すオブジェクト
     * @return テーマ基本情報入力画面のテンプレートファイルパス
     */
    @GetMapping("/{themeId}/edit")
    public String getEditThemePage(
        @PathVariable("themeId") Integer themeId,
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        // themeId に基づいて既存のテーマ情報を取得し、モデルに追加する処理をここに実装
        try {
            Theme theme = themeService.getTheme(themeId);
            model.addAttribute("theme", theme);
            ThemeDropdownAttributesDto dropdownAttributes = themeService.getThemeDropdownAttributes(theme.getFiscalYear());
            model.addAttribute("dropdownAttributes", dropdownAttributes);
            return "themeInput";
        } catch (ThemeNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/themeList";
        }
    }

    /**
     * テーマ基本情報を更新する。
     * @param themeId テーマID
     * @param themeEntity テーマ情報
     * @param redirectAttributes エラー情報をリダイレクト先に渡すオブジェクト
     * @return テーマKPI詳細画面へのリダイレクトパス
     */
    @PostMapping("/{themeId}")
    public String editTheme(
        @PathVariable("themeId") Integer themeId, 
        @ModelAttribute Theme theme,
        RedirectAttributes redirectAttributes
        ) {
        try {
            theme.setId(themeId);
            String path = themeService.registerTheme(theme);
            redirectAttributes.addFlashAttribute("successMessage", "テーマ情報を更新しました。");
            return "redirect:" + path;
        } catch (ThemeRegistrationException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/themeKpi/themeList";
        }
    }

    /**
     * テーマを削除する。
     * @param themeId テーマID
     * @param model モデルオブジェクト
     * @return テーマ一覧画面へのリダイレクトパス
     */
    @PostMapping("/{themeId}/delete")
    public String deleteTheme(
        @PathVariable("themeId") Integer themeId, 
        Model model,
        RedirectAttributes redirectAttributes
        ) {
        // themeId に基づいてテーマを削除する処理をここに実装
        themeService.deleteTheme(themeId);
        redirectAttributes.addFlashAttribute("successMessage", "テーマを削除しました。");
        return "redirect:/themeKpi/themeList"; // テーマ一覧画面にリダイレクト
    }
}