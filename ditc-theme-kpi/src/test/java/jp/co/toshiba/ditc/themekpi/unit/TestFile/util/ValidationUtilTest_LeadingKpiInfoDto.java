package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import org.junit.jupiter.api.Test;

import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.LeadingKpiInfoDtoTestData;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;

public class ValidationUtilTest_LeadingKpiInfoDto {

    LeadingKpiInfoDtoTestData testData = new LeadingKpiInfoDtoTestData();


    private void announceResult(int i,LeadingKpiInfoDto dto){

        if(i==0){
            try{
                ValidationUtil.validateLeadingKpiInfoDto(dto);
                System.out.println("正常なデータに対しては例外が発生しません");
            }catch(Exception e){
                System.out.println("正常なデータに対して例外が発生しました");
                System.out.println(e.getMessage());
            }
        }else{
            try{
                ValidationUtil.validateLeadingKpiInfoDto(dto);
                System.out.println("異常なデータに対して例外が発生していません。エラーです。実行は"+i+"回目です");
            }catch(Exception e){
                System.out.println("異常なデータに対して例外が発生しました。正常な動作です。実行は"+i+"回目です");
                System.out.println(e.getMessage());
            }
        }
        
    }

    //正常系テスト
    @Test
    public void testNormalLeadingKpiInfoDto() {
        LeadingKpiInfoDto dto = testData.normalData1();
        announceResult(0,dto);
    }

    //境界値上限テスト
    @Test
    public void testLimitUpperLeadingKpiInfoDto() {
        LeadingKpiInfoDto dto = testData.LimitUpper();
        announceResult(0,dto);
    }

    //境界値下限テスト
    @Test
    public void testLimitLowerLeadingKpiInfoDto() {
        LeadingKpiInfoDto dto = testData.LimitLower();
        announceResult(0,dto);
    }

    //エラー系上限テスト
    @Test
    public void testErrorUpperLeadingKpiInfoDto() {
        for(int i=4;i<14;i++){

            if(i==4){
                //先行指標なしの場合
                LeadingKpiInfoDto dto = testData.normalData1();
                dto.setLeadingKpiDefinition(null);
                announceResult(i,dto);
            }else if(i==5){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(0,1);
                announceResult(i,dto);
            }else if (i==6){
                //計測項目なしの場合
                LeadingKpiInfoDto dto = testData.normalData1();
                dto.setMeasurementItem(null);
                announceResult(i,dto);
            }else if (i==7){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(1,1);
                announceResult(i,dto);
            }else if (i==8){
                LeadingKpiInfoDto dto = testData.normalData1();
                dto.setUnit(null);
                announceResult(i,dto);
            }else if (i==9){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(6,1);
                announceResult(i,dto);
            }else if (i==10){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(2,1);
                announceResult(i,dto);
            }else if (i==11){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(3,1);
                announceResult(i,dto);
            }else if (i==12){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(4,1);
                announceResult(i,dto);
            }else if (i==13){
                LeadingKpiInfoDto dto = testData.makeErrorUpperData(5,1);
                announceResult(i,dto);
            }
        }
    }

    //エラー系下限テスト
    @Test
    public void testErrorLowerLeadingKpiInfoDto() {
        
        for(int i=14;i<21;i++){
            if(i==14){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(0,1);
                announceResult(i,dto);
            }else if (i==15){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(1,1);
                announceResult(i,dto);
            }else if (i==16){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(2,1);
                announceResult(i,dto);
            }else if (i==17){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(3,1);
                announceResult(i,dto);
            }else if (i==18){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(4,1);
                announceResult(i,dto);
            }else if (i==19){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(5,1);
                announceResult(i,dto);
            }else if (i==20){
                LeadingKpiInfoDto dto = testData.makeErrorLowerData(6,1);
                announceResult(i,dto);
            }
        }
    }

}