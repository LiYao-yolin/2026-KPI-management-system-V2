package jp.co.toshiba.ditc.themekpi.unit.TestFile.util;

import org.junit.jupiter.api.Test;

import jp.co.toshiba.ditc.themekpi.util.StringUtil;

public class StringUtilTest {
    @Test
    public void testTrimToNull() {
        var str1 = "  Hello World  ";
        var str2 = "　　　こんにちは　　　";
        var str3 = """
            　　　　　
                　　　 
            """;
        var str4 = "";
        var str5 = (String) null;
        assert StringUtil.trimToNull(str1).equals("Hello World");
        assert StringUtil.trimToNull(str2).equals("こんにちは");
        assert StringUtil.trimToNull(str3) == null;
        assert StringUtil.trimToNull(str4) == null;
        assert StringUtil.trimToNull(str5) == null;
    }
}
