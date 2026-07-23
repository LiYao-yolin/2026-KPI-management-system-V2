//ValidationUtil.javaをテストするクラス
package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;
import org.junit.jupiter.api.Test;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;
import java.util.*;
import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.*;

//jp.co.toshiba.ditc.themekpi.util.ValidationUtil;を元に作成

public class ValidationUtilTest_ThemeEntity {

    TechDomain techDomain = new TechDomain();
    MajorThemeCategory majorThemeCategory = new MajorThemeCategory();
    ThemeDivision themeDivision = new ThemeDivision();
    DitcMember ditcMember = new DitcMember();
    Segment segment = new Segment();
    Policy policy = new Policy();
    LifeCycle lifeCycle = new LifeCycle();
    

    private Theme setTestData(){

        Theme testData = new Theme();

        try{
            List<Theme> list = EntityTestDataFactory.createThemeTestData();
            testData = list.get(0);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return testData;

    }

    //CheckvalidateThemeEntityの結果を出力するメソッド
    private void announceResult(int i, Theme theme){

        if(i==0){
            try{
                ValidationUtil.validateThemeEntity(theme);
                System.out.println("正常です");
            }catch(IllegalArgumentException e){
                System.out.println("i="+i+":エラーが出るのは異常です");
            }
        }else{
            try{
                ValidationUtil.validateThemeEntity(theme);
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
                System.out.println("i="+i+":エラーが出るのは正常です");
            }
        }
    }

    
    //validateThemeEntityの正常系テスト
    @Test
    void CheckvalidateThemeEntity_plane(){
        Theme testData = this.setTestData();
        this.announceResult(0, testData);
    }

    //validateThemeEntityの上限値テスト
    @Test
    void CheckvalidateThemeEntity_LimitUpper(){

        Theme testData = new Theme();

        //制約上限値をセット
        testData.setName(LimitUpperData.LimitString30_1);
        testData.setCustomId(LimitUpperData.LimitString10_1);
        testData.setOverview(LimitUpperData.LimitString500_1);
        testData.setExpectedOutcome(LimitUpperData.LimitString500_2);
        testData.setFiscalYear(9999);

        techDomain.setName(LimitUpperData.LimitString20_1);
        testData.setTechDomain(techDomain);

        majorThemeCategory.setName(LimitUpperData.LimitString30_1);
        testData.setMajorThemeCategory(majorThemeCategory);

        themeDivision.setName(LimitUpperData.LimitString30_1);
        testData.setThemeDivision(themeDivision);

        ditcMember.setName(LimitUpperData.LimitString20_1);
        testData.setDitcMember(ditcMember);

        segment.setName(LimitUpperData.LimitString30_2);
        testData.setSegment(segment);

        policy.setName(LimitUpperData.LimitString30_3);
        testData.setPolicy(policy);

        lifeCycle.setName(LimitUpperData.LimitString30_3);
        testData.setLifeCycle(lifeCycle);

        //テスト実行
        this.announceResult(0, testData);

    }



    //validateThemeEntityの上限値エラーテスト
    @Test
    void CheckvalidateThemeEntity(){

        String log;
        Theme testData = this.setTestData();

        //Themeエンティティの各変数を順番にエラー値に変更してテスト
        for(int i=1;i<15;i++){
           
            if(i==1){

                log = testData.getName();
                testData.setName((String)null);
                this.announceResult(i, testData);
                testData.setName(log);

            }else if(i==2){

                log = testData.getName();
                testData.setName(ErrorUpperData.ErrorString30_1);
                this.announceResult(i, testData);
                testData.setName(log);

            }else if(i==3){

                log = testData.getCustomId();
                testData.setCustomId(ErrorUpperData.ErrorString10_1);
                this.announceResult(i, testData);
                testData.setCustomId(log);

            }else if(i==4){

                log = testData.getOverview();
                testData.setOverview(ErrorUpperData.ErrorString500_1);
                this.announceResult(i, testData);
                testData.setOverview(log);

            }else if(i==5){

                log = testData.getExpectedOutcome();
                testData.setExpectedOutcome(ErrorUpperData.ErrorString500_2);
                this.announceResult(i, testData);
                testData.setExpectedOutcome(log);

            }else if(i==6){

                Integer logInt = testData.getFiscalYear();
                testData.setFiscalYear(null);
                this.announceResult(i, testData);
                testData.setFiscalYear(logInt);

            }else if(i==7){

                log = testData.getFiscalYear().toString();
                testData.setFiscalYear(ErrorUpperData.ErrorYear);
                this.announceResult(i, testData);
                testData.setFiscalYear(Integer.valueOf(log));

            }else if(i==8){

                log = techDomain.getName();
                techDomain.setName(ErrorUpperData.ErrorString20_1);
                testData.setTechDomain((techDomain));
                this.announceResult(i, testData);
                techDomain.setName(log);
                testData.setTechDomain(techDomain);

            }else if(i==9){

                log = majorThemeCategory.getName();
                majorThemeCategory.setName(ErrorUpperData.ErrorString30_1);
                testData.setMajorThemeCategory((majorThemeCategory));
                this.announceResult(i, testData);
                majorThemeCategory.setName(log);
                testData.setMajorThemeCategory(majorThemeCategory);

            }else if(i==10){

                log = themeDivision.getName();
                themeDivision.setName(ErrorUpperData.ErrorString30_1);
                testData.setThemeDivision((themeDivision));
                this.announceResult(i, testData);
                themeDivision.setName(log);
                testData.setThemeDivision(themeDivision);

            }else if(i==11){

                log = ditcMember.getName();
                ditcMember.setName(ErrorUpperData.ErrorString20_1);
                testData.setDitcMember((ditcMember));
                this.announceResult(i, testData);
                ditcMember.setName(log);
                testData.setDitcMember(ditcMember);

            }else if(i==12){

                log = segment.getName();
                segment.setName(ErrorUpperData.ErrorString30_2);
                testData.setSegment((segment));
                this.announceResult(i, testData);
                segment.setName(log);
                testData.setSegment(segment);

            }else if(i==13){

                log = policy.getName();
                policy.setName(ErrorUpperData.ErrorString30_3);
                testData.setPolicy((policy));
                this.announceResult(i, testData);
                policy.setName(log);
                testData.setPolicy(policy);

            }else if(i==14){

                log = lifeCycle.getName();
                lifeCycle.setName(ErrorUpperData.ErrorString30_3);
                testData.setLifeCycle((lifeCycle));
                this.announceResult(i, testData);
                lifeCycle.setName(log);
                testData.setLifeCycle(lifeCycle);

            }
        }
    }

    //validateThemeEntityの下限値テスト
    @Test
    void CheckvalidateThemeEntity_Lower(){

        Theme testData = new Theme();
        
        //下限値データをセット
        testData.setName(LimitLowerData.LowerString);
        testData.setCustomId(LimitLowerData.LowerString);
        testData.setOverview(LimitLowerData.LowerString);
        testData.setExpectedOutcome(LimitLowerData.LowerString);
        testData.setFiscalYear(LimitLowerData.LowerYear);
        techDomain.setName(LimitLowerData.LowerString);
        testData.setTechDomain(techDomain);
        majorThemeCategory.setName(LimitLowerData.LowerString);
        testData.setMajorThemeCategory(majorThemeCategory);
        themeDivision.setName(LimitLowerData.LowerString);
        testData.setThemeDivision(themeDivision);
        ditcMember.setName(LimitLowerData.LowerString);
        testData.setDitcMember(ditcMember);
        segment.setName(LimitLowerData.LowerString);
        testData.setSegment(segment);
        policy.setName(LimitLowerData.LowerString);
        testData.setPolicy(policy);
        lifeCycle.setName(LimitLowerData.LowerString);
        testData.setLifeCycle(lifeCycle);

        //テスト実行
        this.announceResult(0, testData);

    }

    //validateThemeEntityの下限値エラーテスト
    @Test
    void CheckvalidateThemeEntity_LimitLower(){

        String log;
        Theme testData = this.setTestData();

        for(int i=1;i<8;i++){
           
            if(i==1){

                log = testData.getName();
                testData.setName(ErrorLowerData.LowerString);
                this.announceResult(i, testData);
                testData.setName(log);

            }else if(i==2){

                log = testData.getCustomId();
                testData.setCustomId(ErrorLowerData.LowerString);
                this.announceResult(i, testData);
                testData.setCustomId(log);

            }else if(i==3){

                log = testData.getOverview();
                testData.setOverview(ErrorLowerData.LowerString);
                this.announceResult(i, testData);
                testData.setOverview(log);

            }else if(i==4){

                log = testData.getExpectedOutcome();
                testData.setExpectedOutcome(ErrorLowerData.LowerString);
                this.announceResult(i, testData);
                testData.setExpectedOutcome(log);

            }else if(i==5){

                Integer logInt = testData.getFiscalYear();
                testData.setFiscalYear(ErrorLowerData.LowerYear);
                this.announceResult(i, testData);
                testData.setFiscalYear(logInt);

            }else if(i==6){

                log = techDomain.getName();
                techDomain.setName(ErrorLowerData.LowerString);
                testData.setTechDomain((techDomain));
                this.announceResult(i, testData);
                techDomain.setName(log);
                testData.setTechDomain(techDomain);

            }else if(i==7){

                log = majorThemeCategory.getName();
                majorThemeCategory.setName(ErrorLowerData.LowerString);
                testData.setMajorThemeCategory((majorThemeCategory));
                this.announceResult(i, testData);
                majorThemeCategory.setName(log);
                testData.setMajorThemeCategory(majorThemeCategory);
            }
        }
    }

}