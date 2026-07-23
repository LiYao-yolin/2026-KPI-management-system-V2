package jp.co.toshiba.ditc.themekpi.exception;

/**
 * 中間指標が見つからない場合にスローされる例外クラス。
 * 中間指標IDに該当する中間指標が存在しない場合に使用される。
 */
public class MiddleKpiNotFoundException extends RuntimeException {

    /**
     * デフォルトコンストラクタ。
     */
    public MiddleKpiNotFoundException() {
        super("指定された中間指標は見つかりませんでした。");
    }

    /**
     * 指定されたメッセージを持つ例外を生成する。
     *
     * @param message エラーメッセージ
     */
    public MiddleKpiNotFoundException(String message) {
        super(message);
    }

    /**
     * 指定されたメッセージと原因例外を持つ例外を生成する。
     *
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public MiddleKpiNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
