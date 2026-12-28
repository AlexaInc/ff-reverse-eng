package P2;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f1942a = {"appSecret", "app_secret", "token", "Authorization", "authorization"};

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f1943a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f1944b;

        private a(int i5, boolean z5) {
            this.f1943a = i5;
            this.f1944b = z5;
        }
    }

    private static boolean a(String str, int i5, int i6) {
        while (i5 < i6) {
            if (str.charAt(i5) == ':') {
                return true;
            }
            i5++;
        }
        return false;
    }

    private static int b(String str, char c5, int i5, int i6) {
        while (i5 < i6) {
            if (str.charAt(i5) == c5) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    private static int c(String str, String str2, int i5, int i6) {
        while (i5 <= i6 - str2.length()) {
            if (str.startsWith(str2, i5)) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    private static int d(String str, int i5) {
        if (!g(str.charAt(i5))) {
            return -1;
        }
        while (i5 < str.length() && g(str.charAt(i5))) {
            i5++;
        }
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5 <= 255) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r3 >= 3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r9 >= r8.length()) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        if (r8.charAt(r9) == '.') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int e(java.lang.String r8, int r9) {
        /*
            r0 = 46
            r1 = -1
            if (r9 <= 0) goto L14
            int r2 = r9 + (-1)
            char r2 = r8.charAt(r2)
            boolean r3 = java.lang.Character.isLetterOrDigit(r2)
            if (r3 != 0) goto L13
            if (r2 != r0) goto L14
        L13:
            return r1
        L14:
            r2 = 0
            r3 = 0
        L16:
            r4 = 4
            if (r3 >= r4) goto L5a
            r4 = 0
            r5 = 0
        L1b:
            int r6 = r8.length()
            r7 = 3
            if (r9 >= r6) goto L3c
            char r6 = r8.charAt(r9)
            boolean r6 = java.lang.Character.isDigit(r6)
            if (r6 == 0) goto L3c
            if (r4 >= r7) goto L3c
            int r5 = r5 * 10
            char r6 = r8.charAt(r9)
            int r5 = r5 + r6
            int r5 = r5 + (-48)
            int r9 = r9 + 1
            int r4 = r4 + 1
            goto L1b
        L3c:
            if (r4 == 0) goto L59
            r4 = 255(0xff, float:3.57E-43)
            if (r5 <= r4) goto L43
            goto L59
        L43:
            if (r3 >= r7) goto L56
            int r4 = r8.length()
            if (r9 >= r4) goto L55
            char r4 = r8.charAt(r9)
            if (r4 == r0) goto L52
            goto L55
        L52:
            int r9 = r9 + 1
            goto L56
        L55:
            return r1
        L56:
            int r3 = r3 + 1
            goto L16
        L59:
            return r1
        L5a:
            int r2 = r8.length()
            if (r9 >= r2) goto L6d
            char r8 = r8.charAt(r9)
            boolean r2 = java.lang.Character.isLetterOrDigit(r8)
            if (r2 != 0) goto L6c
            if (r8 != r0) goto L6d
        L6c:
            return r1
        L6d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.f.e(java.lang.String, int):int");
    }

    private static boolean f(char c5) {
        if (Character.isDigit(c5)) {
            return true;
        }
        if (c5 < 'a' || c5 > 'f') {
            return c5 >= 'A' && c5 <= 'F';
        }
        return true;
    }

    private static boolean g(char c5) {
        return c5 == ':' || c5 == '.' || Character.isDigit(c5) || f(c5);
    }

    private static boolean h(String str, int i5, int i6) {
        return e(str, i5) == i6;
    }

    private static boolean i(String str, int i5, int i6) {
        if (i5 > 0) {
            char charAt = str.charAt(i5 - 1);
            if (Character.isLetterOrDigit(charAt) || charAt == ':' || charAt == '.') {
                return false;
            }
        }
        if (!k(str, i5, i6)) {
            return false;
        }
        if (i6 >= str.length()) {
            return true;
        }
        char charAt2 = str.charAt(i6);
        return (Character.isLetterOrDigit(charAt2) || charAt2 == ':' || charAt2 == '.') ? false : true;
    }

    private static boolean j(char c5) {
        return Character.isLetterOrDigit(c5) || c5 == '_';
    }

    private static boolean k(String str, int i5, int i6) {
        int i7;
        if (c(str, ":::", i5, i6) >= 0) {
            return false;
        }
        int c5 = c(str, "::", i5, i6);
        if (c5 >= 0 && c(str, "::", c5 + 2, i6) >= 0) {
            return false;
        }
        if (b(str, '.', i5, i6) >= 0) {
            int l5 = l(str, ':', i5, i6);
            if (l5 < i5 || !h(str, l5 + 1, i6)) {
                return false;
            }
            i6 = l5;
            i7 = 2;
        } else {
            i7 = 0;
        }
        int i8 = 0;
        while (i5 < i6) {
            if (str.charAt(i5) == ':') {
                i5++;
            } else {
                int i9 = i5;
                while (i9 < i6 && str.charAt(i9) != ':') {
                    if (!f(str.charAt(i9))) {
                        return false;
                    }
                    i9++;
                }
                int i10 = i9 - i5;
                if (i10 == 0 || i10 > 4) {
                    return false;
                }
                i8++;
                i5 = i9;
            }
        }
        int i11 = i8 + i7;
        return c5 >= 0 ? i11 < 8 : i11 == 8;
    }

    private static int l(String str, char c5, int i5, int i6) {
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            if (str.charAt(i7) == c5) {
                return i7;
            }
        }
        return -1;
    }

    static String m(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] split = str.split("\\.", -1);
        if (split.length == 4) {
            return split[2] + "." + split[3];
        }
        String[] split2 = str.split(":", -1);
        if (split2.length >= 3) {
            String str2 = split2[split2.length - 2] + ":" + split2[split2.length - 1];
            if (!str2.equals(":")) {
                return str2;
            }
        }
        return r(str.length());
    }

    public static String n(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int length = str.length();
        if (length <= 4) {
            return "***";
        }
        int i5 = length >= 10 ? 3 : 1;
        return str.substring(0, i5) + "***" + str.substring(length - i5);
    }

    public static String o(String str) {
        int d5;
        if (str == null || str.isEmpty()) {
            return str;
        }
        int i5 = 0;
        StringBuilder sb = null;
        int i6 = 0;
        while (i5 < str.length()) {
            int e5 = e(str, i5);
            if (e5 <= i5 && (d5 = d(str, i5)) > i5) {
                if (a(str, i5, d5) && i(str, i5, d5)) {
                    e5 = d5;
                } else {
                    i5 = d5;
                }
            }
            if (e5 > i5) {
                if (sb == null) {
                    sb = new StringBuilder(str.length());
                }
                sb.append((CharSequence) str, i6, i5);
                sb.append(m(str.substring(i5, e5)));
                i5 = e5;
                i6 = i5;
            } else {
                i5++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, i6, str.length());
        return sb.toString();
    }

    private static String p(String str) {
        int u5;
        int i5;
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb = null;
        int i6 = 0;
        int i7 = 0;
        while (i6 < str.length()) {
            a s5 = s(str, i6);
            if (s5 != null && (u5 = u(str, s5.f1943a)) >= 0 && u5 < str.length()) {
                char charAt = str.charAt(u5);
                if (charAt == '\"' || charAt == '\'') {
                    i5 = u5 + 1;
                } else {
                    i5 = u5;
                    charAt = 0;
                }
                i6 = t(str, i5, charAt, s5.f1944b);
                if (i6 <= i5) {
                    i6 = Math.max(s5.f1943a, u5 + 1);
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(str.length());
                    }
                    sb.append((CharSequence) str, i7, i5);
                    sb.append(n(str.substring(i5, i6)));
                    i7 = i6;
                }
            } else {
                i6++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, i7, str.length());
        return sb.toString();
    }

    public static String q(String str) {
        return o(p(str));
    }

    private static String r(int i5) {
        char[] cArr = new char[i5];
        Arrays.fill(cArr, '*');
        return new String(cArr);
    }

    private static a s(String str, int i5) {
        if (i5 > 0 && j(str.charAt(i5 - 1))) {
            return null;
        }
        for (String str2 : f1942a) {
            if (str.regionMatches(i5, str2, 0, str2.length())) {
                return new a(i5 + str2.length(), "Authorization".equals(str2) || "authorization".equals(str2));
            }
        }
        return null;
    }

    private static int t(String str, int i5, char c5, boolean z5) {
        while (i5 < str.length()) {
            char charAt = str.charAt(i5);
            if (c5 != 0) {
                if (charAt == c5) {
                    break;
                }
                i5++;
            } else {
                if (charAt == '\r') {
                    break;
                }
                if (charAt == '\n') {
                    break;
                }
                if (charAt == ',') {
                    break;
                }
                if (charAt == ';') {
                    break;
                }
                if (charAt == '&') {
                    break;
                }
                if (charAt == '}') {
                    break;
                }
                if (charAt == ']') {
                    break;
                }
                if (!z5 && Character.isWhitespace(charAt)) {
                    break;
                }
                i5++;
            }
        }
        return i5;
    }

    private static int u(String str, int i5) {
        if (i5 < str.length() && (str.charAt(i5) == '\"' || str.charAt(i5) == '\'')) {
            i5++;
        }
        while (i5 < str.length() && Character.isWhitespace(str.charAt(i5))) {
            i5++;
        }
        if (i5 >= str.length()) {
            return -1;
        }
        char charAt = str.charAt(i5);
        if (charAt != ':' && charAt != '=') {
            return -1;
        }
        do {
            i5++;
            if (i5 >= str.length()) {
                break;
            }
        } while (Character.isWhitespace(str.charAt(i5)));
        return i5;
    }
}
