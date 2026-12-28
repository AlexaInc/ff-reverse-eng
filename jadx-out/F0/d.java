package F0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: g, reason: collision with root package name */
    private static final F0.d.b f719g = new F0.d.b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f721b;

    /* renamed from: c, reason: collision with root package name */
    private android.os.Bundle f722c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f723d;

    /* renamed from: e, reason: collision with root package name */
    private F0.b.C0022b f724e;

    /* renamed from: a, reason: collision with root package name */
    private final u.C3309b f720a = new u.C3309b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f725f = true;

    public interface a {
        void a(F0.f fVar);
    }

    private static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        android.os.Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(F0.d this$0, androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.AbstractC0853k.a.ON_START) {
            this$0.f725f = true;
        } else if (event == androidx.lifecycle.AbstractC0853k.a.ON_STOP) {
            this$0.f725f = false;
        }
    }

    public final android.os.Bundle b(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f723d) {
            throw new java.lang.IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        android.os.Bundle bundle = this.f722c;
        if (bundle == null) {
            return null;
        }
        android.os.Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        android.os.Bundle bundle3 = this.f722c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        android.os.Bundle bundle4 = this.f722c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f722c = null;
        return bundle2;
    }

    public final F0.d.c c(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.util.Iterator it = this.f720a.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry components = (java.util.Map.Entry) it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(components, "components");
            java.lang.String str = (java.lang.String) components.getKey();
            F0.d.c cVar = (F0.d.c) components.getValue();
            if (kotlin.jvm.internal.Intrinsics.a(str, key)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(androidx.lifecycle.AbstractC0853k lifecycle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f721b) {
            throw new java.lang.IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new androidx.lifecycle.InterfaceC0857o() { // from class: F0.c
            @Override // androidx.lifecycle.InterfaceC0857o
            public final void d(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar) {
                F0.d.d(F0.d.this, rVar, aVar);
            }
        });
        this.f721b = true;
    }

    public final void f(android.os.Bundle bundle) {
        if (!this.f721b) {
            throw new java.lang.IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f723d) {
            throw new java.lang.IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f722c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f723d = true;
    }

    public final void g(android.os.Bundle outBundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.Bundle bundle2 = this.f722c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        u.C3309b.d e9 = this.f720a.e();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(e9, "this.components.iteratorWithAdditions()");
        while (e9.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) e9.next();
            bundle.putBundle((java.lang.String) entry.getKey(), ((F0.d.c) entry.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    public final void h(java.lang.String key, F0.d.c provider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
        if (((F0.d.c) this.f720a.h(key, provider)) != null) {
            throw new java.lang.IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(java.lang.Class clazz) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.f725f) {
            throw new java.lang.IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        F0.b.C0022b c0022b = this.f724e;
        if (c0022b == null) {
            c0022b = new F0.b.C0022b(this);
        }
        this.f724e = c0022b;
        try {
            clazz.getDeclaredConstructor(null);
            F0.b.C0022b c0022b2 = this.f724e;
            if (c0022b2 != null) {
                java.lang.String name = clazz.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
                c0022b2.b(name);
            }
        } catch (java.lang.NoSuchMethodException e9) {
            throw new java.lang.IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e9);
        }
    }
}
