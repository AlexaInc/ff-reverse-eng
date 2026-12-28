package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class F1 extends com.google.android.gms.internal.play_billing.W0 {
    private static final java.util.Map zzb = new j$.util.concurrent.ConcurrentHashMap();
    private int zzd = -1;
    protected com.google.android.gms.internal.play_billing.C1577s2 zzc = com.google.android.gms.internal.play_billing.C1577s2.c();

    private static final boolean g(com.google.android.gms.internal.play_billing.F1 f12, boolean z9) {
        byte byteValue = ((java.lang.Byte) f12.i(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean a9 = com.google.android.gms.internal.play_billing.C1529i2.a().b(f12.getClass()).a(f12);
        if (z9) {
            f12.i(2, true != a9 ? null : f12, null);
        }
        return a9;
    }

    private final int k(com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        return com.google.android.gms.internal.play_billing.C1529i2.a().b(getClass()).d(this);
    }

    private static com.google.android.gms.internal.play_billing.F1 l(com.google.android.gms.internal.play_billing.F1 f12, byte[] bArr, int i9, int i10, com.google.android.gms.internal.play_billing.C1588v1 c1588v1) {
        if (i10 == 0) {
            return f12;
        }
        com.google.android.gms.internal.play_billing.F1 r9 = f12.r();
        try {
            com.google.android.gms.internal.play_billing.InterfaceC1544l2 b9 = com.google.android.gms.internal.play_billing.C1529i2.a().b(r9.getClass());
            b9.i(r9, bArr, 0, i10, new com.google.android.gms.internal.play_billing.Z0(c1588v1));
            b9.e(r9);
            return r9;
        } catch (com.google.android.gms.internal.play_billing.N1 e9) {
            throw e9;
        } catch (com.google.android.gms.internal.play_billing.C1569q2 e10) {
            throw e10.a();
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof com.google.android.gms.internal.play_billing.N1) {
                throw ((com.google.android.gms.internal.play_billing.N1) e11.getCause());
            }
            throw new com.google.android.gms.internal.play_billing.N1(e11);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw new com.google.android.gms.internal.play_billing.N1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    static com.google.android.gms.internal.play_billing.F1 q(java.lang.Class cls) {
        java.util.Map map = zzb;
        com.google.android.gms.internal.play_billing.F1 f12 = (com.google.android.gms.internal.play_billing.F1) map.get(cls);
        if (f12 == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                f12 = (com.google.android.gms.internal.play_billing.F1) map.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (f12 != null) {
            return f12;
        }
        com.google.android.gms.internal.play_billing.F1 f13 = (com.google.android.gms.internal.play_billing.F1) ((com.google.android.gms.internal.play_billing.F1) com.google.android.gms.internal.play_billing.AbstractC1601y2.j(cls)).i(6, null, null);
        if (f13 == null) {
            throw new java.lang.IllegalStateException();
        }
        map.put(cls, f13);
        return f13;
    }

    protected static com.google.android.gms.internal.play_billing.F1 s(com.google.android.gms.internal.play_billing.F1 f12, byte[] bArr, com.google.android.gms.internal.play_billing.C1588v1 c1588v1) {
        com.google.android.gms.internal.play_billing.F1 l9 = l(f12, bArr, 0, bArr.length, c1588v1);
        if (l9 == null || g(l9, true)) {
            return l9;
        }
        throw new com.google.android.gms.internal.play_billing.C1569q2(l9).a();
    }

    protected static com.google.android.gms.internal.play_billing.J1 t() {
        return com.google.android.gms.internal.play_billing.G1.d();
    }

    protected static com.google.android.gms.internal.play_billing.K1 u() {
        return com.google.android.gms.internal.play_billing.C1534j2.c();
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

    protected static java.lang.Object w(com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, java.lang.String str, java.lang.Object[] objArr) {
        return new com.google.android.gms.internal.play_billing.C1539k2(interfaceC1494b2, str, objArr);
    }

    protected static void z(java.lang.Class cls, com.google.android.gms.internal.play_billing.F1 f12) {
        f12.y();
        zzb.put(cls, f12);
    }

    final void A(int i9) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | com.google.protobuf.Reader.READ_DONE;
    }

    final boolean B() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1494b2
    public final void a(com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1) {
        com.google.android.gms.internal.play_billing.C1529i2.a().b(getClass()).h(this, com.google.android.gms.internal.play_billing.C1576s1.K(abstractC1572r1));
    }

    @Override // com.google.android.gms.internal.play_billing.W0
    final int c(com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        if (B()) {
            int d9 = interfaceC1544l2.d(this);
            if (d9 >= 0) {
                return d9;
            }
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + d9);
        }
        int i9 = this.zzd & com.google.protobuf.Reader.READ_DONE;
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        int d10 = interfaceC1544l2.d(this);
        if (d10 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d10;
            return d10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + d10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1499c2
    public final /* synthetic */ com.google.android.gms.internal.play_billing.InterfaceC1494b2 d() {
        return (com.google.android.gms.internal.play_billing.F1) i(6, null, null);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return com.google.android.gms.internal.play_billing.C1529i2.a().b(getClass()).g(this, (com.google.android.gms.internal.play_billing.F1) obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1494b2
    public final int h() {
        if (B()) {
            int k9 = k(null);
            if (k9 >= 0) {
                return k9;
            }
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + k9);
        }
        int i9 = this.zzd & com.google.protobuf.Reader.READ_DONE;
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        int k10 = k(null);
        if (k10 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | k10;
            return k10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + k10);
    }

    public final int hashCode() {
        if (B()) {
            return m();
        }
        int i9 = this.zza;
        if (i9 != 0) {
            return i9;
        }
        int m9 = m();
        this.zza = m9;
        return m9;
    }

    protected abstract java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2);

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1494b2
    public final /* synthetic */ com.google.android.gms.internal.play_billing.InterfaceC1489a2 j() {
        return (com.google.android.gms.internal.play_billing.D1) i(5, null, null);
    }

    final int m() {
        return com.google.android.gms.internal.play_billing.C1529i2.a().b(getClass()).c(this);
    }

    public final boolean n() {
        return g(this, true);
    }

    protected final com.google.android.gms.internal.play_billing.D1 o() {
        return (com.google.android.gms.internal.play_billing.D1) i(5, null, null);
    }

    public final com.google.android.gms.internal.play_billing.D1 p() {
        com.google.android.gms.internal.play_billing.D1 d12 = (com.google.android.gms.internal.play_billing.D1) i(5, null, null);
        d12.f(this);
        return d12;
    }

    final com.google.android.gms.internal.play_billing.F1 r() {
        return (com.google.android.gms.internal.play_billing.F1) i(4, null, null);
    }

    public final java.lang.String toString() {
        return com.google.android.gms.internal.play_billing.AbstractC1504d2.a(this, super.toString());
    }

    protected final void x() {
        com.google.android.gms.internal.play_billing.C1529i2.a().b(getClass()).e(this);
        y();
    }

    final void y() {
        this.zzd &= com.google.protobuf.Reader.READ_DONE;
    }
}
