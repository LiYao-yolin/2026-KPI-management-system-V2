// package jp.co.toshiba.ditc.themekpi.integration.it2.controller;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.test.context.ActiveProfiles;
// import org.springframework.test.web.servlet.MockMvc;
// import org.springframework.test.web.servlet.setup.MockMvcBuilders;
// import org.springframework.web.context.WebApplicationContext;

// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

// /**
//  * テーマに関する結合テスト（IT2）を実施するクラス
//  * 
//  * <p>対象とするエンドポイントは{@code ThemeController}が処理するエンドポイント。</p>
//  */
// @SpringBootTest
// @AutoConfigureMockMvc
// public class ThemeControllerTest {

//     @Autowired
//     private WebApplicationContext webApplicationContext;

//     private MockMvc mockMvc;

//     @BeforeEach
//     public void setup() {
//         this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
//     }

//     /**
//      * {@code GET /themeKpi/new}に対しテーマ基本情報登録画面を返すかどうかを確認する。
//      * @throws Exception test failed
//     //  */
//     @Test
//     void testGetNewThemePage() throws Exception {
//         mockMvc.perform(get("/themeKpi/new"))
//                 .andExpect(status().isOk())
//                 .andExpect(view().name("themeInput"));
//     }
// }
