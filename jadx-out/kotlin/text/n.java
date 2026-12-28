package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class n extends kotlin.text.k {
    private static final kotlin.jvm.functions.Function1 d(final java.lang.String str) {
        return str.length() == 0 ? new kotlin.jvm.functions.Function1() { // from class: kotlin.text.l
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.String e9;
                e9 = kotlin.text.n.e((java.lang.String) obj);
                return e9;
            }
        } : new kotlin.jvm.functions.Function1() { // from class: kotlin.text.m
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.String f9;
                f9 = kotlin.text.n.f(str, (java.lang.String) obj);
                return f9;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String e(java.lang.String line) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
        return line;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String f(java.lang.String str, java.lang.String line) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
        return str + line;
    }

    private static final int g(java.lang.String str) {
        int length = str.length();
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                i9 = -1;
                break;
            }
            if (!kotlin.text.CharsKt__CharJVMKt.b(str.charAt(i9))) {
                break;
            }
            i9++;
        }
        return i9 == -1 ? str.length() : i9;
    }

    public static final java.lang.String h(java.lang.String str, java.lang.String newIndent) {
        java.lang.Appendable S8;
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        java.util.List i02 = kotlin.text.StringsKt__StringsKt.i0(str);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : i02) {
            if (!kotlin.text.StringsKt__StringsKt.b0((java.lang.String) obj)) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            java.lang.Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(java.lang.Integer.valueOf(g((java.lang.String) obj2)));
        }
        java.lang.Integer num = (java.lang.Integer) kotlin.collections.CollectionsKt.Y(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * i02.size());
        kotlin.jvm.functions.Function1 d9 = d(newIndent);
        int m9 = kotlin.collections.CollectionsKt.m(i02);
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj3 : i02) {
            int i11 = i9 + 1;
            if (i9 < 0) {
                kotlin.collections.CollectionsKt.u();
            }
            java.lang.String str3 = (java.lang.String) obj3;
            if ((i9 == 0 || i9 == m9) && kotlin.text.StringsKt__StringsKt.b0(str3)) {
                str3 = null;
            } else {
                java.lang.String P02 = kotlin.text.x.P0(str3, intValue);
                if (P02 != null && (str2 = (java.lang.String) d9.invoke(P02)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i9 = i11;
        }
        S8 = kotlin.collections.CollectionsKt___CollectionsKt.S(arrayList3, new java.lang.StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((java.lang.StringBuilder) S8).toString();
    }

    public static final java.lang.String i(java.lang.String str, java.lang.String newIndent, java.lang.String marginPrefix) {
        java.lang.Appendable S8;
        java.lang.String str2;
        java.lang.String str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        if (kotlin.text.StringsKt__StringsKt.b0(marginPrefix)) {
            throw new java.lang.IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        java.util.List i02 = kotlin.text.StringsKt__StringsKt.i0(str);
        int length = str.length() + (newIndent.length() * i02.size());
        kotlin.jvm.functions.Function1 d9 = d(newIndent);
        int m9 = kotlin.collections.CollectionsKt.m(i02);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i9 = 0;
        for (java.lang.Object obj : i02) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                kotlin.collections.CollectionsKt.u();
            }
            java.lang.String str4 = (java.lang.String) obj;
            java.lang.String str5 = null;
            if ((i9 == 0 || i9 == m9) && kotlin.text.StringsKt__StringsKt.b0(str4)) {
                str2 = marginPrefix;
                str4 = null;
            } else {
                int length2 = str4.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!kotlin.text.CharsKt__CharJVMKt.b(str4.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i12 = i11;
                    str2 = marginPrefix;
                    if (kotlin.text.t.I(str4, str2, i12, false, 4, null)) {
                        int length3 = str2.length() + i12;
                        kotlin.jvm.internal.Intrinsics.d(str4, "null cannot be cast to non-null type java.lang.String");
                        str5 = str4.substring(length3);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str5, "substring(...)");
                    }
                }
                if (str5 != null && (str3 = (java.lang.String) d9.invoke(str5)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i9 = i10;
            marginPrefix = str2;
        }
        S8 = kotlin.collections.CollectionsKt___CollectionsKt.S(arrayList, new java.lang.StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((java.lang.StringBuilder) S8).toString();
    }

    public static java.lang.String j(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        return h(str, "");
    }

    public static final java.lang.String k(java.lang.String str, java.lang.String marginPrefix) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        return i(str, "", marginPrefix);
    }

    public static /* synthetic */ java.lang.String l(java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }
}
