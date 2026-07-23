package jp.co.toshiba.ditc.themekpi.util;

import jp.co.toshiba.ditc.themekpi.entity.DitcMember;
import jp.co.toshiba.ditc.themekpi.entity.KpiTarget;
import jp.co.toshiba.ditc.themekpi.entity.LeadingKpi;
import jp.co.toshiba.ditc.themekpi.entity.MiddleKpi;
import jp.co.toshiba.ditc.themekpi.entity.OutcomeKpi;
import jp.co.toshiba.ditc.themekpi.entity.Theme;

public class EntityCloner {
    @SuppressWarnings("unchecked")
    public static <T> T cloneAttribute(T entity) {
        if (entity == null) {
            return null;
        }
        T newEntity = null;
        try {
            newEntity = (T) entity.getClass().getDeclaredConstructor().newInstance();
            var getIdMethod = entity.getClass().getMethod("getId");
            var setIdMethod = entity.getClass().getMethod("setId", Integer.class);
            var getNameMethod = entity.getClass().getMethod("getName");
            var setNameMethod = entity.getClass().getMethod("setName", String.class);
            var getStartYearMethod = entity.getClass().getMethod("getStartYear");
            var setStartYearMethod = entity.getClass().getMethod("setStartYear", Integer.class);
            var getEndYearMethod = entity.getClass().getMethod("getEndYear");
            var setEndYearMethod = entity.getClass().getMethod("setEndYear", Integer.class);
            var getCreatedAtMethod = entity.getClass().getMethod("getCreatedAt");
            var setCreatedAtMethod = entity.getClass().getMethod("setCreatedAt", java.time.LocalDateTime.class);
            var getUpdatedAtMethod = entity.getClass().getMethod("getUpdatedAt");
            var setUpdatedAtMethod = entity.getClass().getMethod("setUpdatedAt", java.time.LocalDateTime.class);
            var id = getIdMethod.invoke(entity);
            var name = getNameMethod.invoke(entity);
            var startYear = getStartYearMethod.invoke(entity);
            var endYear = getEndYearMethod.invoke(entity);
            var createdAt = getCreatedAtMethod.invoke(entity);
            var updatedAt = getUpdatedAtMethod.invoke(entity);
            setIdMethod.invoke(newEntity, id == null ? null : Integer.valueOf(((Integer)id).intValue()));
            setNameMethod.invoke(newEntity, name == null ? null : new String((String)name));
            setStartYearMethod.invoke(newEntity, startYear == null ? null : Integer.valueOf(((Integer)startYear).intValue()));
            setEndYearMethod.invoke(newEntity, endYear == null ? null : Integer.valueOf(((Integer)endYear).intValue()));
            setCreatedAtMethod.invoke(newEntity, createdAt == null ? null : java.time.LocalDateTime.from((java.time.LocalDateTime)createdAt));
            setUpdatedAtMethod.invoke(newEntity, updatedAt == null ? null : java.time.LocalDateTime.from((java.time.LocalDateTime)updatedAt));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return newEntity;
    }

    public static DitcMember cloneDitcMember(DitcMember member) {
        if (member == null) {
            return null;
        }
        var newMember = new DitcMember();
        var id = member.getId();
        var name = member.getName();
        var createdAt = member.getCreatedAt();
        var updatedAt = member.getUpdatedAt();
        newMember.setId(id == null ? null : Integer.valueOf(id));
        newMember.setName(new String(name == null ? null : name));
        newMember.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newMember.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));
        return newMember;
    }

    public static Theme cloneTheme(Theme theme) {
        if (theme == null) {
            return null;
        }
        var newTheme = new Theme();
        var id = theme.getId();
        var customId = theme.getCustomId();
        var name = theme.getName();
        var overview = theme.getOverview();
        var expectedOutcome = theme.getExpectedOutcome();
        var fiscalYear = theme.getFiscalYear();
        var createdAt = theme.getCreatedAt();
        var updatedAt = theme.getUpdatedAt();
        newTheme.setId(id == null ? null : Integer.valueOf(id));
        newTheme.setCustomId(customId == null ? null : new String(customId));
        newTheme.setName(name == null ? null : new String(name));
        newTheme.setOverview(overview == null ? null : new String(overview));
        newTheme.setExpectedOutcome(expectedOutcome == null ? null : new String(expectedOutcome));
        newTheme.setFiscalYear(fiscalYear == null ? null : Integer.valueOf(fiscalYear));
        newTheme.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newTheme.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));
        
        newTheme.setTechDomain(cloneAttribute(theme.getTechDomain()));
        newTheme.setMajorThemeCategory(cloneAttribute(theme.getMajorThemeCategory()));
        newTheme.setThemeDivision(cloneAttribute(theme.getThemeDivision()));
        newTheme.setDitcMember(cloneDitcMember(theme.getDitcMember()));
        newTheme.setSegment(cloneAttribute(theme.getSegment()));
        newTheme.setPolicy(cloneAttribute(theme.getPolicy()));
        newTheme.setLifeCycle(cloneAttribute(theme.getLifeCycle()));
        return newTheme;
    }

    public static OutcomeKpi cloneOutcomeKpi(OutcomeKpi outcomeKpi) {
        if (outcomeKpi == null) {
            return null;
        }
        
        OutcomeKpi newOutcomeKpi = new OutcomeKpi();
        var id = outcomeKpi.getId();
        var createdAt = outcomeKpi.getCreatedAt();
        var updatedAt = outcomeKpi.getUpdatedAt();
        
        newOutcomeKpi.setId(id == null ? null : Integer.valueOf(id.intValue()));
        newOutcomeKpi.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newOutcomeKpi.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));
        
        newOutcomeKpi.setTheme(cloneTheme(outcomeKpi.getTheme()));
        newOutcomeKpi.setKpiDefinition(cloneAttribute(outcomeKpi.getKpiDefinition()));
        return newOutcomeKpi;
    }

    public static MiddleKpi cloneMiddleKpi(MiddleKpi middleKpi) {
        if (middleKpi == null) {
            return null;
        }
        
        MiddleKpi newMiddleKpi = new MiddleKpi();
        var id = middleKpi.getId();
        var definition = middleKpi.getDefinition();
        var measurementItem = middleKpi.getMeasurementItem();
        var unit = middleKpi.getUnit();
        var baselineValue = middleKpi.getBaselineValue();
        var lastYearValue = middleKpi.getLastYearValue();
        var firstHalfTarget = middleKpi.getFirstHalfTarget();
        var annualTarget = middleKpi.getAnnualTarget();
        var q1Result = middleKpi.getQ1Result();
        var q2Result = middleKpi.getQ2Result();
        var q3Result = middleKpi.getQ3Result();
        var q4Result = middleKpi.getQ4Result();
        var createdAt = middleKpi.getCreatedAt();
        var updatedAt = middleKpi.getUpdatedAt();
        
        newMiddleKpi.setId(id == null ? null : Integer.valueOf(id.intValue()));
        newMiddleKpi.setDefinition(definition == null ? null : String.valueOf(definition));
        newMiddleKpi.setMeasurementItem(measurementItem == null ? null : String.valueOf(measurementItem));
        newMiddleKpi.setUnit(unit == null ? null : String.valueOf(unit));
        newMiddleKpi.setBaselineValue(baselineValue == null ? null : new java.math.BigDecimal(baselineValue.toString()));
        newMiddleKpi.setLastYearValue(lastYearValue == null ? null : new java.math.BigDecimal(lastYearValue.toString()));
        newMiddleKpi.setFirstHalfTarget(firstHalfTarget == null ? null : new java.math.BigDecimal(firstHalfTarget.toString()));
        newMiddleKpi.setAnnualTarget(annualTarget == null ? null : new java.math.BigDecimal(annualTarget.toString()));
        newMiddleKpi.setQ1Result(q1Result == null ? null : new java.math.BigDecimal(q1Result.toString()));
        newMiddleKpi.setQ2Result(q2Result == null ? null : new java.math.BigDecimal(q2Result.toString()));
        newMiddleKpi.setQ3Result(q3Result == null ? null : new java.math.BigDecimal(q3Result.toString()));
        newMiddleKpi.setQ4Result(q4Result == null ? null : new java.math.BigDecimal(q4Result.toString()));
        newMiddleKpi.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newMiddleKpi.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));

        newMiddleKpi.setOutcomeKpi(cloneOutcomeKpi(middleKpi.getOutcomeKpi()));

        return newMiddleKpi;
    }

    public static LeadingKpi cloneLeadingKpi(LeadingKpi leadingKpi) {
        if (leadingKpi == null) {
            return null;
        }
        
        LeadingKpi newLeadingKpi = new LeadingKpi();
        var id = leadingKpi.getId();
        var definition = leadingKpi.getDefinition();
        var measurementItem = leadingKpi.getMeasurementItem();
        var unit = leadingKpi.getUnit();
        var baselineValue = leadingKpi.getBaselineValue();
        var lastYearValue = leadingKpi.getLastYearValue();
        var firstHalfTarget = leadingKpi.getFirstHalfTarget();
        var annualTarget = leadingKpi.getAnnualTarget();
        var q1Result = leadingKpi.getQ1Result();
        var q2Result = leadingKpi.getQ2Result();
        var q3Result = leadingKpi.getQ3Result();
        var q4Result = leadingKpi.getQ4Result();
        var createdAt = leadingKpi.getCreatedAt();
        var updatedAt = leadingKpi.getUpdatedAt();
        
        newLeadingKpi.setId(id == null ? null : Integer.valueOf(id.intValue()));
        newLeadingKpi.setDefinition(definition == null ? null : String.valueOf(definition));
        newLeadingKpi.setMeasurementItem(measurementItem == null ? null : String.valueOf(measurementItem));
        newLeadingKpi.setUnit(unit == null ? null : String.valueOf(unit));
        newLeadingKpi.setBaselineValue(baselineValue == null ? null : new java.math.BigDecimal(baselineValue.toString()));
        newLeadingKpi.setLastYearValue(lastYearValue == null ? null : new java.math.BigDecimal(lastYearValue.toString()));
        newLeadingKpi.setFirstHalfTarget(firstHalfTarget == null ? null : new java.math.BigDecimal(firstHalfTarget.toString()));
        newLeadingKpi.setAnnualTarget(annualTarget == null ? null : new java.math.BigDecimal(annualTarget.toString()));
        newLeadingKpi.setQ1Result(q1Result == null ? null : new java.math.BigDecimal(q1Result.toString()));
        newLeadingKpi.setQ2Result(q2Result == null ? null : new java.math.BigDecimal(q2Result.toString()));
        newLeadingKpi.setQ3Result(q3Result == null ? null : new java.math.BigDecimal(q3Result.toString()));
        newLeadingKpi.setQ4Result(q4Result == null ? null : new java.math.BigDecimal(q4Result.toString()));
        newLeadingKpi.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newLeadingKpi.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));
        
        newLeadingKpi.setTheme(cloneTheme(leadingKpi.getTheme()));
        
        return newLeadingKpi;
    }

    public static KpiTarget cloneKpiTarget(KpiTarget target) {
        if (target == null) {
            return null;
        }
        
        KpiTarget newTarget = new KpiTarget();
        var id = target.getId();
        var businessDivision = target.getBusinessDivision();
        var project = target.getProject();
        var createdAt = target.getCreatedAt();
        var updatedAt = target.getUpdatedAt();
        
        newTarget.setId(id == null ? null : Integer.valueOf(id.intValue()));
        newTarget.setBusinessDivision(businessDivision == null ? null : String.valueOf(businessDivision));
        newTarget.setProject(project == null ? null : String.valueOf(project));
        newTarget.setCreatedAt(createdAt == null ? null : java.time.LocalDateTime.from(createdAt));
        newTarget.setUpdatedAt(updatedAt == null ? null : java.time.LocalDateTime.from(updatedAt));
        
        newTarget.setMiddleKpi(cloneMiddleKpi(target.getMiddleKpi()));
        
        return newTarget;
    }
}
