package com.google.android.gms.internal.drive;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class T0 extends AbstractC0856j0 {
    private static Map<Object, T0> zzrs = new ConcurrentHashMap();
    protected U1 zzrq = U1.h();
    private int zzrr = -1;

    public static abstract class a extends AbstractC0859k0 {

        /* renamed from: a, reason: collision with root package name */
        private final T0 f13893a;

        /* renamed from: b, reason: collision with root package name */
        protected T0 f13894b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f13895c = false;

        protected a(T0 t02) {
            this.f13893a = t02;
            this.f13894b = (T0) t02.i(c.f13900d, null, null);
        }

        private static void h(T0 t02, T0 t03) {
            A1.a().c(t02).c(t02, t03);
        }

        @Override // com.google.android.gms.internal.drive.InterfaceC0883s1
        public final /* synthetic */ InterfaceC0878q1 a() {
            return this.f13893a;
        }

        public /* synthetic */ Object clone() {
            a aVar = (a) this.f13893a.i(c.f13901e, null, null);
            aVar.f((T0) o());
            return aVar;
        }

        @Override // com.google.android.gms.internal.drive.AbstractC0859k0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final a f(T0 t02) {
            j();
            h(this.f13894b, t02);
            return this;
        }

        protected final void j() {
            if (this.f13895c) {
                T0 t02 = (T0) this.f13894b.i(c.f13900d, null, null);
                h(t02, this.f13894b);
                this.f13894b = t02;
                this.f13895c = false;
            }
        }

        @Override // com.google.android.gms.internal.drive.InterfaceC0880r1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public T0 o() {
            if (this.f13895c) {
                return this.f13894b;
            }
            this.f13894b.p();
            this.f13895c = true;
            return this.f13894b;
        }

        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public final T0 q() {
            T0 t02 = (T0) o();
            if (t02.h()) {
                return t02;
            }
            throw new S1(t02);
        }
    }

    public static class b extends AbstractC0862l0 {

        /* renamed from: b, reason: collision with root package name */
        private final T0 f13896b;

        public b(T0 t02) {
            this.f13896b = t02;
        }
    }

    public enum c {

        /* renamed from: a, reason: collision with root package name */
        public static final int f13897a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f13898b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f13899c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f13900d = 4;

        /* renamed from: e, reason: collision with root package name */
        public static final int f13901e = 5;

        /* renamed from: f, reason: collision with root package name */
        public static final int f13902f = 6;

        /* renamed from: g, reason: collision with root package name */
        public static final int f13903g = 7;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ int[] f13904h = {1, 2, 3, 4, 5, 6, 7};

        /* renamed from: i, reason: collision with root package name */
        public static final int f13905i = 1;

        /* renamed from: j, reason: collision with root package name */
        public static final int f13906j = 2;

        /* renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ int[] f13907k = {1, 2};

        /* renamed from: l, reason: collision with root package name */
        public static final int f13908l = 1;

        /* renamed from: m, reason: collision with root package name */
        public static final int f13909m = 2;

        /* renamed from: n, reason: collision with root package name */
        private static final /* synthetic */ int[] f13910n = {1, 2};

        public static int[] a() {
            return (int[]) f13904h.clone();
        }
    }

    protected static Object j(InterfaceC0878q1 interfaceC0878q1, String str, Object[] objArr) {
        return new B1(interfaceC0878q1, str, objArr);
    }

    static Object k(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static void l(Class cls, T0 t02) {
        zzrs.put(cls, t02);
    }

    protected static final boolean n(T0 t02, boolean z5) {
        byte byteValue = ((Byte) t02.i(c.f13897a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e5 = A1.a().c(t02).e(t02);
        if (z5) {
            t02.i(c.f13898b, e5 ? t02 : null, null);
        }
        return e5;
    }

    static T0 r(Class cls) {
        T0 t02 = zzrs.get(cls);
        if (t02 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t02 = zzrs.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (t02 != null) {
            return t02;
        }
        T0 t03 = (T0) ((T0) a2.x(cls)).i(c.f13902f, null, null);
        if (t03 == null) {
            throw new IllegalStateException();
        }
        zzrs.put(cls, t03);
        return t03;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0883s1
    public final /* synthetic */ InterfaceC0878q1 a() {
        return (T0) i(c.f13902f, null, null);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0878q1
    public final void b(D0 d02) {
        A1.a().b(getClass()).b(this, F0.P(d02));
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0878q1
    public final int c() {
        if (this.zzrr == -1) {
            this.zzrr = A1.a().c(this).a(this);
        }
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0878q1
    public final /* synthetic */ InterfaceC0880r1 d() {
        a aVar = (a) i(c.f13901e, null, null);
        aVar.f(this);
        return aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((T0) i(c.f13902f, null, null)).getClass().isInstance(obj)) {
            return A1.a().c(this).equals(this, (T0) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0856j0
    final int f() {
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0856j0
    final void g(int i5) {
        this.zzrr = i5;
    }

    public final boolean h() {
        return n(this, true);
    }

    public int hashCode() {
        int i5 = this.zzne;
        if (i5 != 0) {
            return i5;
        }
        int hashCode = A1.a().c(this).hashCode(this);
        this.zzne = hashCode;
        return hashCode;
    }

    protected abstract Object i(int i5, Object obj, Object obj2);

    protected final void p() {
        A1.a().c(this).d(this);
    }

    protected final a q() {
        return (a) i(c.f13901e, null, null);
    }

    public String toString() {
        return AbstractC0886t1.a(this, super.toString());
    }
}
