package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.ThemeListItemDto;

import java.util.List;

/**
 * ThemeListItemDtoのテストデータを提供するクラス
 * 
 * <p>テストケースで使用するThemeListItemDtoのインスタンスを生成し、提供します。</p>
 */
public class ThemeListItemDtoTestData {

    // 正常系データ1を返す関数
    public ThemeListItemDto normalData1() {
        return new ThemeListItemDto(
            "1", // id
            "CUST-001", // customId
            "需要予測エンジン強化", // themeName
            "需要予測", // majorThemeCategory
            "流通", // segment
            "機械学習", // techDomain
            "PoC", // lifeCycle
            "データサイエンス室", // themeDivision
            "前島　明透", // ditcMember
            "在庫最適化", // policy
            2026, // fiscalYear
            List.of("戦略投資", "推進活用"), // outcomeMiddleKpi
            true // complete
        );
    }

    // 正常系データ2を返す関数
    public ThemeListItemDto normalData2() {
        return new ThemeListItemDto(
            "2", // id
            "CUST-002", // customId
            "外観検査の精度向上", // themeName
            "スマートファクトリー", // majorThemeCategory
            "製造業", // segment
            "画像処理", // techDomain
            "開発", // lifeCycle
            "品質管理推進部", // themeDivision
            "田中 花子", // ditcMember
            "歩留まり改善", // policy
            2027, // fiscalYear
            List.of("データ活用", "Automation"), // outcomeMiddleKpi
            false // complete
        );
    }

    // 正常系データ3を返す関数
    public ThemeListItemDto normalData3() {
        return new ThemeListItemDto(
            "3", // id
            "CUST-003", // customId
            "予知保全プラットフォーム", // themeName
            "設備保全", // majorThemeCategory
            "社会インフラ", // segment
            "IoT", // techDomain
            "運用", // lifeCycle
            "システム開発部", // themeDivision
            "鈴木 太郎", // ditcMember
            "停止時間削減", // policy
            2031, // fiscalYear
            List.of("2and3.5", "戦略投資", "推進活用"), // outcomeMiddleKpi
            true // complete
        );
    }

    //境界値の上限を満たすデータを返す関数
    public ThemeListItemDto LimitUpper() {
        return new ThemeListItemDto(
            LimitUpperData.LimitString20_1, // id (20 characters)
            LimitUpperData.LimitString10_1, // customId
            LimitUpperData.LimitString30_1, // themeName (30 characters)
            LimitUpperData.LimitString30_1, // majorThemeCategory (30 characters)
            LimitUpperData.LimitString30_1, // segment (30 characters)
            LimitUpperData.LimitString20_1, // techDomain (20 characters)
            LimitUpperData.LimitString30_1, // lifeCycle (30 characters)
            LimitUpperData.LimitString30_1, // themeDivision (30 characters)
            LimitUpperData.LimitString20_1, // ditcMember (20 characters)
            LimitUpperData.LimitString30_1, // policy (30 characters)
            LimitUpperData.LimitYear, // fiscalYear (4 digits)
            List.of(LimitUpperData.LimitString20_1, LimitUpperData.LimitString20_2, LimitUpperData.LimitString20_3), // outcomeMiddleKpi (3 items of 20 characters each)
            true // complete
        );
    }

    //境界値の下限を満たすデータを返す関数
    public ThemeListItemDto LimitLower() {
        return new ThemeListItemDto(
           LimitLowerData.LowerString, // id (1 character)
           LimitLowerData.LowerString, // customId (1 character)
           LimitLowerData.LowerString, // themeName (1 character)
           LimitLowerData.LowerString, // majorThemeCategory (1 character)
           LimitLowerData.LowerString, // segment (1 character)
           LimitLowerData.LowerString, // techDomain (1 character)
           LimitLowerData.LowerString, // lifeCycle (1 character)
           LimitLowerData.LowerString, // themeDivision (1 character)
           LimitLowerData.LowerString, // ditcMember (1 character)
           LimitLowerData.LowerString, // policy (1 character)
           LimitLowerData.LowerYear, // fiscalYear (4 digits)
           List.of(LimitLowerData.LowerString), // outcomeMiddleKpi (1 item of 1 character)          
            false // complete
        );
    }

    private ThemeListItemDto choiceDataNumber(int i){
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
    public ThemeListItemDto makeErrorUpperData(int i,int j) {
        ThemeListItemDtoTestData testData = new ThemeListItemDtoTestData();
        ThemeListItemDto dto = new ThemeListItemDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //IDに異常値セット
           dto.setId(ErrorUpperData.ErrorString20_1);
           return dto;
        } else if(i==1){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値セット
            dto.setCustomId(ErrorUpperData.ErrorString10_1);
            return dto;
        } else if(i==2){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値セット
            dto.setThemeName(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==3){
            dto = testData.choiceDataNumber(j);
            //majorThemeCategoryに異常値セット
            dto.setMajorThemeCategory(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==4){
            dto = testData.choiceDataNumber(j);
            //segmentに異常値セット
            dto.setSegment(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==5){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値セット
            dto.setTechDomain(ErrorUpperData.ErrorString20_1);
            return dto;
        } else if(i==6){
            dto = testData.choiceDataNumber(j);
            //lifeCycleに異常値セット
            dto.setLifeCycle(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==7){
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値セット
            dto.setThemeDivision(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==8){
            dto = testData.choiceDataNumber(j);
            //ditcMemberに異常値セット
            dto.setDitcMember(ErrorUpperData.ErrorString20_1);
            return dto;
        } else if(i==9){
            dto = testData.choiceDataNumber(j);
            //policyに異常値セット
            dto.setPolicy(ErrorUpperData.ErrorString30_1);
            return dto;
        } else if(i==10){
            dto = testData.choiceDataNumber(j);
            //fiscalYearsに異常値セット
           dto.setFiscalYear(ErrorUpperData.ErrorYear);
           return dto;
        } else if(i==11){
            dto = testData.choiceDataNumber(j);
            //outcomeMiddleKpiに異常値セット
           dto.setOutcomeKpiDefinition(List.of(ErrorUpperData.ErrorString20_1,ErrorUpperData.ErrorString20_2,ErrorUpperData.ErrorString20_3,ErrorUpperData.ErrorString20_1));
           return dto;
        } else{
            return null;
        }
    }

    //各フィールドに異常値をセットしたデータ（下限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定
    //その他のフィールドは正常値をセットしたテストデータを返す
    public ThemeListItemDto makeErrorLowerData(int i,int j) {
        ThemeListItemDtoTestData testData = new ThemeListItemDtoTestData();
        ThemeListItemDto dto = new ThemeListItemDto();
        if(i==0){
            dto = testData.choiceDataNumber(j);
            //IDに異常値セット
           dto.setId(ErrorLowerData.LowerString);
           return dto;
        } else if(i==1){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値セット
            dto.setCustomId(ErrorLowerData.LowerString);
            return dto;
        } else if(i==2){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値セット
            dto.setThemeName(ErrorLowerData.LowerString);
            return dto;
        } else if(i==3){
            dto = testData.choiceDataNumber(j);
            //majorThemeCategoryに異常値セット
            dto.setMajorThemeCategory(ErrorLowerData.LowerString);
            return dto;
        } else if(i==4){
            dto = testData.choiceDataNumber(j);
            //segmentに異常値セット
            dto.setSegment(ErrorLowerData.LowerString);
            return dto;
        } else if(i==5){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値セット
            dto.setTechDomain(ErrorLowerData.LowerString);
            return dto;
        } else if(i==6){
            dto = testData.choiceDataNumber(j);
            //lifeCycleに異常値セット
            dto.setLifeCycle(ErrorLowerData.LowerString);
            return dto;
        } else if(i==7){
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値セット
            dto.setThemeDivision(ErrorLowerData.LowerString);
            return dto;
        } else if(i==8){
            dto = testData.choiceDataNumber(j);
            //ditcMemberに異常値セット
            dto.setDitcMember(ErrorLowerData.LowerString);
            return dto;
        } else if(i==9){
            dto = testData.choiceDataNumber(j);
            //policyに異常値セット
            dto.setPolicy(ErrorLowerData.LowerString);
            return dto;
        } else if(i==10){
            dto = testData.choiceDataNumber(j);
            //fiscalYearsに異常値セット
           dto.setFiscalYear(ErrorLowerData.LowerYear);
           return dto;
        } else if(i==11){
            dto = testData.choiceDataNumber(j);
            //outcomeMiddleKpiに異常値セット
           dto.setOutcomeKpiDefinition(List.of());
           return dto;
        } else{
            return null;
        } 

    }
}