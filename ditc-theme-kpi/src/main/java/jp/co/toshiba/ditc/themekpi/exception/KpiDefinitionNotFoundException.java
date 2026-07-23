package jp.co.toshiba.ditc.themekpi.exception;

/**
 * 結果指標定義が見つからない場合にスローされる例外クラス。
 * 結果指標定義IDに該当するKPI定義が存在しない場合に使用される。
 */
public class KpiDefinitionNotFoundException extends RuntimeException {

    /**
     * デフォルトコンストラクタ。
     */
    public KpiDefinitionNotFoundException() {
        super("指定されたKPI定義は見つかりませんでした。");
    }

    /**
     * 指定されたメッセージを持つ例外を生成する。
     *
     * @param message エラーメッセージ
     */
    public KpiDefinitionNotFoundException(String message) {
        super(message);
    }

    /**
     * コンストラクタ。
     * @param message エラーメッセージ
     * @param cause 原因例外
     */
    public KpiDefinitionNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
