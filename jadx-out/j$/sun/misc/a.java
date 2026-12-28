package j$.sun.misc;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final j$.sun.misc.a f24965b;

    /* renamed from: a, reason: collision with root package name */
    public final sun.misc.Unsafe f24966a;

    static {
        java.lang.reflect.Field g9 = g();
        g9.setAccessible(true);
        try {
            f24965b = new j$.sun.misc.a((sun.misc.Unsafe) g9.get(null));
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.AssertionError("Couldn't get the Unsafe", e9);
        }
    }

    public a(sun.misc.Unsafe unsafe) {
        this.f24966a = unsafe;
    }

    public static java.lang.reflect.Field g() {
        try {
            return sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        } catch (java.lang.NoSuchFieldException e9) {
            for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
                if (java.lang.reflect.Modifier.isStatic(field.getModifiers()) && sun.misc.Unsafe.class.isAssignableFrom(field.getType())) {
                    return field;
                }
            }
            throw new java.lang.AssertionError("Couldn't find the Unsafe", e9);
        }
    }

    public final int e(j$.util.concurrent.q qVar, long j9) {
        while (true) {
            int intVolatile = this.f24966a.getIntVolatile(qVar, j9);
            j$.util.concurrent.q qVar2 = qVar;
            long j10 = j9;
            if (this.f24966a.compareAndSwapInt(qVar2, j10, intVolatile, intVolatile - 4)) {
                return intVolatile;
            }
            qVar = qVar2;
            j9 = j10;
        }
    }

    public final long i(java.lang.reflect.Field field) {
        return this.f24966a.objectFieldOffset(field);
    }

    public final long h(java.lang.Class cls, java.lang.String str) {
        try {
            return i(cls.getDeclaredField(str));
        } catch (java.lang.NoSuchFieldException e9) {
            throw new java.lang.AssertionError("Cannot find field:", e9);
        }
    }

    public final int a() {
        return this.f24966a.arrayBaseOffset(j$.util.concurrent.l[].class);
    }

    public final int b() {
        return this.f24966a.arrayIndexScale(j$.util.concurrent.l[].class);
    }

    public final java.lang.Object f(java.lang.Object obj, long j9) {
        return this.f24966a.getObjectVolatile(obj, j9);
    }

    public final void j(java.lang.Object obj, long j9, j$.util.concurrent.l lVar) {
        this.f24966a.putObjectVolatile(obj, j9, lVar);
    }

    public final boolean c(java.lang.Object obj, long j9, int i9, int i10) {
        return this.f24966a.compareAndSwapInt(obj, j9, i9, i10);
    }

    public final boolean d(java.lang.Object obj, long j9, long j10, long j11) {
        return this.f24966a.compareAndSwapLong(obj, j9, j10, j11);
    }
}
