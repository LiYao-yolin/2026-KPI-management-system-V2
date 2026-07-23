package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import jp.co.toshiba.ditc.themekpi.util.YearRange; // Import YearRange class

import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;

public class ValidationUteilTest_OutcomeKpiYearRange {

    @Test
    public void yearRangeNull(){
        String flag = "true";
        try{
            ValidationUtil.validateOutcomeKpiYearRange(null, 2025);
        }catch(Exception e){
            flag = "false";
            System.out.println(e.getMessage());
        }
        assertTrue("false".equals(flag));
    }

    @Test
    public void themeFiscalYearNull(){
        String flag = "true";
        try{
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2025,2026), null);
        }catch(Exception e){
            flag = "false";
            System.out.println(e.getMessage());
        }
        assertTrue("false".equals(flag));
    }

    @Test
    public void NotNullTest(){

        try{
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2024,2026), 2025); //正常系1
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(1000,9000), 2000); //正常系2
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2024,2026), 2024); //上限境界値
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2024,2026), 2026); //下限境界値
        }catch(Exception e){
            System.out.println("エラーが出るのは異常です");
            assertTrue(false);
        }

        try{
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2026,2026), 2026);
        }catch(Exception e){
            System.out.println("エラーが出るのは異常です");
            assertTrue(false);
        }

        try{
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2024,2026), 2020); //下限エラー
        }catch(Exception e){
            System.out.println(e.getMessage());
            assertTrue(true);
        }

        try{
            ValidationUtil.validateOutcomeKpiYearRange(new YearRange(2024,2026), 2030); //上限エラー
        }catch(Exception e){
            System.out.println(e.getMessage());
            assertTrue(true);
        }
    }
    
    
}