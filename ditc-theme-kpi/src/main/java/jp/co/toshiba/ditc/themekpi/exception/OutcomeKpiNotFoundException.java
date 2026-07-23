package jp.co.toshiba.ditc.themekpi.exception;

/**
 * 結果指標が見つからない場合にスローされる例外クラス。
 * 結果指標IDに該当する結果指標が存在しない場合に使用される。
 */
public class OutcomeKpiNotFoundException extends RuntimeException {

    /**
     * デフォルトコンストラクタ。
     */
    public OutcomeKpiNotFoundException() {
        super("指定された結果指標は見つかりませんでした。");
    }

    /**
     * 指定されたメッセージを持つ例外を生成する。
     *
     * @param message エラーメッセージ
     */
    public OutcomeKpiNotFoundException(String message) {
        super(message);
    }

    /**
     * 指定されたメッセージと原因例外を持つ例外を生成する。
     *
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public OutcomeKpiNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
