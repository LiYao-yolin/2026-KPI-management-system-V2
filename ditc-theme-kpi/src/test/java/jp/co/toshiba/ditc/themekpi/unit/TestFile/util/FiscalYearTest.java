
package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import jp.co.toshiba.ditc.themekpi.util.FiscalYear;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class FiscalYearTest {

    @Test
    void testFiscalYearValue() {
        int yearValue = FiscalYear.current().getValue();
        assertTrue(yearValue == 2025);
    }
}