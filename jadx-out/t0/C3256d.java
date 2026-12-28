package t0;

/* renamed from: t0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3256d {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.a0 f30776a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.X.c f30777b;

    /* renamed from: c, reason: collision with root package name */
    private final t0.AbstractC3253a f30778c;

    public C3256d(androidx.lifecycle.a0 store, androidx.lifecycle.X.c factory, t0.AbstractC3253a extras) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(store, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
        this.f30776a = store;
        this.f30777b = factory;
        this.f30778c = extras;
    }

    public static /* synthetic */ androidx.lifecycle.V b(t0.C3256d c3256d, L7.b bVar, java.lang.String str, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str = u0.C3316g.f30939a.c(bVar);
        }
        return c3256d.a(bVar, str);
    }

    public final androidx.lifecycle.V a(L7.b modelClass, java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        androidx.lifecycle.V b9 = this.f30776a.b(key);
        if (!modelClass.c(b9)) {
            t0.C3254b c3254b = new t0.C3254b(this.f30778c);
            c3254b.c(u0.C3316g.a.f30940a, key);
            androidx.lifecycle.V a9 = t0.AbstractC3257e.a(this.f30777b, modelClass, c3254b);
            this.f30776a.d(key, a9);
            return a9;
        }
        java.lang.Object obj = this.f30777b;
        if (obj instanceof androidx.lifecycle.X.e) {
            kotlin.jvm.internal.Intrinsics.c(b9);
            ((androidx.lifecycle.X.e) obj).d(b9);
        }
        kotlin.jvm.internal.Intrinsics.d(b9, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return b9;
    }
}
