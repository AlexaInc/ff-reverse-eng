package androidx.startup;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile androidx.startup.a f11269d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.Object f11270e = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    final android.content.Context f11273c;

    /* renamed from: b, reason: collision with root package name */
    final java.util.Set f11272b = new java.util.HashSet();

    /* renamed from: a, reason: collision with root package name */
    final java.util.Map f11271a = new java.util.HashMap();

    a(android.content.Context context) {
        this.f11273c = context.getApplicationContext();
    }

    private java.lang.Object d(java.lang.Class cls, java.util.Set set) {
        java.lang.Object obj;
        if (K0.a.h()) {
            try {
                K0.a.c(cls.getSimpleName());
            } catch (java.lang.Throwable th) {
                K0.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new java.lang.IllegalStateException(java.lang.String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f11271a.containsKey(cls)) {
            obj = this.f11271a.get(cls);
        } else {
            set.add(cls);
            try {
                J0.a aVar = (J0.a) cls.getDeclaredConstructor(null).newInstance(null);
                java.util.List<java.lang.Class> a9 = aVar.a();
                if (!a9.isEmpty()) {
                    for (java.lang.Class cls2 : a9) {
                        if (!this.f11271a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                obj = aVar.b(this.f11273c);
                set.remove(cls);
                this.f11271a.put(cls, obj);
            } catch (java.lang.Throwable th2) {
                throw new J0.c(th2);
            }
        }
        K0.a.f();
        return obj;
    }

    public static androidx.startup.a e(android.content.Context context) {
        if (f11269d == null) {
            synchronized (f11270e) {
                try {
                    if (f11269d == null) {
                        f11269d = new androidx.startup.a(context);
                    }
                } finally {
                }
            }
        }
        return f11269d;
    }

    void a() {
        try {
            try {
                K0.a.c("Startup");
                b(this.f11273c.getPackageManager().getProviderInfo(new android.content.ComponentName(this.f11273c.getPackageName(), androidx.startup.InitializationProvider.class.getName()), 128).metaData);
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                throw new J0.c(e9);
            }
        } finally {
            K0.a.f();
        }
    }

    void b(android.os.Bundle bundle) {
        java.lang.String string = this.f11273c.getString(J0.b.f1770a);
        if (bundle != null) {
            try {
                java.util.HashSet hashSet = new java.util.HashSet();
                for (java.lang.String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        java.lang.Class<?> cls = java.lang.Class.forName(str);
                        if (J0.a.class.isAssignableFrom(cls)) {
                            this.f11272b.add(cls);
                        }
                    }
                }
                java.util.Iterator it = this.f11272b.iterator();
                while (it.hasNext()) {
                    d((java.lang.Class) it.next(), hashSet);
                }
            } catch (java.lang.ClassNotFoundException e9) {
                throw new J0.c(e9);
            }
        }
    }

    java.lang.Object c(java.lang.Class cls) {
        java.lang.Object obj;
        synchronized (f11270e) {
            try {
                obj = this.f11271a.get(cls);
                if (obj == null) {
                    obj = d(cls, new java.util.HashSet());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public java.lang.Object f(java.lang.Class cls) {
        return c(cls);
    }

    public boolean g(java.lang.Class cls) {
        return this.f11272b.contains(cls);
    }
}
