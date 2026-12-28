package Z0;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f3654a = {13, 15, 14};

    public static final int[] b(NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return w.f3650a.a(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < 30; i5++) {
            int i6 = iArr[i5];
            if (t.f3649a.c(networkRequest, i6)) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        return CollectionsKt.l0(arrayList);
    }

    public static final int[] c(NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return w.f3650a.b(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < 10; i5++) {
            int i6 = iArr[i5];
            if (t.f3649a.d(networkRequest, i6)) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        return CollectionsKt.l0(arrayList);
    }
}
