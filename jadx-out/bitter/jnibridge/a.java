package bitter.jnibridge;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements java.lang.reflect.InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f12060a = new java.lang.Object[0];

    /* renamed from: b, reason: collision with root package name */
    public long f12061b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.reflect.Constructor f12062c;

    public a(long j9) {
        this.f12061b = j9;
        try {
            java.lang.reflect.Constructor declaredConstructor = bitter.jnibridge.g.a().getDeclaredConstructor(java.lang.Class.class, java.lang.Integer.TYPE);
            this.f12062c = declaredConstructor;
            declaredConstructor.setAccessible(true);
        } catch (java.lang.NoClassDefFoundError unused) {
            this.f12062c = null;
        } catch (java.lang.NoSuchMethodException unused2) {
            this.f12062c = null;
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.invoke.MethodHandles.Lookup in;
        java.lang.invoke.MethodHandle unreflectSpecial;
        java.lang.invoke.MethodHandle bindTo;
        java.lang.Object invokeWithArguments;
        synchronized (this.f12060a) {
            long j9 = this.f12061b;
            if (j9 == 0) {
                return null;
            }
            try {
                return bitter.jnibridge.JNIBridge.invoke(j9, method.getDeclaringClass(), method, objArr);
            } catch (java.lang.NoSuchMethodError e9) {
                if (this.f12062c == null) {
                    java.lang.System.err.println("JNIBridge error: Java interface default methods are only supported since Android Oreo");
                    throw e9;
                }
                if ((method.getModifiers() & 1024) != 0) {
                    throw e9;
                }
                if (objArr == null) {
                    objArr = new java.lang.Object[0];
                }
                java.lang.Class<?> declaringClass = method.getDeclaringClass();
                in = bitter.jnibridge.b.a(this.f12062c.newInstance(declaringClass, 2)).in(declaringClass);
                unreflectSpecial = in.unreflectSpecial(method, declaringClass);
                bindTo = unreflectSpecial.bindTo(obj);
                invokeWithArguments = bindTo.invokeWithArguments(objArr);
                return invokeWithArguments;
            }
        }
    }
}
