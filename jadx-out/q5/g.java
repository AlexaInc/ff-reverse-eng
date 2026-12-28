package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30272a;

    /* renamed from: b, reason: collision with root package name */
    private final q5.g.c f30273b;

    private static class b implements q5.g.c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f30274a;

        private android.os.Bundle b(android.content.Context context) {
            try {
                android.content.pm.PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    android.util.Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                android.content.pm.ServiceInfo serviceInfo = packageManager.getServiceInfo(new android.content.ComponentName(context, (java.lang.Class<?>) this.f30274a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                android.util.Log.w("ComponentDiscovery", this.f30274a + " has no service info.");
                return null;
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                android.util.Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // q5.g.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.util.List a(android.content.Context context) {
            android.os.Bundle b9 = b(context);
            if (b9 == null) {
                android.util.Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return java.util.Collections.EMPTY_LIST;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.String str : b9.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(b9.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        private b(java.lang.Class cls) {
            this.f30274a = cls;
        }
    }

    interface c {
        java.util.List a(java.lang.Object obj);
    }

    g(java.lang.Object obj, q5.g.c cVar) {
        this.f30272a = obj;
        this.f30273b = cVar;
    }

    public static q5.g c(android.content.Context context, java.lang.Class cls) {
        return new q5.g(context, new q5.g.b(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.firebase.components.ComponentRegistrar d(java.lang.String str) {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(str);
            if (com.google.firebase.components.ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (com.google.firebase.components.ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new q5.q(java.lang.String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (java.lang.ClassNotFoundException unused) {
            android.util.Log.w("ComponentDiscovery", java.lang.String.format("Class %s is not an found.", str));
            return null;
        } catch (java.lang.IllegalAccessException e9) {
            throw new q5.q(java.lang.String.format("Could not instantiate %s.", str), e9);
        } catch (java.lang.InstantiationException e10) {
            throw new q5.q(java.lang.String.format("Could not instantiate %s.", str), e10);
        } catch (java.lang.NoSuchMethodException e11) {
            throw new q5.q(java.lang.String.format("Could not instantiate %s", str), e11);
        } catch (java.lang.reflect.InvocationTargetException e12) {
            throw new q5.q(java.lang.String.format("Could not instantiate %s", str), e12);
        }
    }

    public java.util.List b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (final java.lang.String str : this.f30273b.a(this.f30272a)) {
            arrayList.add(new com.google.firebase.inject.Provider() { // from class: q5.f
                @Override // com.google.firebase.inject.Provider
                public final java.lang.Object get() {
                    com.google.firebase.components.ComponentRegistrar d9;
                    d9 = q5.g.d(str);
                    return d9;
                }
            });
        }
        return arrayList;
    }
}
