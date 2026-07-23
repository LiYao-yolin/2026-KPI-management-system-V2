package jp.co.toshiba.ditc.themekpi.controller;

import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.MethodArgumentNotValidException;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.toshiba.ditc.themekpi.exception.KpiDefinitionNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.LeadingKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.MiddleKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.OutcomeKpiNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeNotFoundException;
import jp.co.toshiba.ditc.themekpi.exception.ThemeRegistrationException;
import jp.co.toshiba.ditc.themekpi.repository.ThemeRepository;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * アプリケーション全体の例外処理を行うコントローラーアドバイス
 * サーバーサイドで発生し、補足できなかった例外をクライアントサイドで適切に表示するためのエラーハンドリング
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Autowired
    private ThemeRepository themeRepository;

    /**
     * テーマが見つからない場合の例外処理
     */
    @ExceptionHandler(ThemeNotFoundException.class)
    public String handleThemeNotFoundException(ThemeNotFoundException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("テーマが見つかりません: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "指定されたテーマが見つかりません: " + ex.getMessage());
        return "redirect:/themeKpi/themeList";
    }

    /**
     * KPI定義が見つからない場合の例外処理
     */
    @ExceptionHandler(KpiDefinitionNotFoundException.class)
    public String handleKpiDefinitionNotFoundException(KpiDefinitionNotFoundException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("KPI定義が見つかりません: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "指定されたKPI定義が見つかりません: " + ex.getMessage());
        return "redirect:/themeKpi/themeList";
    }

    /**
     * 先行指標が見つからない場合の例外処理
     */
    @ExceptionHandler(LeadingKpiNotFoundException.class)
    public String handleLeadingKpiNotFoundException(LeadingKpiNotFoundException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("先行指標が見つかりません: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "指定された先行指標が見つかりません: " + ex.getMessage());
        String requestURI = request.getRequestURI();
        Integer themeId = extractThemeIdFromPath(requestURI);
        
        if (themeId != null && themeRepository.existsById(themeId)) {
            return "redirect:/themeKpi/" + themeId;
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * 中間指標が見つからない場合の例外処理
     */
    @ExceptionHandler(MiddleKpiNotFoundException.class)
    public String handleMiddleKpiNotFoundException(MiddleKpiNotFoundException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("中間指標が見つかりません: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "指定された中間指標が見つかりません: " + ex.getMessage());
        String requestURI = request.getRequestURI();
        Integer themeId = extractThemeIdFromPath(requestURI);
        
        if (themeId != null && themeRepository.existsById(themeId)) {
            return "redirect:/themeKpi/" + themeId;
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * 結果指標が見つからない場合の例外処理
     */
    @ExceptionHandler(OutcomeKpiNotFoundException.class)
    public String handleOutcomeKpiNotFoundException(OutcomeKpiNotFoundException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("結果指標が見つかりません: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "指定された結果指標が見つかりません: " + ex.getMessage());
        String requestURI = request.getRequestURI();
        Integer themeId = extractThemeIdFromPath(requestURI);
        
        if (themeId != null && themeRepository.existsById(themeId)) {
            return "redirect:/themeKpi/" + themeId;
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * テーマ登録に関する例外処理
     */
    @ExceptionHandler(ThemeRegistrationException.class)
    public String handleThemeRegistrationException(ThemeRegistrationException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.error("テーマの登録に失敗しました: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "テーマの登録に失敗しました: " + ex.getMessage());
        
        // リファラーがある場合はそこに戻る、ない場合はテーマリストに戻る
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * データベース整合性制約違反の例外処理
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrityViolationException(DataIntegrityViolationException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        String userMessage = "データの整合性に問題があります。既に存在するデータや、必須項目の不足が原因の可能性があります。";
        
        // より具体的なエラーメッセージを生成
        String sqlMessage = ex.getMessage();
        if (sqlMessage != null) {
            if (sqlMessage.contains("Duplicate entry") || sqlMessage.contains("UNIQUE constraint")) {
                userMessage = "同じデータが既に登録されています。重複する内容は登録できません。";
            } else if (sqlMessage.contains("foreign key constraint") || sqlMessage.contains("FOREIGN KEY constraint")) {
                userMessage = "関連するデータが存在しないため、操作を完了できません。";
            } else if (sqlMessage.contains("NOT NULL constraint")) {
                userMessage = "必須項目が入力されていません。すべての必須項目を入力してください。";
            }
        }
        
        logger.error("データベース整合性制約違反が発生しました: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", userMessage);
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * データアクセス例外の処理
     */
    @ExceptionHandler(DataAccessException.class)
    public String handleDataAccessException(DataAccessException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.error("データベースアクセス中にエラーが発生しました: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "データベースアクセス中にエラーが発生しました。時間をおいて再度お試しください。");
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * SQL例外の処理
     */
    @ExceptionHandler(SQLException.class)
    public String handleSQLException(SQLException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.error("SQL例外が発生しました: {}, リクエストURL: {}, SQLState: {}, エラーコード: {}", 
                    ex.getMessage(), request.getRequestURL(), ex.getSQLState(), ex.getErrorCode(), ex);
        redirectAttributes.addFlashAttribute("error", "データベース処理中にエラーが発生しました。システム管理者にお問い合わせください。");
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * HTTPメソッドがサポートされていない場合の例外処理
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public String handleMethodNotSupported(HttpRequestMethodNotSupportedException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("サポートされていないHTTPメソッドが呼び出されました: {}, リクエストURL: {}, サポートされているメソッド: {}", 
                   ex.getMethod(), request.getRequestURL(), ex.getSupportedHttpMethods(), ex);
        redirectAttributes.addFlashAttribute("error", "サポートされていない操作です。正しい方法でアクセスしてください。");
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * 必須パラメータが不足している場合の例外処理
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public String handleMissingParams(MissingServletRequestParameterException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("必須パラメータが不足しています: パラメータ名={}, 型={}, リクエストURL: {}", 
                   ex.getParameterName(), ex.getParameterType(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "必要なパラメータが不足しています: " + ex.getParameterName());
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * 引数が不正な場合の例外処理
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgument(IllegalArgumentException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("不正な引数が渡されました: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "入力値が不正です: " + ex.getMessage());
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * Spring Frameworkのメソッドパラメータのバリデーション失敗時の例外処理
     * @Valid アノテーションによるバリデーションが失敗した場合に発生
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public String handleMethodArgumentNotValid(MethodArgumentNotValidException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        logger.warn("Spring メソッドパラメータのバリデーションエラーが発生しました: {}, リクエストURL: {}", ex.getMessage(), request.getRequestURL(), ex);
        redirectAttributes.addFlashAttribute("error", "入力値の検証に失敗しました: " + ex.getMessage());
        String requestURI = request.getRequestURI();
        Integer themeId = extractThemeIdFromPath(requestURI);
        
        if (themeId != null && themeRepository.existsById(themeId)) {
            return "redirect:/themeKpi/" + themeId;
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * その他すべての例外の処理
     */
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        // ログに詳細なエラー情報を出力
        logger.error("予期しないエラーが発生しました: 例外クラス={}, メッセージ={}, リクエストURL: {}", 
                    ex.getClass().getSimpleName(), ex.getMessage(), request.getRequestURL(), ex);
        
        redirectAttributes.addFlashAttribute("errorMessage", "予期しないエラーが発生しました。システム管理者にお問い合わせください。");
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/themeKpi/")) {
            return "redirect:" + referer.substring(referer.indexOf("/themeKpi/"));
        }
        return "redirect:/themeKpi/themeList";
    }

    /**
     * URLパスからthemeIdを抽出するヘルパーメソッド
     * @param requestURI リクエストURI
     * @return themeId または null
     */
    private Integer extractThemeIdFromPath(String requestURI) {
        try {
            String[] pathSegments = requestURI.split("/");
            for (int i = 0; i < pathSegments.length; i++) {
                if ("themeKpi".equals(pathSegments[i]) && i + 1 < pathSegments.length) {
                    String themeId = pathSegments[i + 1];
                    // 数値かどうかチェック
                    Integer.parseInt(themeId);
                    return Integer.valueOf(themeId);
                }
            }
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            logger.debug("URLからthemeIdの抽出に失敗しました: {}", requestURI, e);
        }
        return null;
    }
}