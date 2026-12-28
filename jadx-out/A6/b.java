package A6;

/* loaded from: /home/user/ff_apk/classes3.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f79a = new java.util.concurrent.atomic.AtomicReference(null);

    b() {
    }

    public boolean a(android.app.Activity activity, A6.a aVar) {
        if (d()) {
            com.twitter.sdk.android.core.l.g().a("Twitter", "Authorize already in progress");
            return false;
        }
        if (!aVar.a(activity)) {
            return false;
        }
        boolean a9 = k.b.a(this.f79a, null, aVar);
        if (!a9) {
            com.twitter.sdk.android.core.l.g().a("Twitter", "Failed to update authHandler, authorize already in progress.");
        }
        return a9;
    }

    public void b() {
        this.f79a.set(null);
    }

    public A6.a c() {
        return (A6.a) this.f79a.get();
    }

    public boolean d() {
        return this.f79a.get() != null;
    }
}
