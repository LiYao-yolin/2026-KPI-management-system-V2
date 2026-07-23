package jp.co.toshiba.ditc.themekpi.util;

public class StringUtil {

    public static String trimToNull(String str) {
        if (str == null) {
            return null;
        }
        str = str.replaceAll("^[\\s\\u3000]+", "").replaceAll("[\\s\\u3000]+$", ""); // 先頭と末尾の半角・全角空白を削除
        return str.isEmpty() ? null : str;
    }
}
