package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.*;
import java.util.*;

/**
 * ThemeListItemDtoのテストデータを提供するクラス
 * 
 * <p>テストケースで使用するThemeListItemDtoのインスタンスを生成し、提供します。</p>
 */
public class ThemeKpiDetailsDtoTestData {

    // 正常系データ1を返す関数
    public ThemeKpiDetailsDto normalData1() {

        LeadingKpiTestData leadingKpiTestData = new LeadingKpiTestData();
        MiddleKpiTestData middleKpiTestData = new MiddleKpiTestData();

        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();
        dto.setCustomId("AI2025");
        dto.setFiscalYear(2026);
        dto.setTechDomain("機械学習");
        dto.setMajorThemeCategory("スマートファクトリー");
        dto.setThemeName("外観検査の高精度化");
        dto.setThemeDivision("検査自動化推進室");
        dto.setDitcMember("前島　明透");
        dto.setSegment("製造業");
        dto.setPolicy("高付加価値化推進");
        dto.setLifeCycle("PoC");
        dto.setThemeOverview("工場ラインの外観検査における誤検出を削減し、再検査工数を低減するための深層学習モデルと運用基盤の検証を行う。");
        dto.setExpectedOutcome("欠陥検出の再現率95%を目標に、誤警報率を2ポイント以上改善し、検査時間を20%短縮する。");
        dto.setOutcomeMiddleKpi(Map.of("電力供給", List.of(middleKpiTestData.MIDDLE_KPI1, middleKpiTestData.MIDDLE_KPI2)));
        dto.setLeadingKpi(List.of(leadingKpiTestData.leadingKpi1, leadingKpiTestData.leadingKpi2));
        return dto;
    }

    // 正常系データ2を返す関数
    public ThemeKpiDetailsDto normalData2() {
        LeadingKpiTestData leadingKpiTestData = new LeadingKpiTestData();
        MiddleKpiTestData middleKpiTestData = new MiddleKpiTestData();

        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();
        dto.setCustomId("ECO2025");
        dto.setFiscalYear(2027);
        dto.setTechDomain("データサイエンス");
        dto.setMajorThemeCategory("需要予測");
        dto.setThemeName("店舗在庫最適化");
        dto.setThemeDivision("サプライチェーン改革部");
        dto.setDitcMember("田中 花子");
        dto.setSegment("流通");
        dto.setPolicy("在庫回転率向上");
        dto.setLifeCycle("開発");
        dto.setThemeOverview("時系列需要予測を活用して店舗在庫を最適化し、欠品と過剰在庫の双方を抑制するソリューションを構築する。");
        dto.setExpectedOutcome("欠品率を30%削減し、在庫回転率を15%向上。店舗オペレーションへの導入を全店の30%で実施。");
        dto.setOutcomeMiddleKpi(Map.of("AI Generation", List.of(middleKpiTestData.MIDDLE_KPI1, middleKpiTestData.MIDDLE_KPI3)));
        dto.setLeadingKpi(List.of(leadingKpiTestData.leadingKpi1, leadingKpiTestData.leadingKpi3));
        return dto;
    }

    // 正常系データ3を返す関数
    public ThemeKpiDetailsDto normalData3() {
        LeadingKpiTestData leadingKpiTestData = new LeadingKpiTestData();
        MiddleKpiTestData middleKpiTestData = new MiddleKpiTestData();

        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();
        dto.setCustomId("AUTOCTRL");
        dto.setFiscalYear(2031);
        dto.setTechDomain("IoT");
        dto.setMajorThemeCategory("設備予知保全");
        dto.setThemeName("異常検知プラットフォーム");
        dto.setThemeDivision("システム開発統括部");
        dto.setDitcMember("鈴木 太郎");
        dto.setSegment("社会インフラ");
        dto.setPolicy("停止時間最小化");
        dto.setLifeCycle("運用/展開");
        dto.setThemeOverview("各種センサーデータを統合し、エッジでの異常検知とクラウドでの分析を組み合わせた予知保全基盤を展開する。");
        dto.setExpectedOutcome("設備停止時間を20%削減し、保全コストを10%低減。3拠点での継続運用を確立。");
        dto.setOutcomeMiddleKpi(Map.of("AI開発", List.of(middleKpiTestData.MIDDLE_KPI1, middleKpiTestData.MIDDLE_KPI2, middleKpiTestData.MIDDLE_KPI3)));
        dto.setLeadingKpi(List.of(leadingKpiTestData.leadingKpi1, leadingKpiTestData.leadingKpi2, leadingKpiTestData.leadingKpi3));
        return dto;
    }

    //境界値の上限を満たすデータを返す関数
    public ThemeKpiDetailsDto LimitUpper(){
        LeadingKpiTestData leadingKpiTestData = new LeadingKpiTestData();
        MiddleKpiTestData middleKpiTestData = new MiddleKpiTestData();

        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();
        dto.setCustomId(LimitUpperData.LimitString10_1); // 10文字
        dto.setFiscalYear(LimitUpperData.LimitYear);
        dto.setTechDomain(LimitUpperData.LimitString20_1); // 20文字
        dto.setMajorThemeCategory(LimitUpperData.LimitString30_1); // 30文字
        dto.setThemeName(LimitUpperData.LimitString30_1); // 30文字
        dto.setThemeDivision(LimitUpperData.LimitString30_1); // 30文字
        dto.setDitcMember(LimitUpperData.LimitString20_1); // 20文字
        dto.setSegment(LimitUpperData.LimitString30_1); // 30文字
        dto.setPolicy(LimitUpperData.LimitString30_1); // 30文字
        dto.setLifeCycle(LimitUpperData.LimitString30_1); // 30文字
        dto.setThemeOverview(LimitUpperData.LimitString500_1); // 500文字
        dto.setExpectedOutcome(LimitUpperData.LimitString500_1); // 500文字
        dto.setOutcomeMiddleKpi(Map.of("AI開発", List.of(middleKpiTestData.MIDDLE_KPI1, middleKpiTestData.MIDDLE_KPI2, middleKpiTestData.MIDDLE_KPI3)));
        dto.setLeadingKpi(List.of(leadingKpiTestData.leadingKpi1, leadingKpiTestData.leadingKpi2, leadingKpiTestData.leadingKpi3));

        return dto;
    }

    //境界値の下限を満たすデータを返す関数
    public ThemeKpiDetailsDto LimitLower(){
        LeadingKpiTestData leadingKpiTestData = new LeadingKpiTestData();
        MiddleKpiTestData middleKpiTestData = new MiddleKpiTestData();

        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();
        dto.setCustomId(LimitLowerData.LowerString); 
        dto.setFiscalYear(LimitLowerData.LowerYear);
        dto.setTechDomain(LimitLowerData.LowerString); 
        dto.setMajorThemeCategory(LimitLowerData.LowerString); 
        dto.setThemeName(LimitLowerData.LowerString); 
        dto.setThemeDivision(LimitLowerData.LowerString); 
        dto.setDitcMember(LimitLowerData.LowerString); 
        dto.setSegment(LimitLowerData.LowerString); 
        dto.setPolicy(LimitLowerData.LowerString); 
        dto.setLifeCycle(LimitLowerData.LowerString); 
        dto.setThemeOverview(LimitLowerData.LowerString); 
        dto.setExpectedOutcome(LimitLowerData.LowerString); 
        dto.setOutcomeMiddleKpi(Map.of("AI開発", List.of(middleKpiTestData.MIDDLE_KPI1, middleKpiTestData.MIDDLE_KPI2, middleKpiTestData.MIDDLE_KPI3)));
        dto.setLeadingKpi(List.of(leadingKpiTestData.leadingKpi1, leadingKpiTestData.leadingKpi2, leadingKpiTestData.leadingKpi3));

        return dto;
    }

    private ThemeKpiDetailsDto choiceDataNumber(int i){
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
    public ThemeKpiDetailsDto makeErrorUpperData(int i,int j) {
        ThemeKpiDetailsDtoTestData testData = new ThemeKpiDetailsDtoTestData();
        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setCustomId(ErrorUpperData.ErrorString10_1);
            return dto;
        }
        else if(i==1){
            dto = testData.choiceDataNumber(j);
            //fiscalYearに異常値をセット
            dto.setFiscalYear(ErrorUpperData.ErrorYear);
            return dto;
        }
        else if(i==2){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値をセット
            dto.setTechDomain(ErrorUpperData.ErrorString20_1);
            return dto;
        }
        else if(i==3){
            dto = testData.choiceDataNumber(j);
            //majorThemeCategoryに異常値をセット
            dto.setMajorThemeCategory(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==4){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値をセット
            dto.setThemeName(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==5){
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値をセット
            dto.setThemeDivision(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==6){
            dto = testData.choiceDataNumber(j);
            //ditcMemberに異常値をセット
            dto.setDitcMember(ErrorUpperData.ErrorString20_1);
            return dto;
        }
        else if(i==7){
            dto = testData.choiceDataNumber(j);
            //segmentに異常値をセット
            dto.setSegment(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==8){
            dto = testData.choiceDataNumber(j);
            //policyに異常値をセット
            dto.setPolicy(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==9){
            dto = testData.choiceDataNumber(j);
            //lifeCycleに異常値をセット
            dto.setLifeCycle(ErrorUpperData.ErrorString30_1);
            return dto;
        }
        else if(i==10){
            dto = testData.choiceDataNumber(j);
            //themeOverviewに異常値をセット
            dto.setThemeOverview(ErrorUpperData.ErrorString500_1);
            return dto;
        }
        else{
            dto = testData.choiceDataNumber(j);
            //expectedOutcomeに異常値をセット
            dto.setExpectedOutcome(ErrorUpperData.ErrorString500_1);
            return dto;
        }
    }

    //各フィールドに異常値をセットしたデータ（下限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定
    //その他のフィールドは正常値をセットしたテストデータを返す
    public ThemeKpiDetailsDto makeErrorLowerData(int i,int j) {
        ThemeKpiDetailsDtoTestData testData = new ThemeKpiDetailsDtoTestData();
        ThemeKpiDetailsDto dto = new ThemeKpiDetailsDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setCustomId(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==1){
            dto = testData.choiceDataNumber(j);
            //fiscalYearに異常値をセット
            dto.setFiscalYear(ErrorLowerData.LowerYear);
            return dto;
        }
        else if(i==2){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値をセット
            dto.setTechDomain(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==3){
            dto = testData.choiceDataNumber(j);
            //majorThemeCategoryに異常値をセット
            dto.setMajorThemeCategory(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==4){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値をセット
            dto.setThemeName(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==5){
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値をセット
            dto.setThemeDivision(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==6){
            dto = testData.choiceDataNumber(j);
            //ditcMemberに異常値をセット
            dto.setDitcMember(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==7){
            dto = testData.choiceDataNumber(j);
            //segmentに異常値をセット
            dto.setSegment(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==8){
            dto = testData.choiceDataNumber(j);
            //policyに異常値をセット
            dto.setPolicy(ErrorLowerData.LowerString);
            return dto;
        }
        else if(i==9){
            dto = testData.choiceDataNumber(j);
            //lifeCycleに異常値をセット
            dto.setLifeCycle(ErrorLowerData.LowerString);
            return dto;
        }else if(i==10){
            dto = testData.choiceDataNumber(j);
            //themeOverviewに異常値をセット
            dto.setThemeOverview(ErrorLowerData.LowerString);
            return dto;
        }
        else{
            dto = testData.choiceDataNumber(j);
            //expectedOutcomeに異常値をセット
            dto.setExpectedOutcome(ErrorLowerData.LowerString);
            return dto;
        }
    }
}