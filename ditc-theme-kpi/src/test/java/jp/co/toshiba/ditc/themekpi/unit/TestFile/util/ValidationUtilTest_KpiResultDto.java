package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import org.junit.jupiter.api.Test;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.KpiResultDtoTestData;

public class ValidationUtilTest_KpiResultDto {

    KpiResultDtoTestData testData = new KpiResultDtoTestData();

    private void announceResult(int i, jp.co.toshiba.ditc.themekpi.dto.KpiResultDto dto){

        if(i==0){
            try{
                jp.co.toshiba.ditc.themekpi.util.ValidationUtil.validateKpiResultDto(dto);
                System.out.println("正常なデータに対しては例外が発生しません");
            }catch(Exception e){
                System.out.println("正常なデータに対して例外が発生しました");
                System.out.println(e.getMessage());
            }
        }else{
            try{
                jp.co.toshiba.ditc.themekpi.util.ValidationUtil.validateKpiResultDto(dto);
                System.out.println("異常なデータに対して例外が発生していません。エラーです。実行は"+i+"回目です");
            }catch(Exception e){
                System.out.println("異常なデータに対して例外が発生しました。正常な動作です。実行は"+i+"回目です");
                System.out.println(e.getMessage());
            }
        }
    }

    //正常系テスト
    @Test
    public void testNormalKpiResultDto() {
        KpiResultDto dto = testData.normalData1();
        announceResult(0,dto);
    }

    //境界値上限テスト
    @Test
    public void testLimitUpperKpiResultDto() {
        KpiResultDto dto = testData.LimitUpper();
        announceResult(0,dto);
    }

    //境界値下限テスト
    @Test
    public void testLimitLowerKpiResultDto() {
        KpiResultDto dto = testData.LimitLower();
        announceResult(0,dto);
    }

    //エラー系上限テスト
    @Test
    public void testErrorUpperKpiReusltDto() {
        for(int i=4;i<8;i++){

            if(i==4){
                KpiResultDto dto = testData.makeErrorUpperData(1, 1);
                announceResult(i,dto);
            }else if(i==5){
                KpiResultDto dto = testData.makeErrorUpperData(2, 1);
                announceResult(i,dto);
            }else if(i==6){
                KpiResultDto dto = testData.makeErrorUpperData(3, 1);
                announceResult(i,dto);
            }else if(i==7){
                KpiResultDto dto = testData.makeErrorUpperData(4, 1);
                announceResult(i,dto);
            }
        }
    }

    //エラー系下限テスト
    @Test
    public void testErrorLowerKpiReusltDto() {
        for(int i=8;i<12;i++){

            if(i==8){
                KpiResultDto dto = testData.makeErrorLowerData(1, 1);
                announceResult(i,dto);
            }else if(i==9){
                KpiResultDto dto = testData.makeErrorLowerData(2, 1);
                announceResult(i,dto);
            }else if(i==10){
                KpiResultDto dto = testData.makeErrorLowerData(3, 1);
                announceResult(i,dto);
            }else if(i==11){
                KpiResultDto dto = testData.makeErrorLowerData(4, 1);
                announceResult(i,dto);
            }
        }
    }
    
}