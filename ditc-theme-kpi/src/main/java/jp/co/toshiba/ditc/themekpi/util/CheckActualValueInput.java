
package jp.co.toshiba.ditc.themekpi.util;
import java.math.BigDecimal;

public class CheckActualValueInput {
    
    int currentYear;
    int currentMonth;

    //コンストラクタ
    public CheckActualValueInput() {
        java.time.LocalDate currentDate = java.time.LocalDate.now();
        this.currentYear = currentDate.getYear();
        this.currentMonth = currentDate.getMonthValue();
    }

    //実績値が入っているかを判断
    public boolean makeFlag(BigDecimal q1, BigDecimal q2, BigDecimal q3, BigDecimal q4, Integer year){

        boolean flag = true;

        if(year == this.currentYear){
            if(this.currentMonth>7 && q1 == null ){
                flag = false;
            } else if(this.currentMonth>10 && q2 == null){
                flag = false;
            }
        }else if(year+1 == this.currentYear){
            if(this.currentMonth>1 && q3 == null){
                flag = false;
            } else if(this.currentMonth>4 && q4 == null){
                flag = false;
            }
        }else if(year<this.currentYear){
            if(q1 == null || q2 == null || q3 == null || q4 == null){
                flag = false;
            }
        }

        return flag;
    }
    



    
}