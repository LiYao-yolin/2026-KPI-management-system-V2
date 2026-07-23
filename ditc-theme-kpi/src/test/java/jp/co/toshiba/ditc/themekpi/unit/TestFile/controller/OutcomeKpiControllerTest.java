// package jp.co.toshiba.ditc.themekpi.unit.TestFile.controller;

// import jp.co.toshiba.ditc.themekpi.controller.MiddleKpiController;
// import jp.co.toshiba.ditc.themekpi.controller.OutcomeKpiController;
// import jp.co.toshiba.ditc.themekpi.service.OutcomeMiddleKpiService;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;

// import static org.junit.jupiter.api.Assertions.assertEquals;

// /**
//  * {@link OutcomeKpiController} の単体テストクラス
//  * deleteメソッドが正しいリダイレクト先を返すか検証します
//  */
// class OutcomeKpiControllerTest {

//     @Mock
//     private OutcomeMiddleKpiService outcomeMiddleKpiService;

//     //OutcomeKpiControllerの初期化
//     OutcomeKpiController controller = new OutcomeKpiController();

    
//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);
//     }

//     /**
//      * deleteメソッドが {@code "redirect:/themeKpi/" + themeId; } を返すことを検証します。
//      */
//     @Test
//     void testDelete() {
//         String viewName = controller.deleteOutcomeKpi(1, 2);
//         assertEquals("redirect:/themes/1/outcomeKpis", viewName);
//     }
// }