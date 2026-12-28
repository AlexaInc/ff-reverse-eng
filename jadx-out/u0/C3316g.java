package u0;

/* renamed from: u0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3316g {

    /* renamed from: a, reason: collision with root package name */
    public static final u0.C3316g f30939a = new u0.C3316g();

    /* renamed from: u0.g$a */
    public static final class a implements t0.AbstractC3253a.b {

        /* renamed from: a, reason: collision with root package name */
        public static final u0.C3316g.a f30940a = new u0.C3316g.a();

        private a() {
        }
    }

    private C3316g() {
    }

    public final t0.AbstractC3253a a(androidx.lifecycle.b0 owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof androidx.lifecycle.InterfaceC0851i ? ((androidx.lifecycle.InterfaceC0851i) owner).g() : t0.AbstractC3253a.C0381a.f30774b;
    }

    public final androidx.lifecycle.X.c b(androidx.lifecycle.b0 owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof androidx.lifecycle.InterfaceC0851i ? ((androidx.lifecycle.InterfaceC0851i) owner).f() : u0.C3312c.f30933a;
    }

    public final java.lang.String c(L7.b modelClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        java.lang.String a9 = u0.AbstractC3317h.a(modelClass);
        if (a9 == null) {
            throw new java.lang.IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + a9;
    }

    public final androidx.lifecycle.V d() {
        throw new java.lang.UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
