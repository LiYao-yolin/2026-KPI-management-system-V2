package jp.co.toshiba.ditc.themekpi.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 達成率を表示するために使うクラス
 */


public class AchivementRatioFunction {

    /**
     * 年度末目標値と基準値が同じ値かどうか判断する関数
     * @param annualValue 年度末目標値
     * @param baseValue 基準値
     * @return true: 同じ値, false: 違う値
     */
    private boolean checkSameValue(BigDecimal annualValue, BigDecimal baseValue){
        if(annualValue.compareTo(baseValue) == 0){
            return true;
        }else{
            return false;
        }
    }

    /**
     * 各期末の実績値をチェックし、最新の値を返す関数
     * 実績値がない場合は、0を返す
     * @param q1 第1四半期実績値
     * @param q2 第2四半期実績値
     * @param q3 第3四半期実績値
     * @param q4 第4四半期実績値
     * @return 最新の実績値 or 0
     */
    private BigDecimal getActualValue(BigDecimal q1, BigDecimal q2, BigDecimal q3, BigDecimal q4){
        if(q4 != null){
            return q4;
        }else if(q3 != null){
            return q3;
        }else if(q2 != null){
            return q2;
        }else if(q1 != null){
            return q1;
        }else{
            return null;
        }
    }


    /** 達成率を計算する関数
     * @param annualValue 年度末目標値
     * @param baseValue 基準値
     * @param q1 第1四半期実績値
     * @param q2 第2四半期実績値
     * @param q3 第3四半期実績値
     * @param q4 第4四半期実績値
     * @return AchivementRatio 達成率
     */
    public BigDecimal calculateAchivementRatio(BigDecimal annualValue, BigDecimal baseValue, BigDecimal q1, BigDecimal q2, BigDecimal q3, BigDecimal q4){

        if (annualValue == null || baseValue == null)
            return BigDecimal.ZERO;

        BigDecimal achivementRatio;

        //年度末目標値と基準値がチェック
        if(checkSameValue(annualValue, baseValue)){
            achivementRatio = BigDecimal.ZERO;
            return achivementRatio;
        }else{

            //最新の実績値を取得
            BigDecimal latestActualValue = getActualValue(q1, q2, q3, q4);

            //実績値と年度末目標値がnullかどうかチェック
            if(latestActualValue == null){
                return BigDecimal.ZERO;
            }else{
                BigDecimal denominator = annualValue.subtract(baseValue);
                BigDecimal numerator = latestActualValue.subtract(baseValue);

                //denominatorとnumeratorの積が負になる場合、達成率は0%とする
                if(denominator.multiply(numerator).compareTo(BigDecimal.ZERO) <= 0){
                    achivementRatio = BigDecimal.ZERO;
                }else{
                    achivementRatio = numerator.divide(denominator, 10, RoundingMode.HALF_UP);

                    BigDecimal upperLimit = new BigDecimal("1000000000");
                    BigDecimal scaleDownLimit = new BigDecimal("999999999.999999999");

                    if (achivementRatio.compareTo(upperLimit) >= 0) {
                        achivementRatio = scaleDownLimit;
                    }
                    
                    //achivmentRatioが小数11桁以上になる場合、小数点以下10桁で四捨五入する
                    achivementRatio = achivementRatio.setScale(10, RoundingMode.HALF_UP);


                }
                return achivementRatio;
            }
        }
        
    }

    
}


