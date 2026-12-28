package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l extends W0.e {

    /* renamed from: g, reason: collision with root package name */
    private final android.net.ConnectivityManager f5362g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(android.content.Context context, a1.c taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        java.lang.Object systemService = d().getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f5362g = (android.net.ConnectivityManager) systemService;
    }

    @Override // W0.e
    public android.content.IntentFilter j() {
        return new android.content.IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // W0.e
    public void k(android.content.Intent intent) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (kotlin.jvm.internal.Intrinsics.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str = W0.k.f5361a;
            e9.a(str, "Network broadcast received");
            g(W0.k.c(this.f5362g));
        }
    }

    @Override // W0.h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public U0.e e() {
        return W0.k.c(this.f5362g);
    }
}
