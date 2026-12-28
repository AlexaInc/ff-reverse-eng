package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Z4 extends com.google.android.gms.internal.measurement.AbstractC1412q4 {
    private static final java.util.Map zzb = new j$.util.concurrent.ConcurrentHashMap();
    private int zzd = -1;
    protected com.google.android.gms.internal.measurement.P5 zzc = com.google.android.gms.internal.measurement.P5.c();

    private static final boolean D(com.google.android.gms.internal.measurement.Z4 z42, boolean z9) {
        byte byteValue = ((java.lang.Byte) z42.E(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean a9 = com.google.android.gms.internal.measurement.F5.a().b(z42.getClass()).a(z42);
        if (z9) {
            z42.E(2, true != a9 ? null : z42, null);
        }
        return a9;
    }

    private final int h(com.google.android.gms.internal.measurement.I5 i52) {
        return com.google.android.gms.internal.measurement.F5.a().b(getClass()).d(this);
    }

    static com.google.android.gms.internal.measurement.Z4 m(java.lang.Class cls) {
        java.util.Map map = zzb;
        com.google.android.gms.internal.measurement.Z4 z42 = (com.google.android.gms.internal.measurement.Z4) map.get(cls);
        if (z42 == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                z42 = (com.google.android.gms.internal.measurement.Z4) map.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (z42 != null) {
            return z42;
        }
        com.google.android.gms.internal.measurement.Z4 z43 = (com.google.android.gms.internal.measurement.Z4) ((com.google.android.gms.internal.measurement.Z4) com.google.android.gms.internal.measurement.V5.j(cls)).E(6, null, null);
        if (z43 == null) {
            throw new java.lang.IllegalStateException();
        }
        map.put(cls, z43);
        return z43;
    }

    protected static com.google.android.gms.internal.measurement.InterfaceC1298d5 p() {
        return com.google.android.gms.internal.measurement.C1271a5.d();
    }

    protected static com.google.android.gms.internal.measurement.InterfaceC1307e5 q() {
        return com.google.android.gms.internal.measurement.C1379m5.c();
    }

    protected static com.google.android.gms.internal.measurement.InterfaceC1307e5 s(com.google.android.gms.internal.measurement.InterfaceC1307e5 interfaceC1307e5) {
        int size = interfaceC1307e5.size();
        return interfaceC1307e5.o(size + size);
    }

    protected static com.google.android.gms.internal.measurement.InterfaceC1316f5 t() {
        return com.google.android.gms.internal.measurement.G5.c();
    }

    protected static com.google.android.gms.internal.measurement.InterfaceC1316f5 u(com.google.android.gms.internal.measurement.InterfaceC1316f5 interfaceC1316f5) {
        int size = interfaceC1316f5.size();
        return interfaceC1316f5.o(size + size);
    }

    static java.lang.Object v(java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            java.lang.Throwable cause = e10.getCause();
            if (cause instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) cause);
            }
            if (cause instanceof java.lang.Error) {
                throw ((java.lang.Error) cause);
            }
            throw new java.lang.RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static java.lang.Object w(com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, java.lang.String str, java.lang.Object[] objArr) {
        return new com.google.android.gms.internal.measurement.H5(interfaceC1468x5, str, objArr);
    }

    protected static void z(java.lang.Class cls, com.google.android.gms.internal.measurement.Z4 z42) {
        z42.y();
        zzb.put(cls, z42);
    }

    final void A(int i9) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | com.google.protobuf.Reader.READ_DONE;
    }

    final boolean B() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1476y5
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC1468x5 a() {
        return (com.google.android.gms.internal.measurement.Z4) E(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1468x5
    public final void b(com.google.android.gms.internal.measurement.L4 l42) {
        com.google.android.gms.internal.measurement.F5.a().b(getClass()).i(this, com.google.android.gms.internal.measurement.M4.K(l42));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1468x5
    public final int c() {
        if (B()) {
            int h9 = h(null);
            if (h9 >= 0) {
                return h9;
            }
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + h9);
        }
        int i9 = this.zzd & com.google.protobuf.Reader.READ_DONE;
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        int h10 = h(null);
        if (h10 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | h10;
            return h10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + h10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1468x5
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC1460w5 d() {
        return (com.google.android.gms.internal.measurement.W4) E(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1412q4
    final int e(com.google.android.gms.internal.measurement.I5 i52) {
        if (B()) {
            int d9 = i52.d(this);
            if (d9 >= 0) {
                return d9;
            }
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + d9);
        }
        int i9 = this.zzd & com.google.protobuf.Reader.READ_DONE;
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        int d10 = i52.d(this);
        if (d10 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d10;
            return d10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + d10);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return com.google.android.gms.internal.measurement.F5.a().b(getClass()).g(this, (com.google.android.gms.internal.measurement.Z4) obj);
    }

    public final int hashCode() {
        if (B()) {
            return j();
        }
        int i9 = this.zza;
        if (i9 != 0) {
            return i9;
        }
        int j9 = j();
        this.zza = j9;
        return j9;
    }

    public final boolean i() {
        return D(this, true);
    }

    final int j() {
        return com.google.android.gms.internal.measurement.F5.a().b(getClass()).c(this);
    }

    protected final com.google.android.gms.internal.measurement.W4 k() {
        return (com.google.android.gms.internal.measurement.W4) E(5, null, null);
    }

    public final com.google.android.gms.internal.measurement.W4 l() {
        com.google.android.gms.internal.measurement.W4 w42 = (com.google.android.gms.internal.measurement.W4) E(5, null, null);
        w42.q(this);
        return w42;
    }

    final com.google.android.gms.internal.measurement.Z4 o() {
        return (com.google.android.gms.internal.measurement.Z4) E(4, null, null);
    }

    public final java.lang.String toString() {
        return com.google.android.gms.internal.measurement.AbstractC1484z5.a(this, super.toString());
    }

    protected final void x() {
        com.google.android.gms.internal.measurement.F5.a().b(getClass()).e(this);
        y();
    }

    final void y() {
        this.zzd &= com.google.protobuf.Reader.READ_DONE;
    }
}
