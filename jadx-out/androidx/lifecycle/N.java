package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class N implements F0.d.c {

    /* renamed from: a, reason: collision with root package name */
    private final F0.d f10251a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10252b;

    /* renamed from: c, reason: collision with root package name */
    private android.os.Bundle f10253c;

    /* renamed from: d, reason: collision with root package name */
    private final s7.InterfaceC3236i f10254d;

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.b0 f10255b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.lifecycle.b0 b0Var) {
            super(0);
            this.f10255b = b0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.O invoke() {
            return androidx.lifecycle.M.e(this.f10255b);
        }
    }

    public N(F0.d savedStateRegistry, androidx.lifecycle.b0 viewModelStoreOwner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f10251a = savedStateRegistry;
        this.f10254d = s7.AbstractC3237j.a(new androidx.lifecycle.N.a(viewModelStoreOwner));
    }

    private final androidx.lifecycle.O c() {
        return (androidx.lifecycle.O) this.f10254d.getValue();
    }

    @Override // F0.d.c
    public android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.Bundle bundle2 = this.f10253c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (java.util.Map.Entry entry : c().e().entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            android.os.Bundle a9 = ((androidx.lifecycle.J) entry.getValue()).c().a();
            if (!kotlin.jvm.internal.Intrinsics.a(a9, android.os.Bundle.EMPTY)) {
                bundle.putBundle(str, a9);
            }
        }
        this.f10252b = false;
        return bundle;
    }

    public final android.os.Bundle b(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        d();
        android.os.Bundle bundle = this.f10253c;
        android.os.Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        android.os.Bundle bundle3 = this.f10253c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        android.os.Bundle bundle4 = this.f10253c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f10253c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f10252b) {
            return;
        }
        android.os.Bundle b9 = this.f10251a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.Bundle bundle2 = this.f10253c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (b9 != null) {
            bundle.putAll(b9);
        }
        this.f10253c = bundle;
        this.f10252b = true;
        c();
    }
}
