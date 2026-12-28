package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String[] f3330a = {"appSecret", "app_secret", "token", "Authorization", "authorization"};

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f3331a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f3332b;

        private a(int i9, boolean z9) {
            this.f3331a = i9;
            this.f3332b = z9;
        }
    }

    private static boolean a(java.lang.String str, int i9, int i10) {
        while (i9 < i10) {
            if (str.charAt(i9) == ':') {
                return true;
            }
            i9++;
        }
        return false;
    }

    private static int b(java.lang.String str, char c9, int i9, int i10) {
        while (i9 < i10) {
            if (str.charAt(i9) == c9) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    private static int c(java.lang.String str, java.lang.String str2, int i9, int i10) {
        while (i9 <= i10 - str2.length()) {
            if (str.startsWith(str2, i9)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    private static int d(java.lang.String str, int i9) {
        if (!g(str.charAt(i9))) {
            return -1;
        }
        while (i9 < str.length() && g(str.charAt(i9))) {
            i9++;
        }
        return i9;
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

    private static boolean f(char c9) {
        if (java.lang.Character.isDigit(c9)) {
            return true;
        }
        if (c9 < 'a' || c9 > 'f') {
            return c9 >= 'A' && c9 <= 'F';
        }
        return true;
    }

    private static boolean g(char c9) {
        return c9 == ':' || c9 == '.' || java.lang.Character.isDigit(c9) || f(c9);
    }

    private static boolean h(java.lang.String str, int i9, int i10) {
        return e(str, i9) == i10;
    }

    private static boolean i(java.lang.String str, int i9, int i10) {
        if (i9 > 0) {
            char charAt = str.charAt(i9 - 1);
            if (java.lang.Character.isLetterOrDigit(charAt) || charAt == ':' || charAt == '.') {
                return false;
            }
        }
        if (!k(str, i9, i10)) {
            return false;
        }
        if (i10 >= str.length()) {
            return true;
        }
        char charAt2 = str.charAt(i10);
        return (java.lang.Character.isLetterOrDigit(charAt2) || charAt2 == ':' || charAt2 == '.') ? false : true;
    }

    private static boolean j(char c9) {
        return java.lang.Character.isLetterOrDigit(c9) || c9 == '_';
    }

    private static boolean k(java.lang.String str, int i9, int i10) {
        int i11;
        if (c(str, ":::", i9, i10) >= 0) {
            return false;
        }
        int c9 = c(str, "::", i9, i10);
        if (c9 >= 0 && c(str, "::", c9 + 2, i10) >= 0) {
            return false;
        }
        if (b(str, io.jsonwebtoken.JwtParser.SEPARATOR_CHAR, i9, i10) >= 0) {
            int l9 = l(str, ':', i9, i10);
            if (l9 < i9 || !h(str, l9 + 1, i10)) {
                return false;
            }
            i10 = l9;
            i11 = 2;
        } else {
            i11 = 0;
        }
        int i12 = 0;
        while (i9 < i10) {
            if (str.charAt(i9) == ':') {
                i9++;
            } else {
                int i13 = i9;
                while (i13 < i10 && str.charAt(i13) != ':') {
                    if (!f(str.charAt(i13))) {
                        return false;
                    }
                    i13++;
                }
                int i14 = i13 - i9;
                if (i14 == 0 || i14 > 4) {
                    return false;
                }
                i12++;
                i9 = i13;
            }
        }
        int i15 = i12 + i11;
        return c9 >= 0 ? i15 < 8 : i15 == 8;
    }

    private static int l(java.lang.String str, char c9, int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            if (str.charAt(i11) == c9) {
                return i11;
            }
        }
        return -1;
    }

    static java.lang.String m(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        java.lang.String[] split = str.split("\\.", -1);
        if (split.length == 4) {
            return split[2] + "." + split[3];
        }
        java.lang.String[] split2 = str.split(":", -1);
        if (split2.length >= 3) {
            java.lang.String str2 = split2[split2.length - 2] + ":" + split2[split2.length - 1];
            if (!str2.equals(":")) {
                return str2;
            }
        }
        return r(str.length());
    }

    public static java.lang.String n(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int length = str.length();
        if (length <= 4) {
            return "***";
        }
        int i9 = length >= 10 ? 3 : 1;
        return str.substring(0, i9) + "***" + str.substring(length - i9);
    }

    public static java.lang.String o(java.lang.String str) {
        int d9;
        if (str == null || str.isEmpty()) {
            return str;
        }
        int i9 = 0;
        java.lang.StringBuilder sb = null;
        int i10 = 0;
        while (i9 < str.length()) {
            int e9 = e(str, i9);
            if (e9 <= i9 && (d9 = d(str, i9)) > i9) {
                if (a(str, i9, d9) && i(str, i9, d9)) {
                    e9 = d9;
                } else {
                    i9 = d9;
                }
            }
            if (e9 > i9) {
                if (sb == null) {
                    sb = new java.lang.StringBuilder(str.length());
                }
                sb.append((java.lang.CharSequence) str, i10, i9);
                sb.append(m(str.substring(i9, e9)));
                i9 = e9;
                i10 = i9;
            } else {
                i9++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((java.lang.CharSequence) str, i10, str.length());
        return sb.toString();
    }

    private static java.lang.String p(java.lang.String str) {
        int u9;
        int i9;
        if (str == null || str.isEmpty()) {
            return str;
        }
        java.lang.StringBuilder sb = null;
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            P2.f.a s9 = s(str, i10);
            if (s9 != null && (u9 = u(str, s9.f3331a)) >= 0 && u9 < str.length()) {
                char charAt = str.charAt(u9);
                if (charAt == '\"' || charAt == '\'') {
                    i9 = u9 + 1;
                } else {
                    i9 = u9;
                    charAt = 0;
                }
                i10 = t(str, i9, charAt, s9.f3332b);
                if (i10 <= i9) {
                    i10 = java.lang.Math.max(s9.f3331a, u9 + 1);
                } else {
                    if (sb == null) {
                        sb = new java.lang.StringBuilder(str.length());
                    }
                    sb.append((java.lang.CharSequence) str, i11, i9);
                    sb.append(n(str.substring(i9, i10)));
                    i11 = i10;
                }
            } else {
                i10++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((java.lang.CharSequence) str, i11, str.length());
        return sb.toString();
    }

    public static java.lang.String q(java.lang.String str) {
        return o(p(str));
    }

    private static java.lang.String r(int i9) {
        char[] cArr = new char[i9];
        java.util.Arrays.fill(cArr, '*');
        return new java.lang.String(cArr);
    }

    private static P2.f.a s(java.lang.String str, int i9) {
        if (i9 > 0 && j(str.charAt(i9 - 1))) {
            return null;
        }
        for (java.lang.String str2 : f3330a) {
            if (str.regionMatches(i9, str2, 0, str2.length())) {
                return new P2.f.a(i9 + str2.length(), "Authorization".equals(str2) || "authorization".equals(str2));
            }
        }
        return null;
    }

    private static int t(java.lang.String str, int i9, char c9, boolean z9) {
        while (i9 < str.length()) {
            char charAt = str.charAt(i9);
            if (c9 != 0) {
                if (charAt == c9) {
                    break;
                }
                i9++;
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
                if (!z9 && java.lang.Character.isWhitespace(charAt)) {
                    break;
                }
                i9++;
            }
        }
        return i9;
    }

    private static int u(java.lang.String str, int i9) {
        if (i9 < str.length() && (str.charAt(i9) == '\"' || str.charAt(i9) == '\'')) {
            i9++;
        }
        while (i9 < str.length() && java.lang.Character.isWhitespace(str.charAt(i9))) {
            i9++;
        }
        if (i9 >= str.length()) {
            return -1;
        }
        char charAt = str.charAt(i9);
        if (charAt != ':' && charAt != '=') {
            return -1;
        }
        do {
            i9++;
            if (i9 >= str.length()) {
                break;
            }
        } while (java.lang.Character.isWhitespace(str.charAt(i9)));
        return i9;
    }
}
