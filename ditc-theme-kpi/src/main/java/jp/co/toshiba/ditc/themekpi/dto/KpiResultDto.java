package jp.co.toshiba.ditc.themekpi.dto;

import java.math.BigDecimal;


/**
 * 実績値DTO。
 * 
 * <p>指標実績値を保持するDTO。</p>
 */
public class KpiResultDto {

    /**
     * 1Q実績値。
     * 
     * <p>第1四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal q1Result;

    /**
     * 2Q実績値。
     * 
     * <p>第2四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal q2Result;

    /**
     * 3Q実績値。
     * 
     * <p>第3四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal q3Result;

    /**
     * 4Q実績値。
     * 
     * <p>第4四半期の実績値。整数部分と小数部分を合わせて最大20桁（少数部分は最大10桁）。</p>
     */
    private BigDecimal q4Result;

    /**
     * デフォルトコンストラクタ。
     */
    public KpiResultDto() {}

    /**
     * 全フィールドを初期化するコンストラクタ。
     * 
     * @param q1Result 1Q実績値
     * @param q2Result 2Q実績値
     * @param q3Result 3Q実績値
     * @param q4Result 4Q実績値
     */
    public KpiResultDto(BigDecimal q1Result, BigDecimal q2Result, BigDecimal q3Result, BigDecimal q4Result) {
        this.q1Result = q1Result;
        this.q2Result = q2Result;
        this.q3Result = q3Result;
        this.q4Result = q4Result;
    }

    public BigDecimal getQ1Result() {
        return q1Result;
    }

    public BigDecimal getQ2Result() {
        return q2Result;
    }

    public BigDecimal getQ3Result() {
        return q3Result;
    }

    public BigDecimal getQ4Result() {
        return q4Result;
    }

    public void setQ1Result(BigDecimal q1Result) {
        this.q1Result = q1Result;
    }

    public void setQ2Result(BigDecimal q2Result) {
        this.q2Result = q2Result;
    }

    public void setQ3Result(BigDecimal q3Result) {
        this.q3Result = q3Result;
    }

    public void setQ4Result(BigDecimal q4Result) {
        this.q4Result = q4Result;
    }
}
