package com.google.android.gms.internal.measurement;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Z4 extends AbstractC1052q4 {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected P5 zzc = P5.c();

    private static final boolean D(Z4 z42, boolean z5) {
        byte byteValue = ((Byte) z42.E(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean a5 = F5.a().b(z42.getClass()).a(z42);
        if (z5) {
            z42.E(2, true != a5 ? null : z42, null);
        }
        return a5;
    }

    private final int h(I5 i5) {
        return F5.a().b(getClass()).d(this);
    }

    static Z4 m(Class cls) {
        Map map = zzb;
        Z4 z42 = (Z4) map.get(cls);
        if (z42 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                z42 = (Z4) map.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (z42 != null) {
            return z42;
        }
        Z4 z43 = (Z4) ((Z4) V5.j(cls)).E(6, null, null);
        if (z43 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, z43);
        return z43;
    }

    protected static InterfaceC0938d5 p() {
        return C0911a5.d();
    }

    protected static InterfaceC0947e5 q() {
        return C1019m5.c();
    }

    protected static InterfaceC0947e5 s(InterfaceC0947e5 interfaceC0947e5) {
        int size = interfaceC0947e5.size();
        return interfaceC0947e5.o(size + size);
    }

    protected static InterfaceC0956f5 t() {
        return G5.c();
    }

    protected static InterfaceC0956f5 u(InterfaceC0956f5 interfaceC0956f5) {
        int size = interfaceC0956f5.size();
        return interfaceC0956f5.o(size + size);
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

    protected static Object w(InterfaceC1108x5 interfaceC1108x5, String str, Object[] objArr) {
        return new H5(interfaceC1108x5, str, objArr);
    }

    protected static void z(Class cls, Z4 z42) {
        z42.y();
        zzb.put(cls, z42);
    }

    final void A(int i5) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean B() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object E(int i5, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1116y5
    public final /* synthetic */ InterfaceC1108x5 a() {
        return (Z4) E(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1108x5
    public final void b(L4 l42) {
        F5.a().b(getClass()).i(this, M4.K(l42));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1108x5
    public final int c() {
        if (B()) {
            int h5 = h(null);
            if (h5 >= 0) {
                return h5;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + h5);
        }
        int i5 = this.zzd & Integer.MAX_VALUE;
        if (i5 != Integer.MAX_VALUE) {
            return i5;
        }
        int h6 = h(null);
        if (h6 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | h6;
            return h6;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + h6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1108x5
    public final /* synthetic */ InterfaceC1100w5 d() {
        return (W4) E(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1052q4
    final int e(I5 i5) {
        if (B()) {
            int d5 = i5.d(this);
            if (d5 >= 0) {
                return d5;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + d5);
        }
        int i6 = this.zzd & Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int d6 = i5.d(this);
        if (d6 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d6;
            return d6;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + d6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return F5.a().b(getClass()).g(this, (Z4) obj);
    }

    public final int hashCode() {
        if (B()) {
            return j();
        }
        int i5 = this.zza;
        if (i5 != 0) {
            return i5;
        }
        int j5 = j();
        this.zza = j5;
        return j5;
    }

    public final boolean i() {
        return D(this, true);
    }

    final int j() {
        return F5.a().b(getClass()).c(this);
    }

    protected final W4 k() {
        return (W4) E(5, null, null);
    }

    public final W4 l() {
        W4 w42 = (W4) E(5, null, null);
        w42.q(this);
        return w42;
    }

    final Z4 o() {
        return (Z4) E(4, null, null);
    }

    public final String toString() {
        return AbstractC1124z5.a(this, super.toString());
    }

    protected final void x() {
        F5.a().b(getClass()).e(this);
        y();
    }

    final void y() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
