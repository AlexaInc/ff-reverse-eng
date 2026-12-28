package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class V {

    /* renamed from: a, reason: collision with root package name */
    private final u0.C3315f f10273a = new u0.C3315f();

    public final void a(java.lang.String key, java.lang.AutoCloseable closeable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(closeable, "closeable");
        u0.C3315f c3315f = this.f10273a;
        if (c3315f != null) {
            c3315f.d(key, closeable);
        }
    }

    public final void b() {
        u0.C3315f c3315f = this.f10273a;
        if (c3315f != null) {
            c3315f.e();
        }
        d();
    }

    public final java.lang.AutoCloseable c(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        u0.C3315f c3315f = this.f10273a;
        if (c3315f != null) {
            return c3315f.g(key);
        }
        return null;
    }

    protected void d() {
    }
}
