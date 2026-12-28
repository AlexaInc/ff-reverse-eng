package androidx.lifecycle;

import F0.d;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.X;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC2364a.b f7282a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC2364a.b f7283b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC2364a.b f7284c = new a();

    public static final class a implements AbstractC2364a.b {
        a() {
        }
    }

    public static final class b implements AbstractC2364a.b {
        b() {
        }
    }

    public static final class c implements AbstractC2364a.b {
        c() {
        }
    }

    public static final class d implements X.c {
        d() {
        }

        @Override // androidx.lifecycle.X.c
        public /* synthetic */ V a(Class cls) {
            return Y.b(this, cls);
        }

        @Override // androidx.lifecycle.X.c
        public V b(Class cls, AbstractC2364a abstractC2364a) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
            return new O();
        }

        @Override // androidx.lifecycle.X.c
        public /* synthetic */ V c(L7.b bVar, AbstractC2364a abstractC2364a) {
            return Y.a(this, bVar, abstractC2364a);
        }
    }

    private static final J a(F0.f fVar, b0 b0Var, String str, Bundle bundle) {
        N d5 = d(fVar);
        O e5 = e(b0Var);
        J j5 = (J) e5.e().get(str);
        if (j5 != null) {
            return j5;
        }
        J a5 = J.f7271f.a(d5.b(str), bundle);
        e5.e().put(str, a5);
        return a5;
    }

    public static final J b(AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(abstractC2364a, "<this>");
        F0.f fVar = (F0.f) abstractC2364a.a(f7282a);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        b0 b0Var = (b0) abstractC2364a.a(f7283b);
        if (b0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC2364a.a(f7284c);
        String str = (String) abstractC2364a.a(X.d.f7318c);
        if (str != null) {
            return a(fVar, b0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final void c(F0.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        AbstractC0515k.b b5 = fVar.getLifecycle().b();
        if (b5 != AbstractC0515k.b.INITIALIZED && b5 != AbstractC0515k.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (fVar.r().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            N n5 = new N(fVar.r(), (b0) fVar);
            fVar.r().h("androidx.lifecycle.internal.SavedStateHandlesProvider", n5);
            fVar.getLifecycle().a(new K(n5));
        }
    }

    public static final N d(F0.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        d.c c5 = fVar.r().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        N n5 = c5 instanceof N ? (N) c5 : null;
        if (n5 != null) {
            return n5;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final O e(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "<this>");
        return (O) new X(b0Var, new d()).c("androidx.lifecycle.internal.SavedStateHandlesVM", O.class);
    }
}
