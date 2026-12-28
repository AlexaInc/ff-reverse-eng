package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f3220a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.work.WorkerParameters f3221b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Throwable f3222c;

    public O(java.lang.String workerClassName, androidx.work.WorkerParameters workerParameters, java.lang.Throwable throwable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.f3220a = workerClassName;
        this.f3221b = workerParameters;
        this.f3222c = throwable;
    }
}
