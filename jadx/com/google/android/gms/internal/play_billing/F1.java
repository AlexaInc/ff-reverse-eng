package com.google.android.gms.internal.play_billing;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class F1 extends W0 {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C1217s2 zzc = C1217s2.c();

    private static final boolean g(F1 f12, boolean z5) {
        byte byteValue = ((Byte) f12.i(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean a5 = C1169i2.a().b(f12.getClass()).a(f12);
        if (z5) {
            f12.i(2, true != a5 ? null : f12, null);
        }
        return a5;
    }

    private final int k(InterfaceC1184l2 interfaceC1184l2) {
        return C1169i2.a().b(getClass()).d(this);
    }

    private static F1 l(F1 f12, byte[] bArr, int i5, int i6, C1228v1 c1228v1) {
        if (i6 == 0) {
            return f12;
        }
        F1 r5 = f12.r();
        try {
            InterfaceC1184l2 b5 = C1169i2.a().b(r5.getClass());
            b5.i(r5, bArr, 0, i6, new Z0(c1228v1));
            b5.e(r5);
            return r5;
        } catch (N1 e5) {
            throw e5;
        } catch (C1209q2 e6) {
            throw e6.a();
        } catch (IOException e7) {
            if (e7.getCause() instanceof N1) {
                throw ((N1) e7.getCause());
            }
            throw new N1(e7);
        } catch (IndexOutOfBoundsException unused) {
            throw new N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    static F1 q(Class cls) {
        Map map = zzb;
        F1 f12 = (F1) map.get(cls);
        if (f12 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f12 = (F1) map.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (f12 != null) {
            return f12;
        }
        F1 f13 = (F1) ((F1) AbstractC1241y2.j(cls)).i(6, null, null);
        if (f13 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, f13);
        return f13;
    }

    protected static F1 s(F1 f12, byte[] bArr, C1228v1 c1228v1) {
        F1 l5 = l(f12, bArr, 0, bArr.length, c1228v1);
        if (l5 == null || g(l5, true)) {
            return l5;
        }
        throw new C1209q2(l5).a();
    }

    protected static J1 t() {
        return G1.d();
    }

    protected static K1 u() {
        return C1174j2.c();
    }

    static Object v(Method method, Object obj, Object... objArr) {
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

    protected static Object w(InterfaceC1134b2 interfaceC1134b2, String str, Object[] objArr) {
        return new C1179k2(interfaceC1134b2, str, objArr);
    }

    protected static void z(Class cls, F1 f12) {
        f12.y();
        zzb.put(cls, f12);
    }

    final void A(int i5) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean B() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1134b2
    public final void a(AbstractC1212r1 abstractC1212r1) {
        C1169i2.a().b(getClass()).h(this, C1216s1.K(abstractC1212r1));
    }

    @Override // com.google.android.gms.internal.play_billing.W0
    final int c(InterfaceC1184l2 interfaceC1184l2) {
        if (B()) {
            int d5 = interfaceC1184l2.d(this);
            if (d5 >= 0) {
                return d5;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + d5);
        }
        int i5 = this.zzd & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int d6 = interfaceC1184l2.d(this);
        if (d6 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d6;
            return d6;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + d6);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1139c2
    public final /* synthetic */ InterfaceC1134b2 d() {
        return (F1) i(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1169i2.a().b(getClass()).g(this, (F1) obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1134b2
    public final int h() {
        if (B()) {
            int k5 = k(null);
            if (k5 >= 0) {
                return k5;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + k5);
        }
        int i5 = this.zzd & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int k6 = k(null);
        if (k6 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | k6;
            return k6;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + k6);
    }

    public final int hashCode() {
        if (B()) {
            return m();
        }
        int i5 = this.zza;
        if (i5 != 0) {
            return i5;
        }
        int m5 = m();
        this.zza = m5;
        return m5;
    }

    protected abstract Object i(int i5, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1134b2
    public final /* synthetic */ InterfaceC1129a2 j() {
        return (D1) i(5, null, null);
    }

    final int m() {
        return C1169i2.a().b(getClass()).c(this);
    }

    public final boolean n() {
        return g(this, true);
    }

    protected final D1 o() {
        return (D1) i(5, null, null);
    }

    public final D1 p() {
        D1 d12 = (D1) i(5, null, null);
        d12.f(this);
        return d12;
    }

    final F1 r() {
        return (F1) i(4, null, null);
    }

    public final String toString() {
        return AbstractC1144d2.a(this, super.toString());
    }

    protected final void x() {
        C1169i2.a().b(getClass()).e(this);
        y();
    }

    final void y() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
