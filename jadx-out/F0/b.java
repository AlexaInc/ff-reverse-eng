package F0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements androidx.lifecycle.InterfaceC0857o {

    /* renamed from: b, reason: collision with root package name */
    public static final F0.b.a f715b = new F0.b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final F0.f f716a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: F0.b$b, reason: collision with other inner class name */
    public static final class C0022b implements F0.d.c {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Set f717a;

        public C0022b(F0.d registry) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(registry, "registry");
            this.f717a = new java.util.LinkedHashSet();
            registry.h("androidx.savedstate.Restarter", this);
        }

        @Override // F0.d.c
        public android.os.Bundle a() {
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putStringArrayList("classes_to_restore", new java.util.ArrayList<>(this.f717a));
            return bundle;
        }

        public final void b(java.lang.String className) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(className, "className");
            this.f717a.add(className);
        }
    }

    public b(F0.f owner) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        this.f716a = owner;
    }

    private final void c(java.lang.String str) {
        try {
            java.lang.Class<? extends U> asSubclass = java.lang.Class.forName(str, false, F0.b.class.getClassLoader()).asSubclass(F0.d.a.class);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                java.lang.reflect.Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    java.lang.Object newInstance = declaredConstructor.newInstance(null);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newInstance, "{\n                constr…wInstance()\n            }");
                    ((F0.d.a) newInstance).a(this.f716a);
                } catch (java.lang.Exception e9) {
                    throw new java.lang.RuntimeException("Failed to instantiate " + str, e9);
                }
            } catch (java.lang.NoSuchMethodException e10) {
                throw new java.lang.IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
            }
        } catch (java.lang.ClassNotFoundException e11) {
            throw new java.lang.RuntimeException("Class " + str + " wasn't found", e11);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0857o
    public void d(androidx.lifecycle.r source, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event != androidx.lifecycle.AbstractC0853k.a.ON_CREATE) {
            throw new java.lang.AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().d(this);
        android.os.Bundle b9 = this.f716a.r().b("androidx.savedstate.Restarter");
        if (b9 == null) {
            return;
        }
        java.util.ArrayList<java.lang.String> stringArrayList = b9.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new java.lang.IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        int size = stringArrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.String str = stringArrayList.get(i9);
            i9++;
            c(str);
        }
    }
}
