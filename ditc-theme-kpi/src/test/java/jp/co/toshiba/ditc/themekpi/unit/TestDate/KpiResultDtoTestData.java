package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.KpiResultDto;

import java.math.BigDecimal;

/**
 * KpiResultDtoのテストデータを提供するクラス
    */

public class KpiResultDtoTestData {

    public KpiResultDto normalData1(){
        KpiResultDto kpiResultDto = new KpiResultDto();
        kpiResultDto.setQ1Result(BigDecimal.valueOf(123456789));
        kpiResultDto.setQ2Result(BigDecimal.valueOf(987654321));
        kpiResultDto.setQ3Result(BigDecimal.valueOf(111111111));
        kpiResultDto.setQ4Result(BigDecimal.valueOf(222222222));
        return kpiResultDto;
    }

    public KpiResultDto normalData2() {
        KpiResultDto kpiResultDto = new KpiResultDto();
        kpiResultDto.setQ1Result(BigDecimal.valueOf(0.123456789));
        kpiResultDto.setQ2Result(BigDecimal.valueOf(0.987654321));
        kpiResultDto.setQ3Result(BigDecimal.valueOf(0.111111111));
        kpiResultDto.setQ4Result(BigDecimal.valueOf(0.2222222));
        return kpiResultDto;
    }

    public KpiResultDto normalData3() {
        KpiResultDto kpiResultDto = new KpiResultDto();
        kpiResultDto.setQ1Result(BigDecimal.valueOf(12345.6789));
        kpiResultDto.setQ2Result(BigDecimal.valueOf(98765.4321));
        kpiResultDto.setQ3Result(BigDecimal.valueOf(11111.1111));
        kpiResultDto.setQ4Result(BigDecimal.valueOf(22222.2222));
        return kpiResultDto;
    }

    public KpiResultDto LimitUpper() {
        KpiResultDto kpiResultDto = new KpiResultDto();
        kpiResultDto.setQ1Result(LimitUpperData.LimitNumber1);
        kpiResultDto.setQ2Result(LimitUpperData.LimitNumber2);
        kpiResultDto.setQ3Result(LimitUpperData.LimitNumber3);
        kpiResultDto.setQ4Result(LimitUpperData.LimitNumber1);
        return kpiResultDto;
    }

    public KpiResultDto LimitLower() {
        KpiResultDto kpiResultDto = new KpiResultDto();
        kpiResultDto.setQ1Result(LimitLowerData.LowerNumber1);
        kpiResultDto.setQ2Result(LimitLowerData.LowerNumber2);
        kpiResultDto.setQ3Result(LimitLowerData.LowerNumber3);
        kpiResultDto.setQ4Result(LimitLowerData.LowerNumber1);
        return kpiResultDto;
    }

    private KpiResultDto choiceDataNumber(int i){
        if(i==1){
            return normalData1();
        }else if(i==2){
            return normalData2();
        }else{
            return normalData3();
        }
    }

    public KpiResultDto makeErrorUpperData(int i,int j) {
        KpiResultDtoTestData testData = new KpiResultDtoTestData();
        KpiResultDto dto = new KpiResultDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            dto.setQ1Result(ErrorUpperData.ErrorNumber1);
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            dto.setQ2Result(ErrorUpperData.ErrorNumber2);
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            dto.setQ3Result(ErrorUpperData.ErrorNumber3);
        }else{
            dto = testData.choiceDataNumber(j);
            dto.setQ4Result(ErrorUpperData.ErrorNumber1);
        }
        return dto;
    }

    public KpiResultDto makeErrorLowerData(int i,int j) {
        KpiResultDtoTestData testData = new KpiResultDtoTestData();
        KpiResultDto dto = new KpiResultDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            dto.setQ1Result(ErrorLowerData.ErrorLowerNumber1);
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            dto.setQ2Result(ErrorLowerData.ErrorLowerNumber2);
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            dto.setQ3Result(ErrorLowerData.ErrorLowerNumber3);
        }else{
            dto = testData.choiceDataNumber(j);
            dto.setQ4Result(ErrorLowerData.ErrorLowerNumber1);
        }
        return dto;
    }
    
}