package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import u0.C2409f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class V {

    /* renamed from: a, reason: collision with root package name */
    private final C2409f f7307a = new C2409f();

    public final void a(String str, AutoCloseable autoCloseable) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(autoCloseable, "closeable");
        C2409f c2409f = this.f7307a;
        if (c2409f != null) {
            c2409f.d(str, autoCloseable);
        }
    }

    public final void b() {
        C2409f c2409f = this.f7307a;
        if (c2409f != null) {
            c2409f.e();
        }
        d();
    }

    public final AutoCloseable c(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        C2409f c2409f = this.f7307a;
        if (c2409f != null) {
            return c2409f.g(str);
        }
        return null;
    }

    protected void d() {
    }
}
