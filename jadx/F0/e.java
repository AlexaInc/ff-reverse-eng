package F0;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0515k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final a f504d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final f f505a;

    /* renamed from: b, reason: collision with root package name */
    private final d f506b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f507c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "owner");
            return new e(fVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e(f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public static final e a(f fVar) {
        return f504d.a(fVar);
    }

    public final d b() {
        return this.f506b;
    }

    public final void c() {
        AbstractC0515k lifecycle = this.f505a.getLifecycle();
        if (lifecycle.b() != AbstractC0515k.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new b(this.f505a));
        this.f506b.e(lifecycle);
        this.f507c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f507c) {
            c();
        }
        AbstractC0515k lifecycle = this.f505a.getLifecycle();
        if (!lifecycle.b().b(AbstractC0515k.b.STARTED)) {
            this.f506b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outBundle");
        this.f506b.g(bundle);
    }

    private e(f fVar) {
        this.f505a = fVar;
        this.f506b = new d();
    }
}
