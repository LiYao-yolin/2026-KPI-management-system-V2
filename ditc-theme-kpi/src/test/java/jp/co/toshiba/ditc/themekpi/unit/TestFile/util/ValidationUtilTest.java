//ValidationUtil.javaをテストするクラス
package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import jp.co.toshiba.ditc.themekpi.util.ValidationUtil;
import java.math.BigDecimal;
import java.util.*;
import jp.co.toshiba.ditc.themekpi.unit.TestDate.*;  //LimitUpperDataをインポート

//jp.co.toshiba.ditc.themekpi.util.ValidationUtil;を元に作成

public class ValidationUtilTest {

   
    // isRequiredのテスト(文字)
    @Test
    void CheckisRequired(){
        assertTrue(ValidationUtil.isRequired("test"));
        assertFalse(ValidationUtil.isRequired(""));
        assertFalse(ValidationUtil.isRequired((String) null));
    }

    //isRequiredのテスト(数値)
    @Test
    void CheckisRequiredNumber(){
        assertTrue(ValidationUtil.isRequired(123));
        assertTrue(ValidationUtil.isRequired(14357));
        assertFalse(ValidationUtil.isRequired((Integer) null));
        assertFalse(ValidationUtil.isRequired(0));
        assertFalse(ValidationUtil.isRequired(-123));
    }

    // isMaxlengthのテスト(string)
    @Test
    void CheckisMaxLength(){
        assertTrue(ValidationUtil.isMaxLength(LimitUpperData.LimitString20_1,20));    
        assertTrue(ValidationUtil.isMaxLength(LimitUpperData.LimitString200_1,200));  
        assertFalse(ValidationUtil.isMaxLength(ErrorUpperData.ErrorString20_1,20));  
        assertFalse(ValidationUtil.isMaxLength(LimitUpperData.LimitString200_1,100));  
        assertTrue(ValidationUtil.isMaxLength((String) null,0)); 
    }

    //isMaxlengthのテスト(ストリングリスト)
    @Test
    void CheckisMaxLengthList(){
        assertTrue(ValidationUtil.isMaxLength((String) null, 0));
        List<String> List1 = Arrays.asList(LimitUpperData.LimitString10_1, LimitUpperData.LimitString10_2, LimitUpperData.LimitString10_3);
        List<String> List2 = Arrays.asList(LimitUpperData.LimitString10_1, LimitUpperData.LimitString10_2);
        List<List<String>> lists = Arrays.asList(List1,List2);
        assertTrue(ValidationUtil.isMaxLength(lists, 10));                           
        assertFalse(ValidationUtil.isMaxLength(lists, 9));               
    }

    //isMaxlengthのテスト(整数)
    @Test
    void CheckisMaxLengthNumber(){
        assertTrue(ValidationUtil.isMaxLength((Integer) null,0));
        assertTrue(ValidationUtil.isMaxLength(12345,5));   
        assertTrue(ValidationUtil.isMaxLength(1234567890,10));  
        assertFalse(ValidationUtil.isMaxLength(123456,5));  
        assertFalse(ValidationUtil.isMaxLength(1234567890,9));  
    }

    //isExactLengthのテスト(文字)
    @Test
    void CheckisExactLength(){
        assertTrue(ValidationUtil.isExactLength("",0));    //UnitUpper-Limit(10)
        assertTrue(ValidationUtil.isExactLength(LimitUpperData.LimitString20_1,20));  //UnitUpper-Limit(20)
        assertFalse(ValidationUtil.isExactLength(LimitUpperData.LimitString20_1,19));  //UnitUpper-Error(20)
        assertFalse(ValidationUtil.isExactLength(LimitUpperData.LimitString20_1,21));  //UnitUpper-Error(20)
        assertFalse(ValidationUtil.isExactLength((String) null,0)); 
    }

    //isExactLengthのテスト(整数)
    @Test
    void CheckisExactLengthNumber(){
        assertFalse(ValidationUtil.isExactLength((Integer) null,0));
        assertTrue(ValidationUtil.isExactLength(12345,5));    
        assertTrue(ValidationUtil.isExactLength(1234567890,10));  
        assertFalse(ValidationUtil.isExactLength(123456,4));  
        assertFalse(ValidationUtil.isExactLength(1234567890,9));  
    }

    //isNumberのテスト
    @Test
    void CheckisNumber(){
        assertTrue(ValidationUtil.isNumber("12345"));    
        assertTrue(ValidationUtil.isNumber("0"));  
        assertTrue(ValidationUtil.isNumber("-123456"));  
        assertFalse(ValidationUtil.isNumber("12.34"));  
        assertFalse(ValidationUtil.isNumber("abc"));  
        assertFalse(ValidationUtil.isNumber(""));  
        assertFalse(ValidationUtil.isNumber((String) null));  
    }

    //validateBigDecimalのテスト
    @Test
    void CheckvalidateBigDecimal(){
        BigDecimal[] testData = new BigDecimal[]{new BigDecimal("12345"), new BigDecimal("123.45"), new BigDecimal("-12345"), new BigDecimal("0"),
                                            new BigDecimal("0.1234567891"), new BigDecimal("123456890.123456"),new BigDecimal("9999999999"),
                                            new BigDecimal("1.23456789012345E+21"),new BigDecimal("0.12345678912"),new BigDecimal("123456890.123456")};

        try{
            ValidationUtil.validateBigDecimal((BigDecimal) null,"error","null");
        }catch(IllegalArgumentException e){
            assertTrue(e.getMessage().contains("null"));

        }
        
        for(BigDecimal i : testData){
            try{
                ValidationUtil.validateBigDecimal(i,"error","test");
            }catch(IllegalArgumentException e){
                if(i.equals( new BigDecimal("1.23456789012345E+21")) || i.equals( new BigDecimal("0.12345678912")) || i.equals(new BigDecimal("123456890.123456"))){
                    System.out.println("正常:エラーが投げられました");
                }else{
                    assertFalse(e.getMessage().contains("test"));
                    System.out.println("異常:エラーです"+i);
                }

            }
        }
    }
    
}











