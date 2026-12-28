package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0506b {

    /* renamed from: c, reason: collision with root package name */
    static C0506b f7320c = new C0506b();

    /* renamed from: a, reason: collision with root package name */
    private final Map f7321a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f7322b = new HashMap();

    /* renamed from: androidx.lifecycle.b$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        final Map f7323a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f7324b;

        a(Map map) {
            this.f7324b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC0515k.a aVar = (AbstractC0515k.a) entry.getValue();
                List list = (List) this.f7323a.get(aVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f7323a.put(aVar, list);
                }
                list.add((C0107b) entry.getKey());
            }
        }

        private static void b(List list, r rVar, AbstractC0515k.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0107b) list.get(size)).a(rVar, aVar, obj);
                }
            }
        }

        void a(r rVar, AbstractC0515k.a aVar, Object obj) {
            b((List) this.f7323a.get(aVar), rVar, aVar, obj);
            b((List) this.f7323a.get(AbstractC0515k.a.ON_ANY), rVar, aVar, obj);
        }
    }

    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0107b {

        /* renamed from: a, reason: collision with root package name */
        final int f7325a;

        /* renamed from: b, reason: collision with root package name */
        final Method f7326b;

        C0107b(int i5, Method method) {
            this.f7325a = i5;
            this.f7326b = method;
            method.setAccessible(true);
        }

        void a(r rVar, AbstractC0515k.a aVar, Object obj) {
            try {
                int i5 = this.f7325a;
                if (i5 == 0) {
                    this.f7326b.invoke(obj, null);
                } else if (i5 == 1) {
                    this.f7326b.invoke(obj, rVar);
                } else {
                    if (i5 != 2) {
                        return;
                    }
                    this.f7326b.invoke(obj, rVar, aVar);
                }
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException("Failed to call observer method", e6.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0107b)) {
                return false;
            }
            C0107b c0107b = (C0107b) obj;
            return this.f7325a == c0107b.f7325a && this.f7326b.getName().equals(c0107b.f7326b.getName());
        }

        public int hashCode() {
            return (this.f7325a * 31) + this.f7326b.getName().hashCode();
        }
    }

    C0506b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i5;
        a c5;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c5 = c(superclass)) != null) {
            hashMap.putAll(c5.f7324b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f7324b.entrySet()) {
                e(hashMap, (C0107b) entry.getKey(), (AbstractC0515k.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            C c6 = (C) method.getAnnotation(C.class);
            if (c6 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i5 = 0;
                } else {
                    if (!r.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i5 = 1;
                }
                AbstractC0515k.a value = c6.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC0515k.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != AbstractC0515k.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i5 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(hashMap, new C0107b(i5, method), value, cls);
                z5 = true;
            }
        }
        a aVar = new a(hashMap);
        this.f7321a.put(cls, aVar);
        this.f7322b.put(cls, Boolean.valueOf(z5));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e5) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
        }
    }

    private void e(Map map, C0107b c0107b, AbstractC0515k.a aVar, Class cls) {
        AbstractC0515k.a aVar2 = (AbstractC0515k.a) map.get(c0107b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0107b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0107b.f7326b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f7321a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f7322b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b5 = b(cls);
        for (Method method : b5) {
            if (((C) method.getAnnotation(C.class)) != null) {
                a(cls, b5);
                return true;
            }
        }
        this.f7322b.put(cls, Boolean.FALSE);
        return false;
    }
}
