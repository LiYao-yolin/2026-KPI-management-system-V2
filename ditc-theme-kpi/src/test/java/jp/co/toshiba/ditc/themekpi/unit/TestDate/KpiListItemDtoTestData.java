package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.KpiListItemDto;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * KpiListItemDtoのテストデータを提供するクラス
 */
public class KpiListItemDtoTestData {

     public KpiListItemDto normalData1() {

        KpiListItemDto dto = new KpiListItemDto();
        dto.setThemeId(1001);
        dto.setThemeName("次世代AI開発");
        dto.setThemeCustomId("AI2025");
        dto.setFiscalYear(2025);
        dto.setTechDomain("人工知能");
        dto.setMajorThemeCategory("技術革新");
        dto.setSegment("研究開発");
        dto.setLifeCycle("成長期");
        dto.setThemeDivision("開発部門A");
        dto.setDitcMember("田中 太郎");
        dto.setPolicy("smart data");
        // Middle KPI
        Map<String, Map<String, BigDecimal>> middleKpi = new HashMap<>();
        Map<String, BigDecimal> qualityMetrics = new HashMap<>();
        qualityMetrics.put("再現率", BigDecimal.valueOf(0.9532));
        qualityMetrics.put("適合率", BigDecimal.valueOf(0.912));
        middleKpi.put("品質", qualityMetrics);

        Map<String, BigDecimal> costMetrics = new HashMap<>();
        costMetrics.put("検査時間短縮率(%)", BigDecimal.valueOf(15));
        middleKpi.put("コスト", costMetrics);

        dto.setMiddleKpi(middleKpi);

        // Leading KPI
        Map<String, BigDecimal> leadingKpi = new HashMap<>();
        leadingKpi.put("モデル正解率", new BigDecimal("95"));
        leadingKpi.put("学習データ数(images)", new BigDecimal("5000"));
        leadingKpi.put("推論時間(ms)", new BigDecimal("45.3"));

        dto.setLeadingKpi(leadingKpi);

        return dto;
    }

    public KpiListItemDto normalData2() {
        KpiListItemDto dto = new KpiListItemDto();
        dto.setThemeId(1002);
        dto.setThemeName("環境対応素材開発");
        dto.setThemeCustomId("ECO2025");
        dto.setFiscalYear(2025);
        dto.setTechDomain("環境技術");
        dto.setMajorThemeCategory("サステナビリティ");
        dto.setSegment("製品開発");
        dto.setLifeCycle("初期");
        dto.setThemeDivision("材料技術部");
        dto.setDitcMember("King Kazu");
        dto.setPolicy("脱炭素社会の実現");

        // Middle KPI
        Map<String, Map<String, BigDecimal>> middleKpi = new HashMap<>();
        Map<String, BigDecimal> inventoryMetrics = new HashMap<>();
        inventoryMetrics.put("欠品率削減(%)", BigDecimal.valueOf(12.5));
        inventoryMetrics.put("回転率", BigDecimal.valueOf(6.2));
        middleKpi.put("在庫", inventoryMetrics);

        Map<String, BigDecimal> accuracyMetrics = new HashMap<>();
        accuracyMetrics.put("MAPE(%)", BigDecimal.valueOf(0.087));
        middleKpi.put("精度", accuracyMetrics);

        dto.setMiddleKpi(middleKpi);

        // Leading KPI
        Map<String, BigDecimal> leadingKpi = new HashMap<>();
        leadingKpi.put("モデル正解率", BigDecimal.valueOf(0.87));
        leadingKpi.put("特徴量数", BigDecimal.valueOf(120));
        leadingKpi.put("実験サイクル/週", BigDecimal.valueOf(3));

        dto.setLeadingKpi(leadingKpi);

        return dto;
    }

    public KpiListItemDto normalData3() {
        KpiListItemDto dto = new KpiListItemDto();
        dto.setThemeId(1003);
        dto.setThemeName("自動運転制御");
        dto.setThemeCustomId("AUTOCTRL");
        dto.setFiscalYear(2024);
        dto.setTechDomain("モビリティ");
        dto.setMajorThemeCategory("自動運転");
        dto.setSegment("制御技術");
        dto.setLifeCycle("成熟期");
        dto.setThemeDivision("Multi processor");
        dto.setDitcMember("佐藤 一郎");
        dto.setPolicy("モビリティ革新");

        // Middle KPI
        Map<String, Map<String, BigDecimal>> middleKpi = new HashMap<>();
        Map<String, BigDecimal> operationMetrics = new HashMap<>();
        operationMetrics.put("稼働率(%)", BigDecimal.valueOf(98.2345));
        middleKpi.put("稼働", operationMetrics);

        Map<String, BigDecimal> costMetrics = new HashMap<>();
        costMetrics.put("保全費用削減(%)", BigDecimal.valueOf(7));
        costMetrics.put("平均修復時間(hr)", BigDecimal.valueOf(12345.6789));
        middleKpi.put("コスト", costMetrics);

        dto.setMiddleKpi(middleKpi);

        // Leading KPI
        Map<String, BigDecimal> leadingKpi = new HashMap<>();
        leadingKpi.put("モデル正解率", BigDecimal.valueOf(97.123));
        leadingKpi.put("センサー台数", BigDecimal.valueOf(250));
        leadingKpi.put("検知遅延(sec)", BigDecimal.valueOf(1.8));

        dto.setLeadingKpi(leadingKpi);

        return dto;
    }
}