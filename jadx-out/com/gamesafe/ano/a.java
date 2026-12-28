package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {
    public static char a(char c9) {
        if (c9 >= 'a' && c9 <= 'z') {
            c9 = (char) (c9 + 5);
            if (c9 <= 'z') {
                return c9;
            }
        } else if (c9 < 'A' || c9 > 'Z' || (c9 = (char) (c9 + 5)) <= 'Z') {
            return c9;
        }
        return (char) (c9 - 26);
    }

    public static java.lang.String a(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < str.length(); i9++) {
            sb.append(a(str.charAt(i9)));
        }
        return sb.toString();
    }
}
