package e8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f23637a = new java.util.LinkedHashSet();

    public final synchronized void a(Z7.F route) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(route, "route");
        this.f23637a.remove(route);
    }

    public final synchronized void b(Z7.F failedRoute) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        this.f23637a.add(failedRoute);
    }

    public final synchronized boolean c(Z7.F route) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(route, "route");
        return this.f23637a.contains(route);
    }
}
