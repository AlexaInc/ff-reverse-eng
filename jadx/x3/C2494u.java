package x3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import w3.C2438a;

/* renamed from: x3.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2494u {

    /* renamed from: a, reason: collision with root package name */
    private final Map f24001a = DesugarCollections.synchronizedMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final Map f24002b = DesugarCollections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z5, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f24001a) {
            hashMap = new HashMap(this.f24001a);
        }
        synchronized (this.f24002b) {
            hashMap2 = new HashMap(this.f24002b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z5 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).f(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z5 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).d(new C2438a(status));
            }
        }
    }

    final void c(BasePendingResult basePendingResult, boolean z5) {
        this.f24001a.put(basePendingResult, Boolean.valueOf(z5));
        basePendingResult.c(new C2492s(this, basePendingResult));
    }

    final void d(TaskCompletionSource taskCompletionSource, boolean z5) {
        this.f24002b.put(taskCompletionSource, Boolean.valueOf(z5));
        taskCompletionSource.a().addOnCompleteListener(new C2493t(this, taskCompletionSource));
    }

    final void e(int i5, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i5 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i5 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new Status(20, sb.toString()));
    }

    public final void f() {
        h(false, C2479f.f23954p);
    }

    final boolean g() {
        return (this.f24001a.isEmpty() && this.f24002b.isEmpty()) ? false : true;
    }
}
