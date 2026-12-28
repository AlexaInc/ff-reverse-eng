package q6;

/* renamed from: q6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3147a {

    /* renamed from: q6.a$b */
    private static class b implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final p6.InterfaceC3120a f30285a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Map f30286b;

        private boolean a(java.lang.reflect.Method method) {
            java.lang.Boolean bool = (java.lang.Boolean) this.f30286b.get(method);
            if (bool != null) {
                return bool.booleanValue();
            }
            java.lang.String name = method.getName();
            java.lang.Class<?>[] parameterTypes = method.getParameterTypes();
            for (java.lang.Class<?> cls = this.f30285a.getClass(); cls != null; cls = cls.getSuperclass()) {
                if (((q6.f) cls.getDeclaredMethod(name, parameterTypes).getAnnotation(q6.f.class)) != null) {
                    this.f30286b.put(method, java.lang.Boolean.TRUE);
                    return true;
                }
                continue;
            }
            this.f30286b.put(method, java.lang.Boolean.FALSE);
            return false;
        }

        private static boolean b(java.lang.Object obj) {
            return (obj instanceof o6.c) && ((o6.c) obj).c().l() == 401;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
            try {
                java.lang.Object invoke = method.invoke(this.f30285a, objArr);
                if (a(method) && b(invoke)) {
                    o6.c b9 = this.f30285a.b();
                    if (b9.g()) {
                        try {
                            return method.invoke(this.f30285a, objArr);
                        } catch (java.lang.reflect.InvocationTargetException e9) {
                            throw e9.getTargetException();
                        }
                    }
                    if (b9.f()) {
                        return b9;
                    }
                }
                return invoke;
            } catch (java.lang.reflect.InvocationTargetException e10) {
                throw e10.getTargetException();
            }
        }

        private b(p6.InterfaceC3120a interfaceC3120a) {
            this.f30285a = interfaceC3120a;
            this.f30286b = new j$.util.concurrent.ConcurrentHashMap(0);
        }
    }

    public static p6.InterfaceC3120a a(p6.InterfaceC3120a interfaceC3120a) {
        return (p6.InterfaceC3120a) java.lang.reflect.Proxy.newProxyInstance(interfaceC3120a.getClass().getClassLoader(), new java.lang.Class[]{p6.InterfaceC3120a.class}, new q6.AbstractC3147a.b(interfaceC3120a));
    }
}
