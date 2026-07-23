package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.LeadingKpiInfoDto;

import java.math.BigDecimal;

/**
 * LeadingKpiInfoDtoのテストデータを提供するクラス
 */
public class LeadingKpiInfoDtoTestData {

    public LeadingKpiInfoDto normalData1(){
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiId(2001);
        dto.setLeadingKpiDefinition("売上高の成長率を測定する指標");
        dto.setMeasurementItem("売上高");
        dto.setLastYearValue(BigDecimal.valueOf(123456789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(987654321));
        dto.setAnnualTarget(BigDecimal.valueOf(111111111));
        dto.setBaselineValue(BigDecimal.valueOf(222222222));
        dto.setUnit("百万円");
        return dto;
    }

    public LeadingKpiInfoDto normalData2() {
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiId(2002);
        dto.setLeadingKpiDefinition("顧客満足度の変化を追跡する指標");
        dto.setMeasurementItem("満足度スコア");
        dto.setLastYearValue(BigDecimal.valueOf(0.123456789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(0.987654321));
        dto.setAnnualTarget(BigDecimal.valueOf(0.111111111));
        dto.setBaselineValue(BigDecimal.valueOf(0.222222222));
        dto.setUnit("ポイント");
        return dto;
    }
    
    public LeadingKpiInfoDto normalData3() {
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiId(2003);
        dto.setLeadingKpiDefinition("製品品質の改善度合いを示す指標");
        dto.setMeasurementItem("不良率");
        dto.setLastYearValue(BigDecimal.valueOf(12345.6789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(98765.4321));
        dto.setAnnualTarget(BigDecimal.valueOf(11111.1111));
        dto.setBaselineValue(BigDecimal.valueOf(22222.2222));
        dto.setUnit("%");
        return dto;
    }

    //境界値の上限を満たすデータを返す関数
    public LeadingKpiInfoDto LimitUpper (){
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiId(2003);
        dto.setLeadingKpiDefinition(LimitUpperData.LimitString200_1);
        dto.setMeasurementItem(LimitUpperData.LimitString100_1);
        dto.setLastYearValue(new BigDecimal(LimitUpperData.LimitYear));
        dto.setFirstHalfTarget(LimitUpperData.LimitNumber1);
        dto.setAnnualTarget(LimitUpperData.LimitNumber2);
        dto.setBaselineValue(LimitUpperData.LimitNumber3);
        dto.setUnit(LimitUpperData.LimitString10_1);
        return dto;
    }

    //境界値の下限を満たすデータを返す関数
    public LeadingKpiInfoDto LimitLower (){
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();
        dto.setLeadingKpiId(2003);
        dto.setLeadingKpiDefinition(LimitLowerData.LowerString);
        dto.setMeasurementItem(LimitLowerData.LowerString);
        dto.setLastYearValue(new BigDecimal(LimitLowerData.LowerYear));
        dto.setFirstHalfTarget(LimitLowerData.LowerNumber1);
        dto.setAnnualTarget(LimitLowerData.LowerNumber2);
        dto.setBaselineValue(LimitLowerData.LowerNumber3);
        dto.setUnit(LimitLowerData.LowerString);
        return dto;
    }

    private LeadingKpiInfoDto choiceDataNumber(int i){
        if(i==1){
            return normalData1();
        }else if(i==2){
            return normalData2();
        }else{
            return normalData3();
        }
    }

    //各フィールドに異常値をセットしたデータ（上限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定(特にこだわりがなければ1を指定すればOK)
    //その他のフィールドは正常値をセットしたテストデータを返す
    public LeadingKpiInfoDto makeErrorUpperData(int i,int j) {
        LeadingKpiInfoDtoTestData testData = new LeadingKpiInfoDtoTestData();
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //KpiDefinitionに異常値セット
            dto.setLeadingKpiDefinition(ErrorUpperData.ErrorString200_1);
            return dto;
        }
        else if(i==1){
            dto = testData.choiceDataNumber(j);
            //MeasurementItemに異常値セット
            dto.setMeasurementItem(ErrorUpperData.ErrorString100_1);
            return dto;
        }
        else if(i==2){
            dto = testData.choiceDataNumber(j);
            //LastYearValueに異常値セット
            dto.setLastYearValue(new BigDecimal(ErrorUpperData.ErrorYear));
            return dto;
        }
        else if(i==3){
            dto = testData.choiceDataNumber(j);
            //FirstHalfTargetに異常値セット
            dto.setFirstHalfTarget(ErrorUpperData.ErrorNumber1);
            return dto;
        }
        else if(i==4){
            dto = testData.choiceDataNumber(j);
            //AnnualTargetに異常値セット
            dto.setAnnualTarget(ErrorUpperData.ErrorNumber2);
            return dto;
        }
        else if(i==5){
            dto = testData.choiceDataNumber(j);
            //BaselineValueに異常値セット
            dto.setBaselineValue(ErrorUpperData.ErrorNumber3);
            return dto;
        }
        else{
            dto = testData.choiceDataNumber(j);
            //Unitに異常値セット
            dto.setUnit(ErrorUpperData.ErrorString10_1);
            return dto;
        }
    }

    //各フィールドに異常値をセットしたデータ（下限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定
    //その他のフィールドは正常値をセットしたテストデータを返す
    public LeadingKpiInfoDto makeErrorLowerData(int i,int j) {
        LeadingKpiInfoDtoTestData testData = new LeadingKpiInfoDtoTestData();
        LeadingKpiInfoDto dto = new LeadingKpiInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //KpiDefinitionに異常値セット
            dto.setLeadingKpiDefinition(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==1){
            dto = testData.choiceDataNumber(j);
            //MeasurementItemに異常値セット
            dto.setMeasurementItem(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==2){
            dto = testData.choiceDataNumber(j);
            //LastYearValueに異常値セット
            dto.setLastYearValue(new BigDecimal(ErrorLowerData.LowerYear));
            return dto;
        }
        else if(i==3){
            dto = testData.choiceDataNumber(j);
            //FirstHalfTargetに異常値セット
            dto.setFirstHalfTarget(ErrorLowerData.ErrorLowerNumber1);
            return dto;
        }
        else if(i==4){
            dto = testData.choiceDataNumber(j);
            //AnnualTargetに異常値セット
            dto.setAnnualTarget(ErrorLowerData.ErrorLowerNumber2);
            return dto;
        }
        else if(i==5){
            dto = testData.choiceDataNumber(j);
            //BaselineValueに異常値セット
            dto.setBaselineValue(ErrorLowerData.ErrorLowerNumber3);
            return dto;
        }
        else{
            dto = testData.choiceDataNumber(j);
            //Unitに異常値セット
            dto.setUnit(ErrorLowerData.LowerString);
            return dto;
        }    
    }

}