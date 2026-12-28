package T0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final T0.c f4273a = new T0.c();

    private c() {
    }

    public final android.app.job.JobScheduler a(android.app.job.JobScheduler jobScheduler) {
        android.app.job.JobScheduler forNamespace;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forNamespace, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return forNamespace;
    }
}
