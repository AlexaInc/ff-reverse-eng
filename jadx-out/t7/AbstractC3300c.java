package t7;

/* renamed from: t7.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3300c {
    public static final java.lang.Object[] d(int i9) {
        if (i9 >= 0) {
            return new java.lang.Object[i9];
        }
        throw new java.lang.IllegalArgumentException("capacity must be non-negative.");
    }

    public static final java.lang.Object[] e(java.lang.Object[] objArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        java.lang.Object[] copyOf = java.util.Arrays.copyOf(objArr, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static final void f(java.lang.Object[] objArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        objArr[i9] = null;
    }

    public static final void g(java.lang.Object[] objArr, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        while (i9 < i10) {
            f(objArr, i9);
            i9++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(java.lang.Object[] objArr, int i9, int i10, java.util.List list) {
        if (i10 != list.size()) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!kotlin.jvm.internal.Intrinsics.a(objArr[i9 + i11], list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(java.lang.Object[] objArr, int i9, int i10) {
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            java.lang.Object obj = objArr[i9 + i12];
            i11 = (i11 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String j(java.lang.Object[] objArr, int i9, int i10, java.util.Collection collection) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder((i10 * 3) + 2);
        sb.append("[");
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            java.lang.Object obj = objArr[i9 + i11];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
