package T0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final T0.a f4272a = new T0.a();

    private a() {
    }

    public final java.util.List a(android.app.job.JobScheduler jobScheduler) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        java.util.List<android.app.job.JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allPendingJobs, "jobScheduler.allPendingJobs");
        return allPendingJobs;
    }
}
