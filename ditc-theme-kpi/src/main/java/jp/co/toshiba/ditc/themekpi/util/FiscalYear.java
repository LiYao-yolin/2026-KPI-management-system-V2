package jp.co.toshiba.ditc.themekpi.util;

import java.time.LocalDateTime;

public class FiscalYear {
    private int year;

    private FiscalYear(int year) {
        this.year = year;
    }

    public static FiscalYear current() {
        LocalDateTime currentDate = LocalDateTime.now();
        int currentYear = currentDate.getYear();
        int currentMonth = currentDate.getMonthValue();
        int fiscalYear = determineFiscalYear(currentYear, currentMonth);
        return new FiscalYear(fiscalYear);
    }

    public int getValue() {
        return year;
    }

    private static int determineFiscalYear(int year, int month) {
        if (month >= 4) {
            return year;
        } else {
            return year - 1;
        }
    }
}
