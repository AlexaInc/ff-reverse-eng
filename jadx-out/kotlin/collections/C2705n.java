package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2705n extends kotlin.collections.C2704m {

    /* renamed from: kotlin.collections.n$a */
    public static final class a implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Object[] f27356a;

        public a(java.lang.Object[] objArr) {
            this.f27356a = objArr;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            return G7.AbstractC0492c.a(this.f27356a);
        }
    }

    public static int A(int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length - 1;
    }

    public static int B(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return objArr.length - 1;
    }

    public static java.lang.Object C(java.lang.Object[] objArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (i9 < 0 || i9 >= objArr.length) {
            return null;
        }
        return objArr[i9];
    }

    public static final int D(char[] cArr, char c9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (c9 == cArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    public static final int E(int[] iArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i9 == iArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int F(java.lang.Object[] objArr, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        int i9 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i9 < length) {
                if (objArr[i9] == null) {
                    return i9;
                }
                i9++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i9 < length2) {
            if (kotlin.jvm.internal.Intrinsics.a(obj, objArr[i9])) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public static final java.lang.Appendable G(byte[] bArr, java.lang.Appendable buffer, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (byte b9 : bArr) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            if (function1 != null) {
                buffer.append((java.lang.CharSequence) function1.invoke(java.lang.Byte.valueOf(b9)));
            } else {
                buffer.append(java.lang.String.valueOf((int) b9));
            }
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final java.lang.Appendable H(java.lang.Object[] objArr, java.lang.Appendable buffer, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (java.lang.Object obj : objArr) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            kotlin.text.StringsKt.a(buffer, obj, function1);
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final java.lang.String I(byte[] bArr, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((java.lang.StringBuilder) G(bArr, new java.lang.StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
    }

    public static final java.lang.String J(java.lang.Object[] objArr, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((java.lang.StringBuilder) H(objArr, new java.lang.StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
    }

    public static /* synthetic */ java.lang.String K(byte[] bArr, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i10 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i10 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        java.lang.CharSequence charSequence5 = charSequence4;
        kotlin.jvm.functions.Function1 function12 = function1;
        return I(bArr, charSequence, charSequence2, charSequence3, i9, charSequence5, function12);
    }

    public static /* synthetic */ java.lang.String L(java.lang.Object[] objArr, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i10 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i10 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        java.lang.CharSequence charSequence5 = charSequence4;
        kotlin.jvm.functions.Function1 function12 = function1;
        return J(objArr, charSequence, charSequence2, charSequence3, i9, charSequence5, function12);
    }

    public static char M(char[] cArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new java.util.NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new java.lang.IllegalArgumentException("Array has more than one element.");
    }

    public static java.lang.Object N(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final java.lang.Object[] O(java.lang.Object[] objArr, java.util.Comparator comparator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        java.lang.Object[] copyOf = java.util.Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        kotlin.collections.C2704m.s(copyOf, comparator);
        return copyOf;
    }

    public static java.util.List P(java.lang.Object[] objArr, java.util.Comparator comparator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comparator, "comparator");
        return kotlin.collections.C2704m.e(O(objArr, comparator));
    }

    public static final java.util.Collection Q(java.lang.Object[] objArr, java.util.Collection destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        for (java.lang.Object obj : objArr) {
            destination.add(obj);
        }
        return destination;
    }

    public static java.util.HashSet R(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return (java.util.HashSet) Q(objArr, new java.util.HashSet(kotlin.collections.H.e(objArr.length)));
    }

    public static java.util.List S(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? T(objArr) : kotlin.collections.q.e(objArr[0]) : kotlin.collections.r.k();
    }

    public static java.util.List T(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return new java.util.ArrayList(kotlin.collections.r.h(objArr));
    }

    public static java.util.Set U(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? (java.util.Set) Q(objArr, new java.util.LinkedHashSet(kotlin.collections.H.e(objArr.length))) : kotlin.collections.M.d(objArr[0]) : kotlin.collections.N.e();
    }

    public static kotlin.sequences.Sequence t(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return objArr.length == 0 ? M7.i.f() : new kotlin.collections.C2705n.a(objArr);
    }

    public static boolean u(char[] cArr, char c9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cArr, "<this>");
        return D(cArr, c9) >= 0;
    }

    public static boolean v(int[] iArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<this>");
        return E(iArr, i9) >= 0;
    }

    public static boolean w(java.lang.Object[] objArr, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return F(objArr, obj) >= 0;
    }

    public static java.util.List x(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return (java.util.List) y(objArr, new java.util.ArrayList());
    }

    public static final java.util.Collection y(java.lang.Object[] objArr, java.util.Collection destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        for (java.lang.Object obj : objArr) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static java.lang.Object z(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }
}
