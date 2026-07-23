package jp.co.toshiba.ditc.themekpi.exception;

/**
 * テーマまたはターゲットの登録に失敗した場合にスローされる例外。
 */
public class ThemeRegistrationException extends RuntimeException {
    /**
     * デフォルトコンストラクタ。
     */
    public ThemeRegistrationException() {
        super("テーマまたはターゲットの登録に失敗しました。");
    }
    /**
     * コンストラクタ。
     * @param message エラーメッセージ
     */
    public ThemeRegistrationException(String message) {
        super(message);
    }
    /**
     * 指定されたメッセージと原因例外を持つ例外を生成する。
     *
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public ThemeRegistrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
