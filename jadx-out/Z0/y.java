package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f5938a = {13, 15, 14};

    public static final int[] b(android.net.NetworkRequest networkRequest) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            return Z0.w.f5934a.a(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < 30; i9++) {
            int i10 = iArr[i9];
            if (Z0.t.f5933a.c(networkRequest, i10)) {
                arrayList.add(java.lang.Integer.valueOf(i10));
            }
        }
        return kotlin.collections.CollectionsKt.l0(arrayList);
    }

    public static final int[] c(android.net.NetworkRequest networkRequest) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (android.os.Build.VERSION.SDK_INT >= 31) {
            return Z0.w.f5934a.b(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < 10; i9++) {
            int i10 = iArr[i9];
            if (Z0.t.f5933a.d(networkRequest, i10)) {
                arrayList.add(java.lang.Integer.valueOf(i10));
            }
        }
        return kotlin.collections.CollectionsKt.l0(arrayList);
    }
}
