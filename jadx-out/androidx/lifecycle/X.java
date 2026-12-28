package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public class X {

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.lifecycle.X.b f10275b = new androidx.lifecycle.X.b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final t0.AbstractC3253a.b f10276c = u0.C3316g.a.f30940a;

    /* renamed from: a, reason: collision with root package name */
    private final t0.C3256d f10277a;

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        androidx.lifecycle.V a(java.lang.Class cls);

        androidx.lifecycle.V b(java.lang.Class cls, t0.AbstractC3253a abstractC3253a);

        androidx.lifecycle.V c(L7.b bVar, t0.AbstractC3253a abstractC3253a);
    }

    public static class d implements androidx.lifecycle.X.c {

        /* renamed from: b, reason: collision with root package name */
        private static androidx.lifecycle.X.d f10283b;

        /* renamed from: a, reason: collision with root package name */
        public static final androidx.lifecycle.X.d.a f10282a = new androidx.lifecycle.X.d.a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final t0.AbstractC3253a.b f10284c = u0.C3316g.a.f30940a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final androidx.lifecycle.X.d a() {
                if (androidx.lifecycle.X.d.f10283b == null) {
                    androidx.lifecycle.X.d.f10283b = new androidx.lifecycle.X.d();
                }
                androidx.lifecycle.X.d dVar = androidx.lifecycle.X.d.f10283b;
                kotlin.jvm.internal.Intrinsics.c(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.X.c
        public androidx.lifecycle.V a(java.lang.Class modelClass) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return u0.C3313d.f30934a.a(modelClass);
        }

        @Override // androidx.lifecycle.X.c
        public androidx.lifecycle.V b(java.lang.Class modelClass, t0.AbstractC3253a extras) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
            return a(modelClass);
        }

        @Override // androidx.lifecycle.X.c
        public androidx.lifecycle.V c(L7.b modelClass, t0.AbstractC3253a extras) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
            return b(E7.a.a(modelClass), extras);
        }
    }

    public static class e {
        public abstract void d(androidx.lifecycle.V v9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(androidx.lifecycle.a0 store, androidx.lifecycle.X.c factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(store, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
    }

    public final androidx.lifecycle.V a(L7.b modelClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return t0.C3256d.b(this.f10277a, modelClass, null, 2, null);
    }

    public androidx.lifecycle.V b(java.lang.Class modelClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return a(E7.a.c(modelClass));
    }

    public androidx.lifecycle.V c(java.lang.String key, java.lang.Class modelClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return this.f10277a.a(E7.a.c(modelClass), key);
    }

    public static class a extends androidx.lifecycle.X.d {

        /* renamed from: f, reason: collision with root package name */
        private static androidx.lifecycle.X.a f10279f;

        /* renamed from: d, reason: collision with root package name */
        private final android.app.Application f10281d;

        /* renamed from: e, reason: collision with root package name */
        public static final androidx.lifecycle.X.a.b f10278e = new androidx.lifecycle.X.a.b(null);

        /* renamed from: g, reason: collision with root package name */
        public static final t0.AbstractC3253a.b f10280g = new androidx.lifecycle.X.a.C0170a();

        /* renamed from: androidx.lifecycle.X$a$a, reason: collision with other inner class name */
        public static final class C0170a implements t0.AbstractC3253a.b {
            C0170a() {
            }
        }

        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final androidx.lifecycle.X.a a(android.app.Application application) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(application, "application");
                if (androidx.lifecycle.X.a.f10279f == null) {
                    androidx.lifecycle.X.a.f10279f = new androidx.lifecycle.X.a(application);
                }
                androidx.lifecycle.X.a aVar = androidx.lifecycle.X.a.f10279f;
                kotlin.jvm.internal.Intrinsics.c(aVar);
                return aVar;
            }

            private b() {
            }
        }

        private a(android.app.Application application, int i9) {
            this.f10281d = application;
        }

        private final androidx.lifecycle.V h(java.lang.Class cls, android.app.Application application) {
            if (!androidx.lifecycle.AbstractC0843a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                androidx.lifecycle.V v9 = (androidx.lifecycle.V) cls.getConstructor(android.app.Application.class).newInstance(application);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "{\n                try {\n…          }\n            }");
                return v9;
            } catch (java.lang.IllegalAccessException e9) {
                throw new java.lang.RuntimeException("Cannot create an instance of " + cls, e9);
            } catch (java.lang.InstantiationException e10) {
                throw new java.lang.RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (java.lang.NoSuchMethodException e11) {
                throw new java.lang.RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (java.lang.reflect.InvocationTargetException e12) {
                throw new java.lang.RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }

        @Override // androidx.lifecycle.X.d, androidx.lifecycle.X.c
        public androidx.lifecycle.V a(java.lang.Class modelClass) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            android.app.Application application = this.f10281d;
            if (application != null) {
                return h(modelClass, application);
            }
            throw new java.lang.UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.X.d, androidx.lifecycle.X.c
        public androidx.lifecycle.V b(java.lang.Class modelClass, t0.AbstractC3253a extras) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.f10281d != null) {
                return a(modelClass);
            }
            android.app.Application application = (android.app.Application) extras.a(f10280g);
            if (application != null) {
                return h(modelClass, application);
            }
            if (androidx.lifecycle.AbstractC0843a.class.isAssignableFrom(modelClass)) {
                throw new java.lang.IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(android.app.Application application) {
            this(application, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(application, "application");
        }
    }

    private X(t0.C3256d c3256d) {
        this.f10277a = c3256d;
    }

    public /* synthetic */ X(androidx.lifecycle.a0 a0Var, androidx.lifecycle.X.c cVar, t0.AbstractC3253a abstractC3253a, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, cVar, (i9 & 4) != 0 ? t0.AbstractC3253a.C0381a.f30774b : abstractC3253a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(androidx.lifecycle.a0 store, androidx.lifecycle.X.c factory, t0.AbstractC3253a defaultCreationExtras) {
        this(new t0.C3256d(store, factory, defaultCreationExtras));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(store, "store");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X(androidx.lifecycle.b0 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.lifecycle.a0 r0 = r4.m()
            u0.g r1 = u0.C3316g.f30939a
            androidx.lifecycle.X$c r2 = r1.b(r4)
            t0.a r4 = r1.a(r4)
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.X.<init>(androidx.lifecycle.b0):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(androidx.lifecycle.b0 owner, androidx.lifecycle.X.c factory) {
        this(owner.m(), factory, u0.C3316g.f30939a.a(owner));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
