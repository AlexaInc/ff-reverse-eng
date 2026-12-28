package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public class StringsKt__StringsKt extends kotlin.text.t {

    public static final class a implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.CharSequence f27408a;

        public a(java.lang.CharSequence charSequence) {
            this.f27408a = charSequence;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            return new kotlin.text.c(this.f27408a);
        }
    }

    public static /* synthetic */ boolean A0(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return z0(charSequence, charSequence2, z9);
    }

    public static final java.lang.String B0(java.lang.CharSequence charSequence, kotlin.ranges.IntRange range) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(range, "range");
        return charSequence.subSequence(range.h().intValue(), range.g().intValue() + 1).toString();
    }

    public static final java.lang.String C0(java.lang.String str, char c9, java.lang.String missingDelimiterValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int Y8 = Y(str, c9, 0, false, 6, null);
        if (Y8 == -1) {
            return missingDelimiterValue;
        }
        java.lang.String substring = str.substring(Y8 + 1, str.length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final java.lang.String D0(java.lang.String str, java.lang.String delimiter, java.lang.String missingDelimiterValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int Z8 = Z(str, delimiter, 0, false, 6, null);
        if (Z8 == -1) {
            return missingDelimiterValue;
        }
        java.lang.String substring = str.substring(Z8 + delimiter.length(), str.length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ java.lang.String E0(java.lang.String str, char c9, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return C0(str, c9, str2);
    }

    public static /* synthetic */ java.lang.String F0(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return D0(str, str2, str3);
    }

    public static java.lang.String G0(java.lang.String str, char c9, java.lang.String missingDelimiterValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int e02 = e0(str, c9, 0, false, 6, null);
        if (e02 == -1) {
            return missingDelimiterValue;
        }
        java.lang.String substring = str.substring(e02 + 1, str.length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ java.lang.String H0(java.lang.String str, char c9, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return G0(str, c9, str2);
    }

    public static final java.lang.String I0(java.lang.String str, char c9, java.lang.String missingDelimiterValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int Y8 = Y(str, c9, 0, false, 6, null);
        if (Y8 == -1) {
            return missingDelimiterValue;
        }
        java.lang.String substring = str.substring(0, Y8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final java.lang.String J0(java.lang.String str, java.lang.String delimiter, java.lang.String missingDelimiterValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int Z8 = Z(str, delimiter, 0, false, 6, null);
        if (Z8 == -1) {
            return missingDelimiterValue;
        }
        java.lang.String substring = str.substring(0, Z8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ java.lang.String K0(java.lang.String str, char c9, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str2 = str;
        }
        return I0(str, c9, str2);
    }

    public static /* synthetic */ java.lang.String L0(java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str3 = str;
        }
        return J0(str, str2, str3);
    }

    public static final boolean M(java.lang.CharSequence charSequence, char c9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return Y(charSequence, c9, 0, z9, 2, null) >= 0;
    }

    public static java.lang.CharSequence M0(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            boolean b9 = kotlin.text.CharsKt__CharJVMKt.b(charSequence.charAt(!z9 ? i9 : length));
            if (z9) {
                if (!b9) {
                    break;
                }
                length--;
            } else if (b9) {
                i9++;
            } else {
                z9 = true;
            }
        }
        return charSequence.subSequence(i9, length + 1);
    }

    public static boolean N(java.lang.CharSequence charSequence, java.lang.CharSequence other, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof java.lang.String ? Z(charSequence, (java.lang.String) other, 0, z9, 2, null) >= 0 : X(charSequence, other, 0, charSequence.length(), z9, false, 16, null) >= 0;
    }

    public static java.lang.String N0(java.lang.String str, char... chars) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        int i9 = 0;
        boolean z9 = false;
        while (i9 <= length) {
            boolean u9 = kotlin.collections.AbstractC2701j.u(chars, str.charAt(!z9 ? i9 : length));
            if (z9) {
                if (!u9) {
                    break;
                }
                length--;
            } else if (u9) {
                i9++;
            } else {
                z9 = true;
            }
        }
        return str.subSequence(i9, length + 1).toString();
    }

    public static /* synthetic */ boolean O(java.lang.CharSequence charSequence, char c9, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return M(charSequence, c9, z9);
    }

    public static java.lang.String O0(java.lang.String str, char... chars) {
        java.lang.CharSequence charSequence;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i9 = length - 1;
                if (!kotlin.collections.AbstractC2701j.u(chars, str.charAt(length))) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i9 < 0) {
                    break;
                }
                length = i9;
            }
            return charSequence.toString();
        }
        charSequence = "";
        return charSequence.toString();
    }

    public static /* synthetic */ boolean P(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return N(charSequence, charSequence2, z9);
    }

    public static final boolean Q(java.lang.CharSequence charSequence, java.lang.CharSequence suffix, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(suffix, "suffix");
        return (!z9 && (charSequence instanceof java.lang.String) && (suffix instanceof java.lang.String)) ? kotlin.text.t.x((java.lang.String) charSequence, (java.lang.String) suffix, false, 2, null) : r0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z9);
    }

    public static /* synthetic */ boolean R(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return Q(charSequence, charSequence2, z9);
    }

    private static final kotlin.Pair S(java.lang.CharSequence charSequence, java.util.Collection collection, int i9, boolean z9, boolean z10) {
        java.lang.CharSequence charSequence2;
        java.lang.Object obj;
        boolean z11;
        java.lang.Object obj2;
        if (!z9 && collection.size() == 1) {
            java.lang.String str = (java.lang.String) kotlin.collections.CollectionsKt.d0(collection);
            int Z8 = !z10 ? Z(charSequence, str, i9, false, 4, null) : f0(charSequence, str, i9, false, 4, null);
            if (Z8 < 0) {
                return null;
            }
            return s7.AbstractC3248u.a(java.lang.Integer.valueOf(Z8), str);
        }
        java.lang.CharSequence charSequence3 = charSequence;
        kotlin.ranges.c intRange = !z10 ? new kotlin.ranges.IntRange(kotlin.ranges.d.b(i9, 0), charSequence3.length()) : kotlin.ranges.d.h(kotlin.ranges.d.d(i9, T(charSequence3)), 0);
        if (charSequence3 instanceof java.lang.String) {
            int b9 = intRange.b();
            int c9 = intRange.c();
            int d9 = intRange.d();
            if ((d9 > 0 && b9 <= c9) || (d9 < 0 && c9 <= b9)) {
                int i10 = b9;
                while (true) {
                    java.util.Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = z9;
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        java.lang.String str2 = (java.lang.String) obj2;
                        z11 = z9;
                        if (kotlin.text.t.A(str2, 0, (java.lang.String) charSequence3, i10, str2.length(), z11)) {
                            break;
                        }
                        z9 = z11;
                    }
                    java.lang.String str3 = (java.lang.String) obj2;
                    if (str3 == null) {
                        if (i10 == c9) {
                            break;
                        }
                        i10 += d9;
                        z9 = z11;
                    } else {
                        return s7.AbstractC3248u.a(java.lang.Integer.valueOf(i10), str3);
                    }
                }
            }
        } else {
            boolean z12 = z9;
            int b10 = intRange.b();
            int c10 = intRange.c();
            int d10 = intRange.d();
            if ((d10 > 0 && b10 <= c10) || (d10 < 0 && c10 <= b10)) {
                int i11 = b10;
                while (true) {
                    java.util.Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        java.lang.String str4 = (java.lang.String) obj;
                        boolean z13 = z12;
                        charSequence2 = charSequence3;
                        z12 = z13;
                        if (r0(str4, 0, charSequence2, i11, str4.length(), z13)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    java.lang.String str5 = (java.lang.String) obj;
                    if (str5 == null) {
                        if (i11 == c10) {
                            break;
                        }
                        i11 += d10;
                        charSequence3 = charSequence2;
                    } else {
                        return s7.AbstractC3248u.a(java.lang.Integer.valueOf(i11), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final int T(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int U(java.lang.CharSequence charSequence, char c9, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z9 || !(charSequence instanceof java.lang.String)) ? a0(charSequence, new char[]{c9}, i9, z9) : ((java.lang.String) charSequence).indexOf(c9, i9);
    }

    public static final int V(java.lang.CharSequence charSequence, java.lang.String string, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        return (z9 || !(charSequence instanceof java.lang.String)) ? X(charSequence, string, i9, charSequence.length(), z9, false, 16, null) : ((java.lang.String) charSequence).indexOf(string, i9);
    }

    private static final int W(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, int i9, int i10, boolean z9, boolean z10) {
        kotlin.ranges.c intRange = !z10 ? new kotlin.ranges.IntRange(kotlin.ranges.d.b(i9, 0), kotlin.ranges.d.d(i10, charSequence.length())) : kotlin.ranges.d.h(kotlin.ranges.d.d(i9, T(charSequence)), kotlin.ranges.d.b(i10, 0));
        if ((charSequence instanceof java.lang.String) && (charSequence2 instanceof java.lang.String)) {
            int b9 = intRange.b();
            int c9 = intRange.c();
            int d9 = intRange.d();
            if ((d9 <= 0 || b9 > c9) && (d9 >= 0 || c9 > b9)) {
                return -1;
            }
            int i11 = b9;
            while (true) {
                java.lang.String str = (java.lang.String) charSequence2;
                boolean z11 = z9;
                if (kotlin.text.t.A(str, 0, (java.lang.String) charSequence, i11, str.length(), z11)) {
                    return i11;
                }
                if (i11 == c9) {
                    return -1;
                }
                i11 += d9;
                z9 = z11;
            }
        } else {
            boolean z12 = z9;
            int b10 = intRange.b();
            int c10 = intRange.c();
            int d10 = intRange.d();
            if ((d10 <= 0 || b10 > c10) && (d10 >= 0 || c10 > b10)) {
                return -1;
            }
            int i12 = b10;
            while (true) {
                boolean z13 = z12;
                java.lang.CharSequence charSequence3 = charSequence;
                java.lang.CharSequence charSequence4 = charSequence2;
                z12 = z13;
                if (r0(charSequence4, 0, charSequence3, i12, charSequence2.length(), z13)) {
                    return i12;
                }
                if (i12 == c10) {
                    return -1;
                }
                i12 += d10;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int X(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, int i9, int i10, boolean z9, boolean z10, int i11, java.lang.Object obj) {
        return W(charSequence, charSequence2, i9, i10, z9, (i11 & 16) != 0 ? false : z10);
    }

    public static /* synthetic */ int Y(java.lang.CharSequence charSequence, char c9, int i9, boolean z9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return U(charSequence, c9, i9, z9);
    }

    public static /* synthetic */ int Z(java.lang.CharSequence charSequence, java.lang.String str, int i9, boolean z9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return V(charSequence, str, i9, z9);
    }

    public static final int a0(java.lang.CharSequence charSequence, char[] chars, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof java.lang.String)) {
            return ((java.lang.String) charSequence).indexOf(kotlin.collections.AbstractC2701j.M(chars), i9);
        }
        int b9 = kotlin.ranges.d.b(i9, 0);
        int T8 = T(charSequence);
        if (b9 > T8) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(b9);
            for (char c9 : chars) {
                if (kotlin.text.a.d(c9, charAt, z9)) {
                    return b9;
                }
            }
            if (b9 == T8) {
                return -1;
            }
            b9++;
        }
    }

    public static boolean b0(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i9 = 0; i9 < charSequence.length(); i9++) {
            if (!kotlin.text.CharsKt__CharJVMKt.b(charSequence.charAt(i9))) {
                return false;
            }
        }
        return true;
    }

    public static final int c0(java.lang.CharSequence charSequence, char c9, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z9 || !(charSequence instanceof java.lang.String)) ? g0(charSequence, new char[]{c9}, i9, z9) : ((java.lang.String) charSequence).lastIndexOf(c9, i9);
    }

    public static final int d0(java.lang.CharSequence charSequence, java.lang.String string, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        return (z9 || !(charSequence instanceof java.lang.String)) ? W(charSequence, string, i9, 0, z9, true) : ((java.lang.String) charSequence).lastIndexOf(string, i9);
    }

    public static /* synthetic */ int e0(java.lang.CharSequence charSequence, char c9, int i9, boolean z9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = T(charSequence);
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return c0(charSequence, c9, i9, z9);
    }

    public static /* synthetic */ int f0(java.lang.CharSequence charSequence, java.lang.String str, int i9, boolean z9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = T(charSequence);
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return d0(charSequence, str, i9, z9);
    }

    public static final int g0(java.lang.CharSequence charSequence, char[] chars, int i9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z9 && chars.length == 1 && (charSequence instanceof java.lang.String)) {
            return ((java.lang.String) charSequence).lastIndexOf(kotlin.collections.AbstractC2701j.M(chars), i9);
        }
        for (int d9 = kotlin.ranges.d.d(i9, T(charSequence)); -1 < d9; d9--) {
            char charAt = charSequence.charAt(d9);
            for (char c9 : chars) {
                if (kotlin.text.a.d(c9, charAt, z9)) {
                    return d9;
                }
            }
        }
        return -1;
    }

    public static final kotlin.sequences.Sequence h0(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new kotlin.text.StringsKt__StringsKt.a(charSequence);
    }

    public static final java.util.List i0(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return M7.i.x(h0(charSequence));
    }

    public static final java.lang.CharSequence j0(java.lang.CharSequence charSequence, int i9, char c9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("Desired length " + i9 + " is less than zero.");
        }
        if (i9 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i9);
        int length = i9 - charSequence.length();
        int i10 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c9);
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static java.lang.String k0(java.lang.String str, int i9, char c9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        return j0(str, i9, c9).toString();
    }

    private static final kotlin.sequences.Sequence l0(java.lang.CharSequence charSequence, final char[] cArr, int i9, final boolean z9, int i10) {
        u0(i10);
        return new kotlin.text.b(charSequence, i9, i10, new kotlin.jvm.functions.Function2() { // from class: kotlin.text.u
            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                kotlin.Pair p02;
                p02 = kotlin.text.StringsKt__StringsKt.p0(cArr, z9, (java.lang.CharSequence) obj, ((java.lang.Integer) obj2).intValue());
                return p02;
            }
        });
    }

    private static final kotlin.sequences.Sequence m0(java.lang.CharSequence charSequence, java.lang.String[] strArr, int i9, final boolean z9, int i10) {
        u0(i10);
        final java.util.List e9 = kotlin.collections.AbstractC2701j.e(strArr);
        return new kotlin.text.b(charSequence, i9, i10, new kotlin.jvm.functions.Function2() { // from class: kotlin.text.v
            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                kotlin.Pair q02;
                q02 = kotlin.text.StringsKt__StringsKt.q0(e9, z9, (java.lang.CharSequence) obj, ((java.lang.Integer) obj2).intValue());
                return q02;
            }
        });
    }

    static /* synthetic */ kotlin.sequences.Sequence n0(java.lang.CharSequence charSequence, char[] cArr, int i9, boolean z9, int i10, int i11, java.lang.Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return l0(charSequence, cArr, i9, z9, i10);
    }

    static /* synthetic */ kotlin.sequences.Sequence o0(java.lang.CharSequence charSequence, java.lang.String[] strArr, int i9, boolean z9, int i10, int i11, java.lang.Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return m0(charSequence, strArr, i9, z9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Pair p0(char[] cArr, boolean z9, java.lang.CharSequence DelimitedRangesSequence, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int a02 = a0(DelimitedRangesSequence, cArr, i9, z9);
        if (a02 < 0) {
            return null;
        }
        return s7.AbstractC3248u.a(java.lang.Integer.valueOf(a02), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Pair q0(java.util.List list, boolean z9, java.lang.CharSequence DelimitedRangesSequence, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        kotlin.Pair S8 = S(DelimitedRangesSequence, list, i9, z9, false);
        if (S8 != null) {
            return s7.AbstractC3248u.a(S8.c(), java.lang.Integer.valueOf(((java.lang.String) S8.d()).length()));
        }
        return null;
    }

    public static final boolean r0(java.lang.CharSequence charSequence, int i9, java.lang.CharSequence other, int i10, int i11, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i9 < 0 || i9 > charSequence.length() - i11 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!kotlin.text.a.d(charSequence.charAt(i9 + i12), other.charAt(i10 + i12), z9)) {
                return false;
            }
        }
        return true;
    }

    public static java.lang.String s0(java.lang.String str, java.lang.CharSequence prefix) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!A0(str, prefix, false, 2, null)) {
            return str;
        }
        java.lang.String substring = str.substring(prefix.length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ java.util.List split$default(java.lang.CharSequence charSequence, java.lang.String[] strArr, boolean z9, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return w0(charSequence, strArr, z9, i9);
    }

    public static java.lang.String t0(java.lang.String str, java.lang.CharSequence suffix) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!R(str, suffix, false, 2, null)) {
            return str;
        }
        java.lang.String substring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final void u0(int i9) {
        if (i9 >= 0) {
            return;
        }
        throw new java.lang.IllegalArgumentException(("Limit must be non-negative, but was " + i9).toString());
    }

    public static final java.util.List v0(java.lang.CharSequence charSequence, char[] delimiters, boolean z9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return x0(charSequence, java.lang.String.valueOf(delimiters[0]), z9, i9);
        }
        java.lang.Iterable k9 = M7.i.k(n0(charSequence, delimiters, 0, z9, i9, 2, null));
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(k9, 10));
        java.util.Iterator it = k9.iterator();
        while (it.hasNext()) {
            arrayList.add(B0(charSequence, (kotlin.ranges.IntRange) it.next()));
        }
        return arrayList;
    }

    public static final java.util.List w0(java.lang.CharSequence charSequence, java.lang.String[] delimiters, boolean z9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            java.lang.String str = delimiters[0];
            if (str.length() != 0) {
                return x0(charSequence, str, z9, i9);
            }
        }
        java.lang.Iterable k9 = M7.i.k(o0(charSequence, delimiters, 0, z9, i9, 2, null));
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(k9, 10));
        java.util.Iterator it = k9.iterator();
        while (it.hasNext()) {
            arrayList.add(B0(charSequence, (kotlin.ranges.IntRange) it.next()));
        }
        return arrayList;
    }

    private static final java.util.List x0(java.lang.CharSequence charSequence, java.lang.String str, boolean z9, int i9) {
        u0(i9);
        int i10 = 0;
        int V8 = V(charSequence, str, 0, z9);
        if (V8 == -1 || i9 == 1) {
            return kotlin.collections.CollectionsKt.e(charSequence.toString());
        }
        boolean z10 = i9 > 0;
        java.util.ArrayList arrayList = new java.util.ArrayList(z10 ? kotlin.ranges.d.d(i9, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(i10, V8).toString());
            i10 = str.length() + V8;
            if (z10 && arrayList.size() == i9 - 1) {
                break;
            }
            V8 = V(charSequence, str, i10, z9);
        } while (V8 != -1);
        arrayList.add(charSequence.subSequence(i10, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ java.util.List y0(java.lang.CharSequence charSequence, char[] cArr, boolean z9, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return v0(charSequence, cArr, z9, i9);
    }

    public static final boolean z0(java.lang.CharSequence charSequence, java.lang.CharSequence prefix, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        return (!z9 && (charSequence instanceof java.lang.String) && (prefix instanceof java.lang.String)) ? kotlin.text.t.J((java.lang.String) charSequence, (java.lang.String) prefix, false, 2, null) : r0(charSequence, 0, prefix, 0, prefix.length(), z9);
    }
}
