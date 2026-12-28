package P0;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    private final String f1832a;

    /* renamed from: b, reason: collision with root package name */
    private final WorkerParameters f1833b;

    /* renamed from: c, reason: collision with root package name */
    private final Throwable f1834c;

    public O(String str, WorkerParameters workerParameters, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Intrinsics.checkNotNullParameter(th, "throwable");
        this.f1832a = str;
        this.f1833b = workerParameters;
        this.f1834c = th;
    }
}
