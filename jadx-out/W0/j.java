package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j extends W0.h {

    /* renamed from: f, reason: collision with root package name */
    private final android.net.ConnectivityManager f5358f;

    /* renamed from: g, reason: collision with root package name */
    private final W0.j.a f5359g;

    public static final class a extends android.net.ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities capabilities) {
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str = W0.k.f5361a;
            e9.a(str, "Network capabilities changed: " + capabilities);
            W0.j jVar = W0.j.this;
            jVar.g(android.os.Build.VERSION.SDK_INT >= 28 ? W0.k.d(capabilities) : W0.k.c(jVar.f5358f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(android.net.Network network) {
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str = W0.k.f5361a;
            e9.a(str, "Network connection lost");
            W0.j jVar = W0.j.this;
            jVar.g(W0.k.c(jVar.f5358f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(android.content.Context context, a1.c taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        java.lang.Object systemService = d().getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f5358f = (android.net.ConnectivityManager) systemService;
        this.f5359g = new W0.j.a();
    }

    @Override // W0.h
    public void h() {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        try {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str3 = W0.k.f5361a;
            e9.a(str3, "Registering network callback");
            Z0.q.a(this.f5358f, this.f5359g);
        } catch (java.lang.IllegalArgumentException e10) {
            P0.AbstractC0581u e11 = P0.AbstractC0581u.e();
            str2 = W0.k.f5361a;
            e11.d(str2, "Received exception while registering network callback", e10);
        } catch (java.lang.SecurityException e12) {
            P0.AbstractC0581u e13 = P0.AbstractC0581u.e();
            str = W0.k.f5361a;
            e13.d(str, "Received exception while registering network callback", e12);
        }
    }

    @Override // W0.h
    public void i() {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        try {
            P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
            str3 = W0.k.f5361a;
            e9.a(str3, "Unregistering network callback");
            Z0.o.c(this.f5358f, this.f5359g);
        } catch (java.lang.IllegalArgumentException e10) {
            P0.AbstractC0581u e11 = P0.AbstractC0581u.e();
            str2 = W0.k.f5361a;
            e11.d(str2, "Received exception while unregistering network callback", e10);
        } catch (java.lang.SecurityException e12) {
            P0.AbstractC0581u e13 = P0.AbstractC0581u.e();
            str = W0.k.f5361a;
            e13.d(str, "Received exception while unregistering network callback", e12);
        }
    }

    @Override // W0.h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public U0.e e() {
        return W0.k.c(this.f5358f);
    }
}
