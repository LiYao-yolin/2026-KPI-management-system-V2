package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * LeadingKpiのテストデータを提供するクラス
 * 
 * <p>テストケースで使用するLeadingKpiのインスタンスを生成し、提供します。</p>
 */
public class LeadingKpiTestData {

    public LeadingKpi leadingKpi1 = new LeadingKpi();
    public LeadingKpi leadingKpi2 = new LeadingKpi();
    public LeadingKpi leadingKpi3 = new LeadingKpi();

    LeadingKpiTestData() {

        try {
            List<Theme> theme = EntityTestDataFactory.createThemeTestData();
            Theme theme1 = theme.get(0);
            Theme theme2 = theme.get(1);
            Theme theme3 = theme.get(2);

            // leadingKpi1
            leadingKpi1 = new LeadingKpi(
                11001, // id
                theme1, // themeId
                "週間トラフィックの増加率を測定し、施策効果を早期に把握する", // definition
                "サイト訪問数(週)", // measurementItem
                "%", // unit
                BigDecimal.valueOf(12500), // baselineValue
                BigDecimal.valueOf(11890.25), // lastYearValue
                BigDecimal.valueOf(13500), // firstHalfTarget
                BigDecimal.valueOf(15000), // annualTarget
                BigDecimal.valueOf(12980.5), // q1Result
                BigDecimal.valueOf(13820.75), // q2Result
                BigDecimal.valueOf(14210), // q3Result
                BigDecimal.valueOf(14950.25) // q4Result
            );
            leadingKpi1.setCreatedAt(LocalDateTime.of(2025, 4, 10, 9, 12, 34));
            leadingKpi1.setUpdatedAt(LocalDateTime.of(2025, 7, 22, 18, 5, 10));

            // leadingKpi2
            leadingKpi2 = new LeadingKpi(
                11002, // id
                theme2, // themeId
                "新規リード獲得率の変動をモニタリングし、施策の方向性を調整する", // definition
                "新規リード率(%)", // measurementItem
                "W", // unit
                BigDecimal.valueOf(0.1825), // baselineValue
                BigDecimal.valueOf(0.174), // lastYearValue
                BigDecimal.valueOf(0.19), // firstHalfTarget
                BigDecimal.valueOf(0.205), // annualTarget
                BigDecimal.valueOf(0.188), // q1Result
                BigDecimal.valueOf(0.1975), // q2Result
                BigDecimal.valueOf(0.201), // q3Result
                BigDecimal.valueOf(0.203) // q4Result
            );
            leadingKpi2.setCreatedAt(LocalDateTime.of(2025, 5, 2, 11, 0, 0));
            leadingKpi2.setUpdatedAt(LocalDateTime.of(2025, 8, 18, 14, 45, 20));

            // leadingKpi3
            leadingKpi3 = new LeadingKpi(
                11003, // id
                theme3, // themeId
                "アプリのエッジ推論性能を継続計測して改善サイクルを回す", // definition
                "推論遅延(ms)", // measurementItem
                "W/t", // unit
                BigDecimal.valueOf(45.6789), // baselineValue
                BigDecimal.valueOf(52.1), // lastYearValue
                BigDecimal.valueOf(40), // firstHalfTarget
                BigDecimal.valueOf(35.5), // annualTarget
                BigDecimal.valueOf(43.25), // q1Result
                BigDecimal.valueOf(39.875), // q2Result
                BigDecimal.valueOf(36.45), // q3Result
                BigDecimal.valueOf(34.9) // q4Result
            );
            leadingKpi3.setCreatedAt(LocalDateTime.of(2025, 3, 15, 8, 30, 45));
            leadingKpi3.setUpdatedAt(LocalDateTime.of(2025, 9, 1, 17, 22, 10));

        } catch (Exception e) {
            System.out.println("CSVファイルエラー");
            System.out.println(e.getMessage());
        }
    }
}