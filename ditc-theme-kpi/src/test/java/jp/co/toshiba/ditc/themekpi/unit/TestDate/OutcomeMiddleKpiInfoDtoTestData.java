package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.OutcomeMiddleKpiInfoDto;

import java.math.BigDecimal;
import java.util.List;

/**
 * OutcomeMiddleKpiInfoDtoのテストデータを提供するクラス
 */
public class OutcomeMiddleKpiInfoDtoTestData {

    public OutcomeMiddleKpiInfoDto normalData1() {

        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();
        dto.setMiddleKpiId(1002);
        dto.setOutcomeKpiDefinitionId(1003);
        dto.setMiddleKpiDefinition("売上高の変化を測定する中間指標");
        dto.setMiddleBusinessProject(List.of(
            List.of("営業部", "プロジェクトA"),
            List.of("技術部", "プロジェクトB")
        ));
        dto.setMeasurementItem("売上高");
        dto.setLastYearValue(BigDecimal.valueOf(123456789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(987654321));
        dto.setAnnualTarget(BigDecimal.valueOf(111111111));
        dto.setBaselineValue(BigDecimal.valueOf(222222222));
        dto.setUnit("百万円");
        return dto;
    }

    public OutcomeMiddleKpiInfoDto normalData2() {
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();
        dto.setMiddleKpiId(4204);
        dto.setOutcomeKpiDefinitionId(1004);
        dto.setMiddleKpiDefinition("顧客満足度を追跡する中間指標");
        dto.setMiddleBusinessProject(List.of(
            List.of("カスタマー部", "kawasaki"),
            List.of("load balance", "小向")
        ));
        dto.setMeasurementItem("満足度スコア");
        dto.setLastYearValue(BigDecimal.valueOf(0.123456789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(0.987654321));
        dto.setAnnualTarget(BigDecimal.valueOf(0.111111111));
        dto.setBaselineValue(BigDecimal.valueOf(0.222222222));
        dto.setUnit("ポイント");
        return dto;
    }

    public OutcomeMiddleKpiInfoDto normalData3() {
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();
        dto.setMiddleKpiId(34567);
        dto.setOutcomeKpiDefinitionId(1005);
        dto.setMiddleKpiDefinition("製品品質の改善度合いを示す中間指標");
        dto.setMiddleBusinessProject(List.of(
            List.of("品質管理部", "hucyu"),
            List.of("projectA", "oosaka")
        ));
        dto.setMeasurementItem("不良率");
        dto.setLastYearValue(BigDecimal.valueOf(12345.6789));
        dto.setFirstHalfTarget(BigDecimal.valueOf(98765.4321));
        dto.setAnnualTarget(BigDecimal.valueOf(11111.1111));
        dto.setBaselineValue(BigDecimal.valueOf(22222.2222));
        dto.setUnit("%");
        return dto;
    }

    public OutcomeMiddleKpiInfoDto LimitUpper(){
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();
        dto.setMiddleKpiId(34567);
        dto.setOutcomeKpiDefinitionId(1005);
        dto.setMiddleKpiDefinition(LimitUpperData.LimitString200_1);
        dto.setMiddleBusinessProject(List.of(
            List.of(LimitUpperData.LimitString20_1, LimitUpperData.LimitString20_2),
            List.of(LimitUpperData.LimitString20_3,LimitUpperData.LimitString20_2 )
        ));
        dto.setMeasurementItem(LimitUpperData.LimitString100_1);
        dto.setLastYearValue(BigDecimal.valueOf(LimitUpperData.LimitYear));
        dto.setFirstHalfTarget(LimitUpperData.LimitNumber1);
        dto.setAnnualTarget(LimitUpperData.LimitNumber2);
        dto.setBaselineValue(LimitUpperData.LimitNumber3);
        dto.setUnit(LimitUpperData.LimitString10_1);
        return dto;
    }

    public OutcomeMiddleKpiInfoDto LimitLower(){
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();
        dto.setMiddleKpiId(1);
        dto.setOutcomeKpiDefinitionId(1);
        dto.setMiddleKpiDefinition(LimitLowerData.LowerString);
        dto.setMiddleBusinessProject(List.of(
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString),
            List.of(LimitLowerData.LowerString,LimitLowerData.LowerString )
        ));
        dto.setMeasurementItem(LimitLowerData.LowerString);
        dto.setLastYearValue(BigDecimal.valueOf(LimitLowerData.LowerYear));
        dto.setFirstHalfTarget(LimitLowerData.LowerNumber1);
        dto.setAnnualTarget(LimitLowerData.LowerNumber2);
        dto.setBaselineValue(LimitLowerData.LowerNumber3);
        dto.setUnit(LimitLowerData.LowerString);
        return dto;
    }

    private OutcomeMiddleKpiInfoDto choiceDataNumber(int i){
        if(i==1){
            return normalData1();
        }else if(i==2){
            return normalData2();
        }else{
            return normalData3();
        }
    }

    public OutcomeMiddleKpiInfoDto makeErrorUpperData(int i,int j) {
        OutcomeMiddleKpiInfoDtoTestData testData = new OutcomeMiddleKpiInfoDtoTestData();
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setMiddleKpiDefinition(ErrorUpperData.ErrorString200_1);
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            dto.setMiddleBusinessProject(List.of(
                List.of(ErrorUpperData.ErrorString20_1, ErrorUpperData.ErrorString20_2),
                List.of(ErrorUpperData.ErrorString20_3,ErrorUpperData.ErrorString20_2 )
            ));
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            dto.setMeasurementItem(ErrorUpperData.ErrorString100_1);
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            dto.setLastYearValue(BigDecimal.valueOf(ErrorUpperData.ErrorYear));
            return dto;
        }else if(i==4){
            dto = testData.choiceDataNumber(j);
            dto.setFirstHalfTarget(ErrorUpperData.ErrorNumber1);
            return dto;
        }else if(i==5){
            dto = testData.choiceDataNumber(j);
            dto.setAnnualTarget(ErrorUpperData.ErrorNumber2);
            return dto;
        }else if(i==6){
            dto = testData.choiceDataNumber(j);
            dto.setBaselineValue(ErrorUpperData.ErrorNumber3);
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
            dto.setUnit(ErrorUpperData.ErrorString10_1);
            return dto;
        }

    }

    public OutcomeMiddleKpiInfoDto makeErrorLowerData(int i,int j) {
        OutcomeMiddleKpiInfoDtoTestData testData = new OutcomeMiddleKpiInfoDtoTestData();
        OutcomeMiddleKpiInfoDto dto = new OutcomeMiddleKpiInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setMiddleKpiDefinition(ErrorLowerData.LowerString);
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            dto.setMiddleBusinessProject(List.of(
                List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString),
                List.of(ErrorLowerData.LowerString,ErrorLowerData.LowerString )
            ));
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            dto.setMeasurementItem(ErrorLowerData.LowerString);
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            dto.setLastYearValue(ErrorLowerData.ErrorLowerNumber1);
            return dto;
        }else if(i==4){
            dto = testData.choiceDataNumber(j);
            dto.setFirstHalfTarget(ErrorLowerData.ErrorLowerNumber2);
            return dto;
        }else if(i==5){
            dto = testData.choiceDataNumber(j);
            dto.setAnnualTarget(ErrorLowerData.ErrorLowerNumber3);
            return dto;
        }else if(i==6){
            dto = testData.choiceDataNumber(j);
            dto.setBaselineValue(ErrorLowerData.ErrorLowerNumber1);
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
            dto.setUnit(ErrorLowerData.LowerString);
            return dto;
        }

    }
}