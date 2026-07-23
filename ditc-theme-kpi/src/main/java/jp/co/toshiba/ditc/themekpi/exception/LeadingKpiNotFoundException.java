package jp.co.toshiba.ditc.themekpi.exception;

/**
 * 先行指標が見つからない場合にスローされる例外クラス。
 * 先行指標IDに該当する先行指標が存在しない場合に使用される。
 */
public class LeadingKpiNotFoundException extends RuntimeException {

    /**
     * デフォルトコンストラクタ。
     */
    public LeadingKpiNotFoundException() {
        super("指定された先行指標は見つかりませんでした。");
    }

    /**
     * 指定されたメッセージを持つ例外を生成する。
     *
     * @param message エラーメッセージ
     */
    public LeadingKpiNotFoundException(String message) {
        super(message);
    }

    /**
     * 指定されたメッセージと原因例外を持つ例外を生成する。
     *
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public LeadingKpiNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
