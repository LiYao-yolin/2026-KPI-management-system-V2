package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.ThemeSearchDto;

import java.util.List;

/**
 * ThemeSearchDtoのテストデータを提供するクラス
 */
public class ThemeSearchDtoTestData {

    //コンストラクタ
    public ThemeSearchDtoTestData() {
    }

    // 正常系データ1を返す関数
    public ThemeSearchDto normalData1(){
        return new ThemeSearchDto(
            List.of(2026, 2027), // fiscalYears
            List.of("品質", "コスト"), // categories
            List.of("需要予測", "スマートファクトリー"), // majorThemeCategories
            List.of("製造業", "流通"), // segments
            List.of("機械学習", "画像処理"), // techDomains
            List.of("企画", "PoC"), // lifeCycles
            List.of("データサイエンス室", "品質管理推進部"), // themeDivisions
            List.of("在庫最適化", "高付加価値化"), // policies
            List.of("前島　明透", "田中 花子"), // ditcMembers
            List.of("戦略投資","推進活用") // outcomeDefinitions
        );
    }

    // 正常系データ2を返す関数
    public ThemeSearchDto normalData2(){
        return new ThemeSearchDto(
            List.of(2028, 2029), // fiscalYears
            List.of("在庫", "精度", "品質", "コスト"), // categories
            List.of("設備保全", "データ活用", "需要予測", "スマートファクトリー"), // majorThemeCategories
            List.of("社会インフラ", "小売", "製造業", "流通"), // segments
            List.of("IoT", "時系列分析", "機械学習", "画像処理"), // techDomains
            List.of("開発", "検証"), // lifeCycles
            List.of("システム開発部", "運用統括室"), // themeDivisions
            List.of("停止時間削減", "品質安定化"), // policies
            List.of("鈴木 太郎", "佐藤 三郎"), // ditcMembers
            List.of("データ活用","Automation") // outcomeDefinitions
        );
    }

    // 正常系データ3を返す関数
    public ThemeSearchDto normalData3(){
        return new ThemeSearchDto(
            List.of(2030, 2031, 2032), // fiscalYears
            List.of("稼働", "セキュリティ", "在庫", "精度", "品質", "コスト"), // categories
            List.of("プラットフォーム", "異常検知", "設備保全", "データ活用", "需要予測", "スマートファクトリー"), // majorThemeCategories
            List.of("社会インフラ", "小売", "製造業", "流通", "公共", "エネルギー"), // segments
            List.of("クラウド", "エッジ", "IoT", "時系列分析", "機械学習", "画像処理"), // techDomains
            List.of("運用", "展開"), // lifeCycles
            List.of("インフラ基盤部", "システム開発統括部"), // themeDivisions
            List.of("運用高度化", "コスト最適化"), // policies
            List.of("高橋 葵", "山田 太一"), // ditcMembers
            List.of("2and3.5","戦略投資","推進活用") // outcomeDefinitions
        );
    }

    //境界値の上限を満たすデータを返す関数
    public ThemeSearchDto LimitUpper (){
        return new ThemeSearchDto(
            List.of(LimitUpperData.LimitYear,LimitUpperData.LimitYear), // fiscalYears
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // categories
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // majorThemeCategories
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // segments
            List.of(LimitUpperData.LimitString20_1,LimitUpperData.LimitString20_2,LimitUpperData.LimitString20_3), // techDomains
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // lifeCycles
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // themeDivisions
            List.of(LimitUpperData.LimitString30_1,LimitUpperData.LimitString30_2,LimitUpperData.LimitString30_3), // policies
            List.of(LimitUpperData.LimitString20_1,LimitUpperData.LimitString20_2,LimitUpperData.LimitString20_3), //ditcMembers
            List.of(LimitUpperData.LimitString20_1,LimitUpperData.LimitString20_2,LimitUpperData.LimitString20_3) // outcomeDefinitions
        );
    }

    //境界値の下限を満たすデータを返す関数
    public ThemeSearchDto LimitLower(){
        return new ThemeSearchDto(
            List.of(LimitLowerData.LowerYear, LimitLowerData.LowerYear), // fiscalYears
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // categories
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // majorThemeCategories
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // segments
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // techDomains
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // lifeCycles
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // themeDivisions
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // policies
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString), // ditcMembers
            List.of(LimitLowerData.LowerString, LimitLowerData.LowerString) // outcomeDefinitions
        );
    }

    private ThemeSearchDto choiceDataNumber(int i){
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
    public ThemeSearchDto makeErrorUpperData(int i,int j) {
        ThemeSearchDtoTestData testData = new ThemeSearchDtoTestData();
        ThemeSearchDto dto = new ThemeSearchDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //fiscalYearsに異常値セット
            dto.setFiscalYears(List.of(ErrorUpperData.ErrorYear,ErrorUpperData.ErrorYear,ErrorUpperData.ErrorYear));
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
             //categoriesに異常値セット
            dto.setCategories(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
             //majorThemeCategoriesに異常値セット
            dto.setMajorThemeCategories(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
             //segmentsに異常値セット
            dto.setSegments(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==4){
            dto = testData.choiceDataNumber(j);
             //techDomainsに異常値セット
            dto.setTechDomains(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==5){
            dto = testData.choiceDataNumber(j);
             //lifeCyclesに異常値セット
            dto.setLifeCycles(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==6){
            dto = testData.choiceDataNumber(j);
             //themeDivisionsに異常値セット
            dto.setThemeDivisions(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==7){
            dto = testData.choiceDataNumber(j);
             //policiesに異常値セット
            dto.setPolicies(List.of(ErrorUpperData.ErrorString30_1,ErrorUpperData.ErrorString30_2,ErrorUpperData.ErrorString30_3));
            return dto;
        }else if(i==8){
            dto = testData.choiceDataNumber(j);
             //ditcMembersに異常値セット
            dto.setDitcMembers(List.of(ErrorUpperData.ErrorString20_1,ErrorUpperData.ErrorString20_2,ErrorUpperData.ErrorString20_3));
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
             //outcomeDefinitionsに異常値セット
            dto.setOutcomeDefinitions(List.of(ErrorUpperData.ErrorString20_1,ErrorUpperData.ErrorString20_2,ErrorUpperData.ErrorString20_3));
            return dto;
        }
    }

    //各フィールドに異常値をセットしたデータ（下限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定
    //その他のフィールドは正常値をセットしたテストデータを返す
    public ThemeSearchDto makeErrorLowerData(int i,int j) {
        ThemeSearchDtoTestData testData = new ThemeSearchDtoTestData();
        ThemeSearchDto dto = new ThemeSearchDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //fiscalYearsに異常値セット
            dto.setFiscalYears(List.of(ErrorLowerData.LowerYear,ErrorLowerData.LowerYear));
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
             //categoriesに異常値セット
            dto.setCategories(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
             //majorThemeCategoriesに異常値セット
            dto.setMajorThemeCategories(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
             //segmentsに異常値セット
            dto.setSegments(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==4){
            dto = testData.choiceDataNumber(j);
             //techDomainsに異常値セット
            dto.setTechDomains(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==5){
            dto = testData.choiceDataNumber(j);
             //lifeCyclesに異常値セット
            dto.setLifeCycles(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==6){
            dto = testData.choiceDataNumber(j);
             //themeDivisionsに異常値セット
            dto.setThemeDivisions(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==7){
            dto = testData.choiceDataNumber(j);
             //policiesに異常値セット
            dto.setPolicies(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else if(i==8){
            dto = testData.choiceDataNumber(j);
             //ditcMembersに異常値セット
            dto.setDitcMembers(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
             //outcomeDefinitionsに異常値セット
            dto.setOutcomeDefinitions(List.of(ErrorLowerData.LowerString, ErrorLowerData.LowerString));
            return dto;
        }
    }

}