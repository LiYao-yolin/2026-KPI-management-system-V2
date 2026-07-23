package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import jp.co.toshiba.ditc.themekpi.util.AchivementRatioFunction;

class AchivementRatioFunctionTest {

    AchivementRatioFunction achivementRatioFunction = new AchivementRatioFunction();

    @Test
    public void testGetValue() {

        BigDecimal result = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("20"),
            new BigDecimal("10"),
            new BigDecimal("1"),
            new BigDecimal("2"),
            new BigDecimal("3"),
            new BigDecimal("30"));

            assertEquals(true,result.compareTo(new BigDecimal("2"))==0);
            System.out.println("result1問題ないです");

        BigDecimal result2 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("5.12"),
            new BigDecimal("3.33"),
            new BigDecimal("0.77"),
            new BigDecimal("1.54"),
            new BigDecimal("2.31"),
            new BigDecimal("23.1"));

            assertEquals(true,result2.compareTo(new BigDecimal("11.0446927374"))==0);
            System.out.println("result2問題ないです");
    }

    @Test void testGetZero(){

        BigDecimal result3 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("10"),
            new BigDecimal("20"),
            new BigDecimal("1"),
            new BigDecimal("2"),
            new BigDecimal("3"),
            new BigDecimal("30"));

        assertEquals(true, result3.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result3問題ないです");

        BigDecimal result4 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("3.33"),
            new BigDecimal("5.12"),
            new BigDecimal("0.77"),
            new BigDecimal("1.54"),
            new BigDecimal("2.31"),
            new BigDecimal("23.1"));

        assertEquals(true, result4.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result4問題ないです");

        BigDecimal result5 = achivementRatioFunction.calculateAchivementRatio(
            null,
            new BigDecimal("10"),
            new BigDecimal("1"),
            new BigDecimal("2"),
            new BigDecimal("3"),
            new BigDecimal("30"));

        assertEquals(true, result5.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result5問題ないです");

        BigDecimal result6 = achivementRatioFunction.calculateAchivementRatio(
            null,
            new BigDecimal("3.33"),
            new BigDecimal("0.77"),
            new BigDecimal("1.54"),
            new BigDecimal("2.31"),
            new BigDecimal("23.1"));

        assertEquals(true, result6.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result6問題ないです");

        BigDecimal result7 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("20"),
            null,
            new BigDecimal("1"),
            new BigDecimal("2"),
            new BigDecimal("3"),
            new BigDecimal("30"));

        assertEquals(true, result7.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result7問題ないです");

        BigDecimal result8 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("5.12"),
            null,
            new BigDecimal("0.77"),
            new BigDecimal("1.54"),
            new BigDecimal("2.31"),
            new BigDecimal("23.1"));

        assertEquals(true, result8.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result8問題ないです");

        BigDecimal result9 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("20"),
            new BigDecimal("10"),
            null,
            null,
            null,
            null);

        assertEquals(true, result9.compareTo(new BigDecimal("0")) == 0);
        System.out.println("result9問題ないです");
    }

    @Test void testGetOtherCase(){

        BigDecimal result10 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("2"),
            new BigDecimal("10"),
            new BigDecimal("1"),
            new BigDecimal("2"),
            new BigDecimal("3"),
            null);

        assertEquals(true, result10.compareTo(new BigDecimal("0.875")) == 0);
        System.out.println("result10問題ないです");

        BigDecimal result11 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("0.512"),
            new BigDecimal("3.33"),
            new BigDecimal("0.77"),
            new BigDecimal("1.54"),
            new BigDecimal("2.31"),
            null);

        assertEquals(true, result11.compareTo(new BigDecimal("0.3619588361")) == 0);
        System.out.println("result11問題ないです");

        BigDecimal result12 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("9"),
            new BigDecimal("10"),
            new BigDecimal("1"),
            new BigDecimal("2"),
            null,
            null);

        assertEquals(true, result12.compareTo(new BigDecimal("8")) == 0);
        System.out.println("result12問題ないです");

        BigDecimal result13 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("0.5"),
            new BigDecimal("3"),
            new BigDecimal("0.77"),
            new BigDecimal("1.1"),
            null,
            null);

        assertEquals(true, result13.compareTo(new BigDecimal("0.76")) == 0);
        System.out.println("result13問題ないです");

        BigDecimal result14 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("2"),
            new BigDecimal("10"),
            new BigDecimal("1"),
            null,
            null,
            null);

        assertEquals(true, result14.compareTo(new BigDecimal("1.125")) == 0);
        System.out.println("result14問題ないです");

        BigDecimal result15 = achivementRatioFunction.calculateAchivementRatio(
            new BigDecimal("0.512"),
            new BigDecimal("3.33"),
            new BigDecimal("0.77"),
            null,
            null,
            null);

        assertEquals(true, result15.compareTo(new BigDecimal("0.9084457062")) == 0);
        System.out.println("result15問題ないです");


    }

}
