package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class W4 extends com.google.android.gms.internal.measurement.AbstractC1404p4 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.Z4 f17620a;

    /* renamed from: b, reason: collision with root package name */
    protected com.google.android.gms.internal.measurement.Z4 f17621b;

    protected W4(com.google.android.gms.internal.measurement.Z4 z42) {
        this.f17620a = z42;
        if (z42.B()) {
            throw new java.lang.IllegalArgumentException("Default instance must be immutable.");
        }
        this.f17621b = z42.o();
    }

    private static void k(java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.internal.measurement.F5.a().b(obj.getClass()).f(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1404p4
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.AbstractC1404p4 g(byte[] bArr, int i9, int i10) {
        com.google.android.gms.internal.measurement.P4 p42 = com.google.android.gms.internal.measurement.P4.f17508c;
        int i11 = com.google.android.gms.internal.measurement.F5.f17350d;
        s(bArr, 0, i10, com.google.android.gms.internal.measurement.P4.f17508c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1404p4
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.AbstractC1404p4 h(byte[] bArr, int i9, int i10, com.google.android.gms.internal.measurement.P4 p42) {
        s(bArr, 0, i10, p42);
        return this;
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.measurement.W4 clone() {
        com.google.android.gms.internal.measurement.W4 w42 = (com.google.android.gms.internal.measurement.W4) this.f17620a.E(5, null, null);
        w42.f17621b = n();
        return w42;
    }

    public final com.google.android.gms.internal.measurement.W4 q(com.google.android.gms.internal.measurement.Z4 z42) {
        if (!this.f17620a.equals(z42)) {
            if (!this.f17621b.B()) {
                w();
            }
            k(this.f17621b, z42);
        }
        return this;
    }

    public final com.google.android.gms.internal.measurement.W4 s(byte[] bArr, int i9, int i10, com.google.android.gms.internal.measurement.P4 p42) {
        if (!this.f17621b.B()) {
            w();
        }
        try {
            com.google.android.gms.internal.measurement.F5.a().b(this.f17621b.getClass()).h(this.f17621b, bArr, 0, i10, new com.google.android.gms.internal.measurement.C1435t4(p42));
            return this;
        } catch (com.google.android.gms.internal.measurement.C1343i5 e9) {
            throw e9;
        } catch (java.io.IOException e10) {
            throw new java.lang.RuntimeException("Reading from byte array should not throw IOException.", e10);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw new com.google.android.gms.internal.measurement.C1343i5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final com.google.android.gms.internal.measurement.Z4 t() {
        com.google.android.gms.internal.measurement.Z4 n9 = n();
        if (n9.i()) {
            return n9;
        }
        throw new com.google.android.gms.internal.measurement.N5(n9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1460w5
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.internal.measurement.Z4 n() {
        if (!this.f17621b.B()) {
            return this.f17621b;
        }
        this.f17621b.x();
        return this.f17621b;
    }

    protected final void v() {
        if (this.f17621b.B()) {
            return;
        }
        w();
    }

    protected void w() {
        com.google.android.gms.internal.measurement.Z4 o9 = this.f17620a.o();
        k(o9, this.f17621b);
        this.f17621b = o9;
    }
}
