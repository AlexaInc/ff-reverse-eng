package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class t extends kotlin.text.StringsKt__StringNumberConversionsKt {
    public static final boolean A(java.lang.String str, int i9, java.lang.String other, int i10, int i11, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return !z9 ? str.regionMatches(i9, other, i10, i11) : str.regionMatches(z9, i9, other, i10, i11);
    }

    public static java.lang.String B(java.lang.CharSequence charSequence, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("Count 'n' must be non-negative, but was " + i9 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR).toString());
        }
        if (i9 == 0) {
            return "";
        }
        int i10 = 1;
        if (i9 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i9];
            for (int i11 = 0; i11 < i9; i11++) {
                cArr[i11] = charAt;
            }
            return new java.lang.String(cArr);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(charSequence.length() * i9);
        if (1 <= i9) {
            while (true) {
                sb.append(charSequence);
                if (i10 == i9) {
                    break;
                }
                i10++;
            }
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.c(sb2);
        return sb2;
    }

    public static final java.lang.String C(java.lang.String str, char c9, char c10, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z9) {
            java.lang.String replace = str.replace(c9, c10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(replace, "replace(...)");
            return replace;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        for (int i9 = 0; i9 < str.length(); i9++) {
            char charAt = str.charAt(i9);
            if (kotlin.text.a.d(charAt, c9, z9)) {
                charAt = c10;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final java.lang.String D(java.lang.String str, java.lang.String oldValue, java.lang.String newValue, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newValue, "newValue");
        int i9 = 0;
        int V8 = kotlin.text.StringsKt__StringsKt.V(str, oldValue, 0, z9);
        if (V8 < 0) {
            return str;
        }
        int length = oldValue.length();
        int b9 = kotlin.ranges.d.b(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new java.lang.OutOfMemoryError();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length2);
        do {
            sb.append((java.lang.CharSequence) str, i9, V8);
            sb.append(newValue);
            i9 = V8 + length;
            if (V8 >= str.length()) {
                break;
            }
            V8 = kotlin.text.StringsKt__StringsKt.V(str, oldValue, V8 + b9, z9);
        } while (V8 > 0);
        sb.append((java.lang.CharSequence) str, i9, str.length());
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ java.lang.String E(java.lang.String str, char c9, char c10, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return C(str, c9, c10, z9);
    }

    public static /* synthetic */ java.lang.String F(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return D(str, str2, str3, z9);
    }

    public static boolean G(java.lang.String str, java.lang.String prefix, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z9 ? str.startsWith(prefix, i9) : A(str, i9, prefix, 0, prefix.length(), z9);
    }

    public static boolean H(java.lang.String str, java.lang.String prefix, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z9 ? str.startsWith(prefix) : A(str, 0, prefix, 0, prefix.length(), z9);
    }

    public static /* synthetic */ boolean I(java.lang.String str, java.lang.String str2, int i9, boolean z9, int i10, java.lang.Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return G(str, str2, i9, z9);
    }

    public static /* synthetic */ boolean J(java.lang.String str, java.lang.String str2, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return H(str, str2, z9);
    }

    public static java.lang.String t(char[] cArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new java.lang.String(cArr);
    }

    public static java.lang.String u(char[] cArr, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cArr, "<this>");
        kotlin.collections.AbstractC2695d.f27342a.a(i9, i10, cArr.length);
        return new java.lang.String(cArr, i9, i10 - i9);
    }

    public static byte[] v(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static boolean w(java.lang.String str, java.lang.String suffix, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(suffix, "suffix");
        return !z9 ? str.endsWith(suffix) : A(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean x(java.lang.String str, java.lang.String str2, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return w(str, str2, z9);
    }

    public static boolean y(java.lang.String str, java.lang.String str2, boolean z9) {
        return str == null ? str2 == null : !z9 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static java.util.Comparator z(G7.G g9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(g9, "<this>");
        java.util.Comparator CASE_INSENSITIVE_ORDER = java.lang.String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }
}
