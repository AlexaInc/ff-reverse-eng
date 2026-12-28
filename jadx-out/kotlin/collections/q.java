package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class q {
    public static java.util.List a(java.util.List builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        return ((t7.C3299b) builder).q();
    }

    public static final java.lang.Object[] b(java.lang.Object[] objArr, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (z9 && kotlin.jvm.internal.Intrinsics.a(objArr.getClass(), java.lang.Object[].class)) {
            return objArr;
        }
        java.lang.Object[] copyOf = java.util.Arrays.copyOf(objArr, objArr.length, java.lang.Object[].class);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static java.util.List c() {
        return new t7.C3299b(0, 1, null);
    }

    public static java.util.List d(int i9) {
        return new t7.C3299b(i9);
    }

    public static java.util.List e(java.lang.Object obj) {
        java.util.List singletonList = java.util.Collections.singletonList(obj);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static java.lang.Object[] f(int i9, java.lang.Object[] array) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        if (i9 < array.length) {
            array[i9] = null;
        }
        return array;
    }
}
