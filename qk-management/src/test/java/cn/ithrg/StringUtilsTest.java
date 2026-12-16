package cn.ithrg;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;

public class StringUtilsTest {
    @Test
    public void test() {
        // 是空就返回false，不是空就返回true
        String s = "";
        String s1 = null;
        String s2 = "   ";
        System.out.println(StringUtils.isNotBlank(s));
        System.out.println(StringUtils.isNotBlank(s1));
        System.out.println(StringUtils.isNotBlank(s2));
    }

}
