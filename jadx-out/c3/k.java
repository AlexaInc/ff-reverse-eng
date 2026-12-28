package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
class k implements c3.e {

    /* renamed from: a, reason: collision with root package name */
    private final c3.k.a f12375a;

    /* renamed from: b, reason: collision with root package name */
    private final c3.i f12376b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f12377c;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f12378a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.Map f12379b = null;

        a(android.content.Context context) {
            this.f12378a = context;
        }

        private java.util.Map a(android.content.Context context) {
            android.os.Bundle d9 = d(context);
            if (d9 == null) {
                android.util.Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return java.util.Collections.EMPTY_MAP;
            }
            java.util.HashMap hashMap = new java.util.HashMap();
            for (java.lang.String str : d9.keySet()) {
                java.lang.Object obj = d9.get(str);
                if ((obj instanceof java.lang.String) && str.startsWith("backend:")) {
                    for (java.lang.String str2 : ((java.lang.String) obj).split(",", -1)) {
                        java.lang.String trim = str2.trim();
                        if (!trim.isEmpty()) {
                            hashMap.put(trim, str.substring(8));
                        }
                    }
                }
            }
            return hashMap;
        }

        private java.util.Map c() {
            if (this.f12379b == null) {
                this.f12379b = a(this.f12378a);
            }
            return this.f12379b;
        }

        private static android.os.Bundle d(android.content.Context context) {
            try {
                android.content.pm.PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    android.util.Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                android.content.pm.ServiceInfo serviceInfo = packageManager.getServiceInfo(new android.content.ComponentName(context, (java.lang.Class<?>) com.google.android.datatransport.runtime.backends.TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                android.util.Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                android.util.Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        c3.d b(java.lang.String str) {
            java.lang.String str2 = (java.lang.String) c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (c3.d) java.lang.Class.forName(str2).asSubclass(c3.d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (java.lang.ClassNotFoundException e9) {
                android.util.Log.w("BackendRegistry", java.lang.String.format("Class %s is not found.", str2), e9);
                return null;
            } catch (java.lang.IllegalAccessException e10) {
                android.util.Log.w("BackendRegistry", java.lang.String.format("Could not instantiate %s.", str2), e10);
                return null;
            } catch (java.lang.InstantiationException e11) {
                android.util.Log.w("BackendRegistry", java.lang.String.format("Could not instantiate %s.", str2), e11);
                return null;
            } catch (java.lang.NoSuchMethodException e12) {
                android.util.Log.w("BackendRegistry", java.lang.String.format("Could not instantiate %s", str2), e12);
                return null;
            } catch (java.lang.reflect.InvocationTargetException e13) {
                android.util.Log.w("BackendRegistry", java.lang.String.format("Could not instantiate %s", str2), e13);
                return null;
            }
        }
    }

    k(android.content.Context context, c3.i iVar) {
        this(new c3.k.a(context), iVar);
    }

    @Override // c3.e
    public synchronized c3.m a(java.lang.String str) {
        if (this.f12377c.containsKey(str)) {
            return (c3.m) this.f12377c.get(str);
        }
        c3.d b9 = this.f12375a.b(str);
        if (b9 == null) {
            return null;
        }
        c3.m create = b9.create(this.f12376b.a(str));
        this.f12377c.put(str, create);
        return create;
    }

    k(c3.k.a aVar, c3.i iVar) {
        this.f12377c = new java.util.HashMap();
        this.f12375a = aVar;
        this.f12376b = iVar;
    }
}
