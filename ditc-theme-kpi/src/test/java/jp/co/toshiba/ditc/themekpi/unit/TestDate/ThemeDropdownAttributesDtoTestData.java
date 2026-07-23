package jp.co.toshiba.ditc.themekpi.unit.TestDate;

import jp.co.toshiba.ditc.themekpi.dto.ThemeDropdownAttributesDto;
import java.util.*;


/**
 * ThemeDropdownAttributesDtoのテストデータを提供するクラス
 */
public class ThemeDropdownAttributesDtoTestData {

    public ThemeDropdownAttributesDto normalData1() {
        ThemeDropdownAttributesDto dto = new ThemeDropdownAttributesDto();
        dto.setMajorThemeCategories(Map.of(1, "テーマ1", 2, "テーマ2"));
        dto.setSegments(Map.of(1, "セグメント1", 2, "セグメント2"));
        dto.setFiscalYears(List.of(2022, 2023, 2024));
        dto.setTechDomains(Map.of(1, "技術領域1", 2, "技術領域2"));
        dto.setLifeCycles(Map.of(1, "ライフサイクル1", 2, "ライフサイクル2"));
        dto.setThemeDivisions(Map.of(1, "部門1", 2, "部門2"));
        dto.setPolicies(Map.of(1, "政策1", 2, "政策2"));
        return dto;
    }

    public ThemeDropdownAttributesDto normalData2() {
        ThemeDropdownAttributesDto dto = new ThemeDropdownAttributesDto();
        dto.setMajorThemeCategories(Map.of(1, "1.1", 2, "2.2"));
        dto.setSegments(Map.of(1, "lifecycle", 2, "server"));
        dto.setFiscalYears(List.of(2021, 2022, 2023));
        dto.setTechDomains(Map.of(1, "adventure", 2, "dop and drag"));
        dto.setLifeCycles(Map.of(1, "server", 2, "console"));
        dto.setThemeDivisions(Map.of(1, "division", 2, "electoric"));
        dto.setPolicies(Map.of(1, "copy", 2, "paste"));
        return dto;
    }

    public ThemeDropdownAttributesDto normalData3() {
        ThemeDropdownAttributesDto dto = new ThemeDropdownAttributesDto();
        dto.setMajorThemeCategories(Map.of(1, "テーマ1.1", 2, "テーマ2.2"));
        dto.setSegments(Map.of(1, "セグメント3.3", 2, "セグメント4.4"));
        dto.setFiscalYears(List.of(2020, 2021, 2022));
        dto.setTechDomains(Map.of(1, "データ更新5.5", 2, "開発領域6.6"));
        dto.setLifeCycles(Map.of(1, "ライフサイクル7.7", 2, "ライフサイクル8.8"));
        dto.setThemeDivisions(Map.of(1, "部門9.9", 2, "部門10.1"));
        dto.setPolicies(Map.of(1, "政策11.11", 2, "政策12.12"));
        return dto;
    }
}