package jp.co.toshiba.ditc.themekpi.util;

import java.util.Objects;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;

public class EntityComparator {
    public static <T> boolean compareAttribute(T lhs, T rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        try {
            var lhsClass = lhs.getClass();
            var rhsClass = rhs.getClass();
            
            if (!lhsClass.equals(rhsClass)) {
                return false;
            }
            
            var idMethod = lhsClass.getMethod("getId");
            var nameMethod = lhsClass.getMethod("getName");
            var startYearMethod = lhsClass.getMethod("getStartYear");
            var endYearMethod = lhsClass.getMethod("getEndYear");
            
            return Objects.equals(idMethod.invoke(lhs), idMethod.invoke(rhs))
                    && Objects.equals(nameMethod.invoke(lhs), nameMethod.invoke(rhs))
                    && Objects.equals(startYearMethod.invoke(lhs), startYearMethod.invoke(rhs))
                    && Objects.equals(endYearMethod.invoke(lhs), endYearMethod.invoke(rhs));
        } catch (Exception e) {
            throw new RuntimeException("リフレクションエラー: " + e.getMessage(), e);
        }
    }

    public static <T> void assertEqualAttribute(T expected, T actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected == null) {
            throw new AssertionError("Expected attribute is null, but actual is not null.");
        }
        if (actual == null) {
            throw new AssertionError("Actual attribute is null, but expected is not null.");
        }
        try {
            var clazz = expected.getClass();
            if (!clazz.equals(actual.getClass())) {
                throw new AssertionError("Attribute classes do not match: expected " + clazz + ", actual " + actual.getClass());
            }
            
            var idMethod = clazz.getMethod("getId");
            var nameMethod = clazz.getMethod("getName");
            var startYearMethod = clazz.getMethod("getStartYear");
            var endYearMethod = clazz.getMethod("getEndYear");
            
            Object expectedId = idMethod.invoke(expected);
            Object actualId = idMethod.invoke(actual);
            if (!Objects.equals(expectedId, actualId)) {
                throw new AssertionError("Attribute IDs do not match: expected " + expectedId + ", actual " + actualId);
            }
            
            Object expectedName = nameMethod.invoke(expected);
            Object actualName = nameMethod.invoke(actual);
            if (!Objects.equals(expectedName, actualName)) {
                throw new AssertionError("Attribute names do not match: expected " + expectedName + ", actual " + actualName);
            }
            
            Object expectedStartYear = startYearMethod.invoke(expected);
            Object actualStartYear = startYearMethod.invoke(actual);
            if (!Objects.equals(expectedStartYear, actualStartYear)) {
                throw new AssertionError("Attribute start years do not match: expected " + expectedStartYear + ", actual " + actualStartYear);
            }
            
            Object expectedEndYear = endYearMethod.invoke(expected);
            Object actualEndYear = endYearMethod.invoke(actual);
            if (!Objects.equals(expectedEndYear, actualEndYear)) {
                throw new AssertionError("Attribute end years do not match: expected " + expectedEndYear + ", actual " + actualEndYear);
            }
        } catch (Exception e) {
            throw new RuntimeException("リフレクションエラー: " + e.getMessage(), e);
        }
    }

    public static boolean compareDitcMember(DitcMember lhs, DitcMember rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && Objects.equals(lhs.getName(), rhs.getName());
    }

    public static <T> void assertEqualDitcMember(DitcMember expected, DitcMember actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected == null) {
            throw new AssertionError("Expected DitcMember is null, but actual is not null.");
        }
        if (actual == null) {
            throw new AssertionError("Actual DitcMember is null, but expected is not null.");
        }
        if (!Objects.equals(expected.getId(), actual.getId())) {
            throw new AssertionError("DitcMember IDs do not match: expected " + expected.getId() + ", actual " + actual.getId());
        }
        if (!Objects.equals(expected.getName(), actual.getName())) {
            throw new AssertionError("DitcMember names do not match: expected " + expected.getName() + ", actual " + actual.getName());
        }
    }

    public static boolean compareTheme(Theme lhs, Theme rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && Objects.equals(lhs.getCustomId(), rhs.getCustomId())
                && Objects.equals(lhs.getName(), rhs.getName())
                && Objects.equals(lhs.getOverview(), rhs.getOverview())
                && Objects.equals(lhs.getExpectedOutcome(), rhs.getExpectedOutcome())
                && Objects.equals(lhs.getFiscalYear(), rhs.getFiscalYear())
                && compareAttribute(lhs.getTechDomain(), rhs.getTechDomain())
                && compareAttribute(lhs.getMajorThemeCategory(), rhs.getMajorThemeCategory())
                && compareAttribute(lhs.getThemeDivision(), rhs.getThemeDivision())
                && compareAttribute(lhs.getSegment(), rhs.getSegment())
                && compareAttribute(lhs.getPolicy(), rhs.getPolicy())
                && compareAttribute(lhs.getLifeCycle(), rhs.getLifeCycle())
                && compareDitcMember(lhs.getDitcMember(), rhs.getDitcMember());
    }

    public static void assertEqualTheme(Theme expected, Theme actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected == null) {
            throw new AssertionError("Expected Theme is null, but actual is not null.");
        }
        if (actual == null) {
            throw new AssertionError("Actual Theme is null, but expected is not null.");
        }
        if (!Objects.equals(expected.getId(), actual.getId())) {
            throw new AssertionError("Theme IDs do not match: expected " + expected.getId() + ", actual " + actual.getId());
        }
        if (!Objects.equals(expected.getCustomId(), actual.getCustomId())) {
            throw new AssertionError("Theme custom IDs do not match: expected " + expected.getCustomId() + ", actual " + actual.getCustomId());
        }
        if (!Objects.equals(expected.getName(), actual.getName())) {
            throw new AssertionError("Theme names do not match: expected " + expected.getName() + ", actual " + actual.getName());
        }
        if (!Objects.equals(expected.getOverview(), actual.getOverview())) {
            throw new AssertionError("Theme overviews do not match: expected " + expected.getOverview() + ", actual " + actual.getOverview());
        }
        if (!Objects.equals(expected.getExpectedOutcome(), actual.getExpectedOutcome())) {
            throw new AssertionError("Theme expected outcomes do not match: expected " + expected.getExpectedOutcome() + ", actual " + actual.getExpectedOutcome());
        }
        if (!Objects.equals(expected.getFiscalYear(), actual.getFiscalYear())) {
            throw new AssertionError("Theme fiscal years do not match: expected " + expected.getFiscalYear() + ", actual " + actual.getFiscalYear());
        }
        assertEqualAttribute(expected.getTechDomain(), actual.getTechDomain());
        assertEqualAttribute(expected.getMajorThemeCategory(), actual.getMajorThemeCategory());
        assertEqualAttribute(expected.getThemeDivision(), actual.getThemeDivision());
        assertEqualAttribute(expected.getSegment(), actual.getSegment());
        assertEqualAttribute(expected.getPolicy(), actual.getPolicy());
        assertEqualAttribute(expected.getLifeCycle(), actual.getLifeCycle());
        assertEqualDitcMember(expected.getDitcMember(), actual.getDitcMember());
    }

    public static boolean compareOutcomeKpi(OutcomeKpi lhs, OutcomeKpi rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && compareTheme(lhs.getTheme(), rhs.getTheme())
                && compareAttribute(lhs.getKpiDefinition(), rhs.getKpiDefinition());
    }
	public static void assertEqualOutcomeKpi(OutcomeKpi expected, OutcomeKpi actual) {
        if (expected == null && actual == null) {
            return;
        }
        if (expected == null) {
            throw new AssertionError("Expected OutcomeKpi is null, but actual is not null.");
        }
        if (actual == null) {
            throw new AssertionError("Actual OutcomeKpi is null, but expected is not null.");
        }
        if (!Objects.equals(expected.getId(), actual.getId())) {
            throw new AssertionError("OutcomeKpi IDs do not match: expected " + expected.getId() + ", actual " + actual.getId());
        }
        assertEqualTheme(expected.getTheme(), actual.getTheme());
        assertEqualAttribute(expected.getKpiDefinition(), actual.getKpiDefinition());
    }
		public static boolean compareMiddleKpi(MiddleKpi lhs, MiddleKpi rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && compareOutcomeKpi(lhs.getOutcomeKpi(), rhs.getOutcomeKpi())
                && Objects.equals(lhs.getDefinition(), rhs.getDefinition())
                && Objects.equals(lhs.getMeasurementItem(), rhs.getMeasurementItem())
                && Objects.equals(lhs.getUnit(), rhs.getUnit())
                && Objects.equals(lhs.getBaselineValue(), rhs.getBaselineValue())
                && Objects.equals(lhs.getLastYearValue(), rhs.getLastYearValue())
                && Objects.equals(lhs.getFirstHalfTarget(), rhs.getFirstHalfTarget())
                && Objects.equals(lhs.getAnnualTarget(), rhs.getAnnualTarget())
                && Objects.equals(lhs.getQ1Result(), rhs.getQ1Result())
                && Objects.equals(lhs.getQ2Result(), rhs.getQ2Result())
                && Objects.equals(lhs.getQ3Result(), rhs.getQ3Result())
                && Objects.equals(lhs.getQ4Result(), rhs.getQ4Result());
    }

    public static boolean compareKpiTarget(KpiTarget lhs, KpiTarget rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && compareMiddleKpi(lhs.getMiddleKpi(), rhs.getMiddleKpi())
                && Objects.equals(lhs.getBusinessDivision(), rhs.getBusinessDivision())
                && Objects.equals(lhs.getProject(), rhs.getProject());
    }

    public static boolean compareLeadingKpi(LeadingKpi lhs, LeadingKpi rhs) {
        if (lhs == null && rhs == null) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        return Objects.equals(lhs.getId(), rhs.getId())
                && Objects.equals(lhs.getDefinition(), rhs.getDefinition())
                && Objects.equals(lhs.getMeasurementItem(), rhs.getMeasurementItem())
                && Objects.equals(lhs.getUnit(), rhs.getUnit())
                && Objects.equals(lhs.getBaselineValue(), rhs.getBaselineValue())
                && Objects.equals(lhs.getLastYearValue(), rhs.getLastYearValue())
                && Objects.equals(lhs.getFirstHalfTarget(), rhs.getFirstHalfTarget())
                && Objects.equals(lhs.getAnnualTarget(), rhs.getAnnualTarget())
                && Objects.equals(lhs.getQ1Result(), rhs.getQ1Result())
                && Objects.equals(lhs.getQ2Result(), rhs.getQ2Result())
                && Objects.equals(lhs.getQ3Result(), rhs.getQ3Result())
                && Objects.equals(lhs.getQ4Result(), rhs.getQ4Result());
    }
}
