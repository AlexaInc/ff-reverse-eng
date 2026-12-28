package com.gamesafe.ano;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {
    public static char a(char c5) {
        if (c5 >= 'a' && c5 <= 'z') {
            c5 = (char) (c5 + 5);
            if (c5 <= 'z') {
                return c5;
            }
        } else if (c5 < 'A' || c5 > 'Z' || (c5 = (char) (c5 + 5)) <= 'Z') {
            return c5;
        }
        return (char) (c5 - 26);
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < str.length(); i5++) {
            sb.append(a(str.charAt(i5)));
        }
        return sb.toString();
    }
}
