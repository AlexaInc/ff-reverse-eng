package x3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import z3.AbstractC2536a;

/* renamed from: x3.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2490q {
    public static boolean a(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        return status.N2() ? taskCompletionSource.e(obj) : taskCompletionSource.d(AbstractC2536a.a(status));
    }
}
