package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;
import t0.C2367d;
import u0.C2407d;
import u0.C2410g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class X {

    /* renamed from: b, reason: collision with root package name */
    public static final b f7309b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC2364a.b f7310c = C2410g.a.f23129a;

    /* renamed from: a, reason: collision with root package name */
    private final C2367d f7311a;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        V a(Class cls);

        V b(Class cls, AbstractC2364a abstractC2364a);

        V c(L7.b bVar, AbstractC2364a abstractC2364a);
    }

    public static class d implements c {

        /* renamed from: b, reason: collision with root package name */
        private static d f7317b;

        /* renamed from: a, reason: collision with root package name */
        public static final a f7316a = new a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final AbstractC2364a.b f7318c = C2410g.a.f23129a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a() {
                if (d.f7317b == null) {
                    d.f7317b = new d();
                }
                d dVar = d.f7317b;
                Intrinsics.c(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.X.c
        public V a(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return C2407d.f23123a.a(cls);
        }

        @Override // androidx.lifecycle.X.c
        public V b(Class cls, AbstractC2364a abstractC2364a) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
            return a(cls);
        }

        @Override // androidx.lifecycle.X.c
        public V c(L7.b bVar, AbstractC2364a abstractC2364a) {
            Intrinsics.checkNotNullParameter(bVar, "modelClass");
            Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
            return b(E7.a.a(bVar), abstractC2364a);
        }
    }

    public static class e {
        public abstract void d(V v5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(a0 a0Var, c cVar) {
        this(a0Var, cVar, null, 4, null);
        Intrinsics.checkNotNullParameter(a0Var, "store");
        Intrinsics.checkNotNullParameter(cVar, "factory");
    }

    public final V a(L7.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "modelClass");
        return C2367d.b(this.f7311a, bVar, null, 2, null);
    }

    public V b(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        return a(E7.a.c(cls));
    }

    public V c(String str, Class cls) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        return this.f7311a.a(E7.a.c(cls), str);
    }

    public static class a extends d {

        /* renamed from: f, reason: collision with root package name */
        private static a f7313f;

        /* renamed from: d, reason: collision with root package name */
        private final Application f7315d;

        /* renamed from: e, reason: collision with root package name */
        public static final b f7312e = new b(null);

        /* renamed from: g, reason: collision with root package name */
        public static final AbstractC2364a.b f7314g = new C0106a();

        /* renamed from: androidx.lifecycle.X$a$a, reason: collision with other inner class name */
        public static final class C0106a implements AbstractC2364a.b {
            C0106a() {
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f7313f == null) {
                    a.f7313f = new a(application);
                }
                a aVar = a.f7313f;
                Intrinsics.c(aVar);
                return aVar;
            }

            private b() {
            }
        }

        private a(Application application, int i5) {
            this.f7315d = application;
        }

        private final V h(Class cls, Application application) {
            if (!AbstractC0505a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                V v5 = (V) cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.checkNotNullExpressionValue(v5, "{\n                try {\n…          }\n            }");
                return v5;
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (NoSuchMethodException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            }
        }

        @Override // androidx.lifecycle.X.d, androidx.lifecycle.X.c
        public V a(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Application application = this.f7315d;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.X.d, androidx.lifecycle.X.c
        public V b(Class cls, AbstractC2364a abstractC2364a) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
            if (this.f7315d != null) {
                return a(cls);
            }
            Application application = (Application) abstractC2364a.a(f7314g);
            if (application != null) {
                return h(cls, application);
            }
            if (AbstractC0505a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }
    }

    private X(C2367d c2367d) {
        this.f7311a = c2367d;
    }

    public /* synthetic */ X(a0 a0Var, c cVar, AbstractC2364a abstractC2364a, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, cVar, (i5 & 4) != 0 ? AbstractC2364a.C0251a.f23065b : abstractC2364a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(a0 a0Var, c cVar, AbstractC2364a abstractC2364a) {
        this(new C2367d(a0Var, cVar, abstractC2364a));
        Intrinsics.checkNotNullParameter(a0Var, "store");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(abstractC2364a, "defaultCreationExtras");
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
            u0.g r1 = u0.C2410g.f23128a
            androidx.lifecycle.X$c r2 = r1.b(r4)
            t0.a r4 = r1.a(r4)
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.X.<init>(androidx.lifecycle.b0):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(b0 b0Var, c cVar) {
        this(b0Var.m(), cVar, C2410g.f23128a.a(b0Var));
        Intrinsics.checkNotNullParameter(b0Var, "owner");
        Intrinsics.checkNotNullParameter(cVar, "factory");
    }
}
