package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.*;

/**
 * ThemeInfoDtoのテストデータを提供するクラス
 */
public class ThemeInfoDtoTestData {

    // 正常系データ1を返す関数
    public ThemeInfoDto normalData1() {
        ThemeInfoDto dto = new ThemeInfoDto();
        dto.setThemeCustomId("AI2025");
        dto.setFiscalYear(2026);
        dto.setTechDomain("材料工学");
        dto.setThemeName("新素材開発プロジェクト");
        dto.setThemeDivision("先端技術開発部");
        return dto;
    }

    // 正常系データ2を返す関数
    public ThemeInfoDto normalData2() {
        ThemeInfoDto dto = new ThemeInfoDto();
        dto.setThemeCustomId("ECO2025");
        dto.setFiscalYear(2027);
        dto.setTechDomain("機械学習");
        dto.setThemeName("画像認識アルゴリズム最適化");
        dto.setThemeDivision("データサイエンス室");
        return dto;
    }

    // 正常系データ3を返す関数
    public ThemeInfoDto normalData3() {
        ThemeInfoDto dto = new ThemeInfoDto();
        dto.setThemeCustomId("AUTOCTRL");
        dto.setFiscalYear(2031);
        dto.setTechDomain("組込み");
        dto.setThemeName("IoTセンサーデータ統合");
        dto.setThemeDivision("システム開発統括部");
        return dto;
    }

    //境界値の上限を満たすデータを返す関数
    public ThemeInfoDto  LimitUpper() {
        ThemeInfoDto dto = new ThemeInfoDto();
        dto.setThemeCustomId(LimitUpperData.LimitString10_1);
        dto.setThemeName(LimitUpperData.LimitString20_1);
        dto.setFiscalYear(LimitUpperData.LimitYear);
        dto.setTechDomain(LimitUpperData.LimitString20_1);
        dto.setThemeDivision(LimitUpperData.LimitString30_1);
        return dto;
    }

    //境界値の下限を満たすデータを返す関数
    public ThemeInfoDto  LimitLower() {
        ThemeInfoDto dto = new ThemeInfoDto();
        dto.setThemeCustomId(LimitLowerData.LowerString);
        dto.setThemeName(LimitLowerData.LowerString);
        dto.setFiscalYear(LimitLowerData.LowerYear);
        dto.setTechDomain(LimitLowerData.LowerString);
        dto.setThemeDivision(LimitLowerData.LowerString);
        return dto;
    }

    private ThemeInfoDto choiceDataNumber(int i){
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
    public ThemeInfoDto makeErrorUpperData(int i,int j) {
        ThemeInfoDtoTestData testData = new ThemeInfoDtoTestData();
        ThemeInfoDto dto = new ThemeInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setThemeCustomId(ErrorUpperData.ErrorString10_1);
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値をセット
            dto.setThemeName(ErrorUpperData.ErrorString20_1);
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            //fiscalYearに異常値をセット
            dto.setFiscalYear(ErrorUpperData.ErrorYear);
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値をセット
            dto.setTechDomain(ErrorUpperData.ErrorString20_1);
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値をセット
            dto.setThemeDivision(ErrorUpperData.ErrorString30_1);
            return dto;
        }
    }

    //各フィールドに異常値をセットしたデータ（下限）
    //引数iでどのフィールドに異常値をセットするか指定
    //引数jで正常値データのパターンを指定
    //その他のフィールドは正常値をセットしたテストデータを返す
    public ThemeInfoDto makeErrorLowerData(int i,int j) {
        ThemeInfoDtoTestData testData = new ThemeInfoDtoTestData();
        ThemeInfoDto dto = new ThemeInfoDto();

        if(i==0){
            dto = testData.choiceDataNumber(j);
            //customIdに異常値をセット
            dto.setThemeCustomId(ErrorLowerData.LowerString);
            return dto;
        }else if(i==1){
            dto = testData.choiceDataNumber(j);
            //themeNameに異常値をセット
            dto.setThemeName(ErrorLowerData.LowerString);
            return dto;
        }else if(i==2){
            dto = testData.choiceDataNumber(j);
            //fiscalYearに異常値をセット
            dto.setFiscalYear(ErrorLowerData.LowerYear);
            return dto;
        }else if(i==3){
            dto = testData.choiceDataNumber(j);
            //techDomainに異常値をセット
            dto.setTechDomain(ErrorLowerData.LowerString);
            return dto;
        }else{
            dto = testData.choiceDataNumber(j);
            //themeDivisionに異常値をセット
            dto.setThemeDivision(ErrorLowerData.LowerString);
            return dto;
        }
    }
        
}