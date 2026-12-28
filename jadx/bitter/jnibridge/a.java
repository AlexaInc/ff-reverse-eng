package bitter.jnibridge;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f9068a = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    public long f9069b;

    /* renamed from: c, reason: collision with root package name */
    public final Constructor f9070c;

    public a(long j5) {
        this.f9069b = j5;
        try {
            Constructor declaredConstructor = g.a().getDeclaredConstructor(Class.class, Integer.TYPE);
            this.f9070c = declaredConstructor;
            declaredConstructor.setAccessible(true);
        } catch (NoClassDefFoundError unused) {
            this.f9070c = null;
        } catch (NoSuchMethodException unused2) {
            this.f9070c = null;
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        MethodHandles.Lookup in;
        MethodHandle unreflectSpecial;
        MethodHandle bindTo;
        Object invokeWithArguments;
        synchronized (this.f9068a) {
            long j5 = this.f9069b;
            if (j5 == 0) {
                return null;
            }
            try {
                return JNIBridge.invoke(j5, method.getDeclaringClass(), method, objArr);
            } catch (NoSuchMethodError e5) {
                if (this.f9070c == null) {
                    System.err.println("JNIBridge error: Java interface default methods are only supported since Android Oreo");
                    throw e5;
                }
                if ((method.getModifiers() & 1024) != 0) {
                    throw e5;
                }
                if (objArr == null) {
                    objArr = new Object[0];
                }
                Class<?> declaringClass = method.getDeclaringClass();
                in = b.a(this.f9070c.newInstance(declaringClass, 2)).in(declaringClass);
                unreflectSpecial = in.unreflectSpecial(method, declaringClass);
                bindTo = unreflectSpecial.bindTo(obj);
                invokeWithArguments = bindTo.invokeWithArguments(objArr);
                return invokeWithArguments;
            }
        }
    }
}
