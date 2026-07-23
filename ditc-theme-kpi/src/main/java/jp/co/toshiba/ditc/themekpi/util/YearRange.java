package jp.co.toshiba.ditc.themekpi.util;

public record YearRange(Integer startYear, Integer endYear) {

    public boolean isValidForTheme(Integer themeFiscalYear) {
        if (endYear == null) 
            return startYear == null ? false : startYear <= themeFiscalYear;
        return startYear <= themeFiscalYear && endYear >= themeFiscalYear;
    }
}
