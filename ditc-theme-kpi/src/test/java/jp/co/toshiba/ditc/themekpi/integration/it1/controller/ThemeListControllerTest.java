package jp.co.toshiba.ditc.themekpi.integration.it1.controller;

import java.util.List;
import jp.co.toshiba.ditc.themekpi.dto.ThemeListItemDto;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import jp.co.toshiba.ditc.themekpi.entity.*;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.EntityTestDataFactory;

/**
 * ThemeListControllerの結合テスト（IT1)
 * <p>対象とするエンドポイントは{@code ThemeListController}が処理するエンドポイント。</p>
 */

@ActiveProfiles("it1")
@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts ={
    "/db/insert_theme.sql", 
    "/db/insert_outcome_kpi.sql",
    "/db/insert_middle_kpi.sql",
    "/db/insert_kpi_target.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
public class ThemeListControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    static private List<Theme> themes;
    static private List<OutcomeKpi> outcomeKpis;
    static private List<MiddleKpi> middleKpis;
    static private List<LeadingKpi> leadingKpis;

    @BeforeAll
    static void setupAll() {
        try {
            themes = EntityTestDataFactory.createThemeTestData();
            outcomeKpis = EntityTestDataFactory.createOutcomeKpiTestData();
            middleKpis = EntityTestDataFactory.createMiddleKpiTestData();
            leadingKpis = EntityTestDataFactory.createLeadingKpiTestData();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("テストデータの初期化に失敗しました: " + e.getMessage(), e);
        }
    }

    
    /*
     * いくつかのデータをHSQLDBに登録した状態で、`@code GET /themeKpi/themeList/{themeID}`へGETリクエストを送信する。
     */
    @Test
     public void testGetThemeList() throws Exception {

        var result = mockMvc.perform(get("/themeKpi/themeList/2025"))
            .andExpect(status().isOk())
            .andExpect(view().name("themeList"))
            .andReturn();

        var modelAndView = result.getModelAndView();
        var model = modelAndView.getModel();
        @SuppressWarnings("unchecked")
        List<ThemeListItemDto> themeLists = (List<ThemeListItemDto>) model.get("themeListItems");
        assertEquals(3, themeLists.size());

        System.out.println("----- OutcomeKpiDefinition -----");

        // for(ThemeListItemDto item : themeLists){
        //     System.out.println("Theme: " + item.getThemeName());
        //     for(int i=0;i<item.getOutcomeKpiDefinition().size();i++){
        //         System.out.println(item.getOutcomeKpiDefinition().get(i));
        //     }
        // }
        

        // 期待されるテーマリストの内容を検証
        for(int i=1;i<3;i++){
            System.out.println(themeLists.get(i).getCustomId());
            System.out.println(themeLists.get(i).getOutcomeKpiDefinition().get(0));

            for(int j=0; j<12; j++){
                if(j==0){
                    if(i==1) checkWord(themeLists.get(i).getCustomId(), "THM001");
                    if (i==2) checkWord(themeLists.get(i).getCustomId(), null);
                    if (i==0) checkWord(themeLists.get(i).getCustomId(), "1234567890");
                }
                else if(j==1){
                    if(i==1) checkWord(themeLists.get(i).getThemeName(),"AIスマートファクトリー実現" );
                    if(i==2) checkWord(themeLists.get(i).getThemeName(), "持続可能エネルギーマネジメント");
                if(i==0) checkWord(themeLists.get(i).getThemeName(),"次世代クラウドインフラストラクチャー");
                }
                else if(j==2){
                    if(i==1) checkWord(themeLists.get(i).getMajorThemeCategory(),"サステナビリティ" );
                    if(i==0) checkWord(themeLists.get(i).getMajorThemeCategory(), "インフラ高度化");
                    if(i==2) checkWord(themeLists.get(i).getMajorThemeCategory(),null);
                }
                else if(j==3){
                    if(i==1) checkWord(themeLists.get(i).getSegment(),"ビル・施設" );
                    if(i==0) checkWord(themeLists.get(i).getSegment(),"デジタルソリューション");
                    if(i==2) checkWord(themeLists.get(i).getSegment(),null);
                }
                else if(j==4){
                    if(i==1) checkWord(themeLists.get(i).getTechDomain(),"AI・機械学習" );
                    if(i==0) checkWord(themeLists.get(i).getTechDomain(),"クラウドコンピューティング" );
                    if(i==2) checkWord(themeLists.get(i).getTechDomain(),null);
                }
                else if(j==5){
                    if(i==1) checkWord(themeLists.get(i).getLifeCycle(),"研究" );
                    if(i==0) checkWord(themeLists.get(i).getLifeCycle(),"開発" );
                    if(i==2) checkWord(themeLists.get(i).getLifeCycle(),null );
                }
                else if(j==6){
                    if(i==1) checkWord(themeLists.get(i).getThemeDivision(),"システム事業部" );
                    if(i==0) checkWord(themeLists.get(i).getThemeDivision(),"研究開発本部" );
                    if(i==2) checkWord(themeLists.get(i).getThemeDivision(),null);
                }
                else if(j==7){
                    if(i==1) checkWord(themeLists.get(i).getDitcMember(),"田中太郎" );
                    if(i==0) checkWord(themeLists.get(i).getDitcMember(),"佐藤花子" );
                    if(i==2) checkWord(themeLists.get(i).getDitcMember(),null);
                }
                else if(j==8){
                    if(i==1) checkWord(themeLists.get(i).getPolicy(),"グリーントランスフォ－メーション" );
                    if(i==0) checkWord(themeLists.get(i).getPolicy(),"人への投資の抜本強化" );
                    if(i==2) checkWord(themeLists.get(i).getPolicy(),null);
                }
                else if(j==9){
                    checkWord(Integer.toString(themeLists.get(i).getFiscalYear()), "2025");
                }
                else if(j==10){
                    if(i==1) checkWord(themeLists.get(i).getOutcomeKpiDefinition().get(0),"売上高" );
                    if(i==0) checkWord(themeLists.get(i).getOutcomeKpiDefinition().get(0),"売上高" );
                    if(i==2) checkWord(themeLists.get(i).getOutcomeKpiDefinition().get(0),"利益率");
                }
            }
        }

    }

    private void checkWord(String actual, String expect){
        assertEquals(expect, actual);
    }
}
