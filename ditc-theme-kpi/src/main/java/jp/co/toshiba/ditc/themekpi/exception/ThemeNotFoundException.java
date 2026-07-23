package jp.co.toshiba.ditc.themekpi.exception;

/**
 * テーマが見つからない場合にスローされる例外クラス。
 * ThemeQueryServiceなどでテーマIDに該当するテーマが存在しない場合に使用します。
 */
public class ThemeNotFoundException extends RuntimeException {

    /**
     * デフォルトコンストラクタ
     */
    public ThemeNotFoundException() {
        super("指定されたテーマが見つかりませんでした。");
    }

    /**
     * 指定されたメッセージを持つ例外を生成する。
     *
     * @param message エラーメッセージ
     */
    public ThemeNotFoundException(String message) {
        super(message);
    }

    /**
     * 指定されたメッセージと原因例外を持つ例外を生成する。
     *
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public ThemeNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
