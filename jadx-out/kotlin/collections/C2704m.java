package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.collections.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2704m extends kotlin.collections.C2703l {
    public static java.util.List e(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        java.util.List a9 = kotlin.collections.AbstractC2706o.a(objArr);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "asList(...)");
        return a9;
    }

    public static byte[] f(byte[] bArr, byte[] destination, int i9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.lang.System.arraycopy(bArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    public static int[] g(int[] iArr, int[] destination, int i9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.lang.System.arraycopy(iArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    public static long[] h(long[] jArr, long[] destination, int i9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.lang.System.arraycopy(jArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    public static java.lang.Object[] i(java.lang.Object[] objArr, java.lang.Object[] destination, int i9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.lang.System.arraycopy(objArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    public static /* synthetic */ byte[] j(byte[] bArr, byte[] bArr2, int i9, int i10, int i11, int i12, java.lang.Object obj) {
        if ((i12 & 2) != 0) {
            i9 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = bArr.length;
        }
        return f(bArr, bArr2, i9, i10, i11);
    }

    public static /* synthetic */ int[] k(int[] iArr, int[] iArr2, int i9, int i10, int i11, int i12, java.lang.Object obj) {
        if ((i12 & 2) != 0) {
            i9 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        return g(iArr, iArr2, i9, i10, i11);
    }

    public static /* synthetic */ java.lang.Object[] l(java.lang.Object[] objArr, java.lang.Object[] objArr2, int i9, int i10, int i11, int i12, java.lang.Object obj) {
        if ((i12 & 2) != 0) {
            i9 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = objArr.length;
        }
        return i(objArr, objArr2, i9, i10, i11);
    }

    public static byte[] m(byte[] bArr, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        kotlin.collections.C2702k.c(i10, bArr.length);
        byte[] copyOfRange = java.util.Arrays.copyOfRange(bArr, i9, i10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static java.lang.Object[] n(java.lang.Object[] objArr, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.collections.C2702k.c(i10, objArr.length);
        java.lang.Object[] copyOfRange = java.util.Arrays.copyOfRange(objArr, i9, i10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static void o(java.lang.Object[] objArr, java.lang.Object obj, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        java.util.Arrays.fill(objArr, i9, i10, obj);
    }

    public static /* synthetic */ void p(java.lang.Object[] objArr, java.lang.Object obj, int i9, int i10, int i11, java.lang.Object obj2) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = objArr.length;
        }
        o(objArr, obj, i9, i10);
    }

    public static byte[] q(byte[] bArr, byte[] elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] copyOf = java.util.Arrays.copyOf(bArr, length + length2);
        java.lang.System.arraycopy(elements, 0, copyOf, length, length2);
        kotlin.jvm.internal.Intrinsics.c(copyOf);
        return copyOf;
    }

    public static void r(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (objArr.length > 1) {
            java.util.Arrays.sort(objArr);
        }
    }

    public static final void s(java.lang.Object[] objArr, java.util.Comparator comparator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (objArr.length > 1) {
            java.util.Arrays.sort(objArr, comparator);
        }
    }
}
