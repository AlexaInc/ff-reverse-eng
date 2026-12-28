package androidx.lifecycle;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0844b {

    /* renamed from: c, reason: collision with root package name */
    static androidx.lifecycle.C0844b f10286c = new androidx.lifecycle.C0844b();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f10287a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f10288b = new java.util.HashMap();

    /* renamed from: androidx.lifecycle.b$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        final java.util.Map f10289a = new java.util.HashMap();

        /* renamed from: b, reason: collision with root package name */
        final java.util.Map f10290b;

        a(java.util.Map map) {
            this.f10290b = map;
            for (java.util.Map.Entry entry : map.entrySet()) {
                androidx.lifecycle.AbstractC0853k.a aVar = (androidx.lifecycle.AbstractC0853k.a) entry.getValue();
                java.util.List list = (java.util.List) this.f10289a.get(aVar);
                if (list == null) {
                    list = new java.util.ArrayList();
                    this.f10289a.put(aVar, list);
                }
                list.add((androidx.lifecycle.C0844b.C0171b) entry.getKey());
            }
        }

        private static void b(java.util.List list, androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar, java.lang.Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((androidx.lifecycle.C0844b.C0171b) list.get(size)).a(rVar, aVar, obj);
                }
            }
        }

        void a(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar, java.lang.Object obj) {
            b((java.util.List) this.f10289a.get(aVar), rVar, aVar, obj);
            b((java.util.List) this.f10289a.get(androidx.lifecycle.AbstractC0853k.a.ON_ANY), rVar, aVar, obj);
        }
    }

    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0171b {

        /* renamed from: a, reason: collision with root package name */
        final int f10291a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.reflect.Method f10292b;

        C0171b(int i9, java.lang.reflect.Method method) {
            this.f10291a = i9;
            this.f10292b = method;
            method.setAccessible(true);
        }

        void a(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a aVar, java.lang.Object obj) {
            try {
                int i9 = this.f10291a;
                if (i9 == 0) {
                    this.f10292b.invoke(obj, null);
                } else if (i9 == 1) {
                    this.f10292b.invoke(obj, rVar);
                } else {
                    if (i9 != 2) {
                        return;
                    }
                    this.f10292b.invoke(obj, rVar, aVar);
                }
            } catch (java.lang.IllegalAccessException e9) {
                throw new java.lang.RuntimeException(e9);
            } catch (java.lang.reflect.InvocationTargetException e10) {
                throw new java.lang.RuntimeException("Failed to call observer method", e10.getCause());
            }
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof androidx.lifecycle.C0844b.C0171b)) {
                return false;
            }
            androidx.lifecycle.C0844b.C0171b c0171b = (androidx.lifecycle.C0844b.C0171b) obj;
            return this.f10291a == c0171b.f10291a && this.f10292b.getName().equals(c0171b.f10292b.getName());
        }

        public int hashCode() {
            return (this.f10291a * 31) + this.f10292b.getName().hashCode();
        }
    }

    C0844b() {
    }

    private androidx.lifecycle.C0844b.a a(java.lang.Class cls, java.lang.reflect.Method[] methodArr) {
        int i9;
        androidx.lifecycle.C0844b.a c9;
        java.lang.Class superclass = cls.getSuperclass();
        java.util.HashMap hashMap = new java.util.HashMap();
        if (superclass != null && (c9 = c(superclass)) != null) {
            hashMap.putAll(c9.f10290b);
        }
        for (java.lang.Class<?> cls2 : cls.getInterfaces()) {
            for (java.util.Map.Entry entry : c(cls2).f10290b.entrySet()) {
                e(hashMap, (androidx.lifecycle.C0844b.C0171b) entry.getKey(), (androidx.lifecycle.AbstractC0853k.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z9 = false;
        for (java.lang.reflect.Method method : methodArr) {
            androidx.lifecycle.C c10 = (androidx.lifecycle.C) method.getAnnotation(androidx.lifecycle.C.class);
            if (c10 != null) {
                java.lang.Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i9 = 0;
                } else {
                    if (!androidx.lifecycle.r.class.isAssignableFrom(parameterTypes[0])) {
                        throw new java.lang.IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i9 = 1;
                }
                androidx.lifecycle.AbstractC0853k.a value = c10.value();
                if (parameterTypes.length > 1) {
                    if (!androidx.lifecycle.AbstractC0853k.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new java.lang.IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != androidx.lifecycle.AbstractC0853k.a.ON_ANY) {
                        throw new java.lang.IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i9 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new java.lang.IllegalArgumentException("cannot have more than 2 params");
                }
                e(hashMap, new androidx.lifecycle.C0844b.C0171b(i9, method), value, cls);
                z9 = true;
            }
        }
        androidx.lifecycle.C0844b.a aVar = new androidx.lifecycle.C0844b.a(hashMap);
        this.f10287a.put(cls, aVar);
        this.f10288b.put(cls, java.lang.Boolean.valueOf(z9));
        return aVar;
    }

    private java.lang.reflect.Method[] b(java.lang.Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (java.lang.NoClassDefFoundError e9) {
            throw new java.lang.IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e9);
        }
    }

    private void e(java.util.Map map, androidx.lifecycle.C0844b.C0171b c0171b, androidx.lifecycle.AbstractC0853k.a aVar, java.lang.Class cls) {
        androidx.lifecycle.AbstractC0853k.a aVar2 = (androidx.lifecycle.AbstractC0853k.a) map.get(c0171b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0171b, aVar);
                return;
            }
            return;
        }
        throw new java.lang.IllegalArgumentException("Method " + c0171b.f10292b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    androidx.lifecycle.C0844b.a c(java.lang.Class cls) {
        androidx.lifecycle.C0844b.a aVar = (androidx.lifecycle.C0844b.a) this.f10287a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(java.lang.Class cls) {
        java.lang.Boolean bool = (java.lang.Boolean) this.f10288b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        java.lang.reflect.Method[] b9 = b(cls);
        for (java.lang.reflect.Method method : b9) {
            if (((androidx.lifecycle.C) method.getAnnotation(androidx.lifecycle.C.class)) != null) {
                a(cls, b9);
                return true;
            }
        }
        this.f10288b.put(cls, java.lang.Boolean.FALSE);
        return false;
    }
}
