package T0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {
    public static final void a(android.app.job.JobInfo.Builder builder, android.net.NetworkRequest networkRequest) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }
}
