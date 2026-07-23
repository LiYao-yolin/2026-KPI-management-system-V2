package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * MiddleKpiのテストデータを提供するクラス
 * 
 * <p>テストケースで使用するMiddleKpiのインスタンスを生成し、提供します。</p>
 */
public class MiddleKpiTestData {

    public MiddleKpi MIDDLE_KPI1 = new MiddleKpi();
    public MiddleKpi MIDDLE_KPI2 = new MiddleKpi();
    public MiddleKpi MIDDLE_KPI3 = new MiddleKpi();

    MiddleKpiTestData() {
        try {
            List<OutcomeKpi> outcomekpi = EntityTestDataFactory.createOutcomeKpiTestData();
            OutcomeKpi outcomeKpi1 = outcomekpi.get(0);
            OutcomeKpi outcomeKpi2 = outcomekpi.get(1);
            OutcomeKpi outcomeKpi3 = outcomekpi.get(2);

            // MIDDLE_KPI1
            MIDDLE_KPI1 = new MiddleKpi(
                outcomeKpi1, // outcomeKpiId
                "外観検査の誤検出率の低減", // definition
                "誤検出率(%)", // measurementItem
                "Ω", // unit
                BigDecimal.valueOf(12.3), // baselineValue
                BigDecimal.valueOf(11.7), // lastYearValue
                BigDecimal.valueOf(10.5), // firstHalfTarget
                BigDecimal.valueOf(9), // annualTarget
                BigDecimal.valueOf(11.2), // q1Result
                BigDecimal.valueOf(10.8), // q2Result
                BigDecimal.valueOf(10.2), // q3Result
                BigDecimal.valueOf(9.5) // q4Result
            );
            MIDDLE_KPI1.setId(1023456);
            MIDDLE_KPI1.setCreatedAt(LocalDateTime.of(2025, 4, 15, 10, 23, 45));
            MIDDLE_KPI1.setUpdatedAt(LocalDateTime.of(2025, 7, 10, 16, 5, 12));

            // MIDDLE_KPI2
            MIDDLE_KPI2 = new MiddleKpi(
                outcomeKpi2, // outcomeKpiId
                "在庫回転率の向上", // definition
                "在庫回転率", // measurementItem
                "Hz", // unit
                BigDecimal.valueOf(4.2), // baselineValue
                BigDecimal.valueOf(4.5), // lastYearValue
                BigDecimal.valueOf(5), // firstHalfTarget
                BigDecimal.valueOf(5.4), // annualTarget
                BigDecimal.valueOf(4.8), // q1Result
                BigDecimal.valueOf(5.1), // q2Result
                BigDecimal.valueOf(5.3), // q3Result
                BigDecimal.valueOf(5.5) // q4Result
            );
            MIDDLE_KPI2.setId(2034567);
            MIDDLE_KPI2.setCreatedAt(LocalDateTime.of(2025, 5, 2, 9, 10, 0));
            MIDDLE_KPI2.setUpdatedAt(LocalDateTime.of(2025, 8, 21, 13, 45, 30));

            // MIDDLE_KPI3
            MIDDLE_KPI3 = new MiddleKpi(
                outcomeKpi3, // outcomeKpiId
                "設備停止時間の最小化", // definition
                "平均修復時間(hr)", // measurementItem
                "W/s", // unit
                BigDecimal.valueOf(1234.5678), // baselineValue
                BigDecimal.valueOf(1180.25), // lastYearValue
                BigDecimal.valueOf(1000), // firstHalfTarget
                BigDecimal.valueOf(950.75), // annualTarget
                BigDecimal.valueOf(1102.3), // q1Result
                BigDecimal.valueOf(1045.75), // q2Result
                BigDecimal.valueOf(980.125), // q3Result
                BigDecimal.valueOf(940.5) // q4Result
            );
            MIDDLE_KPI3.setId(987654321);
            MIDDLE_KPI3.setCreatedAt(LocalDateTime.of(2025, 3, 1, 8, 0, 0));
            MIDDLE_KPI3.setUpdatedAt(LocalDateTime.of(2025, 9, 10, 18, 20, 15));

        } catch (Exception e) {
            System.out.println("CSVファイルエラー");
            System.out.println(e.getMessage());
        }
    }
}