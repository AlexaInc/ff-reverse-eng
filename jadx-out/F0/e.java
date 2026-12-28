package F0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final F0.e.a f726d = new F0.e.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final F0.f f727a;

    /* renamed from: b, reason: collision with root package name */
    private final F0.d f728b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f729c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F0.e a(F0.f owner) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
            return new F0.e(owner, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e(F0.f fVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public static final F0.e a(F0.f fVar) {
        return f726d.a(fVar);
    }

    public final F0.d b() {
        return this.f728b;
    }

    public final void c() {
        androidx.lifecycle.AbstractC0853k lifecycle = this.f727a.getLifecycle();
        if (lifecycle.b() != androidx.lifecycle.AbstractC0853k.b.INITIALIZED) {
            throw new java.lang.IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new F0.b(this.f727a));
        this.f728b.e(lifecycle);
        this.f729c = true;
    }

    public final void d(android.os.Bundle bundle) {
        if (!this.f729c) {
            c();
        }
        androidx.lifecycle.AbstractC0853k lifecycle = this.f727a.getLifecycle();
        if (!lifecycle.b().b(androidx.lifecycle.AbstractC0853k.b.STARTED)) {
            this.f728b.f(bundle);
            return;
        }
        throw new java.lang.IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(android.os.Bundle outBundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.f728b.g(outBundle);
    }

    private e(F0.f fVar) {
        this.f727a = fVar;
        this.f728b = new F0.d();
    }
}
