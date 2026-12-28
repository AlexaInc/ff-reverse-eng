package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.X;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P extends X.e implements X.c {

    /* renamed from: a, reason: collision with root package name */
    private Application f7291a;

    /* renamed from: b, reason: collision with root package name */
    private final X.c f7292b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f7293c;

    /* renamed from: d, reason: collision with root package name */
    private AbstractC0515k f7294d;

    /* renamed from: e, reason: collision with root package name */
    private F0.d f7295e;

    public P(Application application, F0.f fVar, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fVar, "owner");
        this.f7295e = fVar.r();
        this.f7294d = fVar.getLifecycle();
        this.f7293c = bundle;
        this.f7291a = application;
        this.f7292b = application != null ? X.a.f7312e.a(application) : new X.a();
    }

    @Override // androidx.lifecycle.X.c
    public V a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.X.c
    public V b(Class cls, AbstractC2364a abstractC2364a) {
        List list;
        Constructor c5;
        List list2;
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
        String str = (String) abstractC2364a.a(X.d.f7318c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (abstractC2364a.a(M.f7282a) == null || abstractC2364a.a(M.f7283b) == null) {
            if (this.f7294d != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) abstractC2364a.a(X.a.f7314g);
        boolean isAssignableFrom = AbstractC0505a.class.isAssignableFrom(cls);
        if (!isAssignableFrom || application == null) {
            list = Q.f7297b;
            c5 = Q.c(cls, list);
        } else {
            list2 = Q.f7296a;
            c5 = Q.c(cls, list2);
        }
        return c5 == null ? this.f7292b.b(cls, abstractC2364a) : (!isAssignableFrom || application == null) ? Q.d(cls, c5, M.b(abstractC2364a)) : Q.d(cls, c5, application, M.b(abstractC2364a));
    }

    @Override // androidx.lifecycle.X.c
    public /* synthetic */ V c(L7.b bVar, AbstractC2364a abstractC2364a) {
        return Y.a(this, bVar, abstractC2364a);
    }

    @Override // androidx.lifecycle.X.e
    public void d(V v5) {
        Intrinsics.checkNotNullParameter(v5, "viewModel");
        if (this.f7294d != null) {
            F0.d dVar = this.f7295e;
            Intrinsics.c(dVar);
            AbstractC0515k abstractC0515k = this.f7294d;
            Intrinsics.c(abstractC0515k);
            C0514j.a(v5, dVar, abstractC0515k);
        }
    }

    public final V e(String str, Class cls) {
        List list;
        Constructor c5;
        V d5;
        Application application;
        List list2;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        AbstractC0515k abstractC0515k = this.f7294d;
        if (abstractC0515k == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC0505a.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.f7291a == null) {
            list = Q.f7297b;
            c5 = Q.c(cls, list);
        } else {
            list2 = Q.f7296a;
            c5 = Q.c(cls, list2);
        }
        if (c5 == null) {
            return this.f7291a != null ? this.f7292b.a(cls) : X.d.f7316a.a().a(cls);
        }
        F0.d dVar = this.f7295e;
        Intrinsics.c(dVar);
        L b5 = C0514j.b(dVar, abstractC0515k, str, this.f7293c);
        if (!isAssignableFrom || (application = this.f7291a) == null) {
            d5 = Q.d(cls, c5, b5.i());
        } else {
            Intrinsics.c(application);
            d5 = Q.d(cls, c5, application, b5.i());
        }
        d5.a("androidx.lifecycle.savedstate.vm.tag", b5);
        return d5;
    }
}
