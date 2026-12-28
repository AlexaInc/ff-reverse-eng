package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B5 implements I5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1108x5 f14235a;

    /* renamed from: b, reason: collision with root package name */
    private final O5 f14236b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14237c = false;

    /* renamed from: d, reason: collision with root package name */
    private final Q4 f14238d;

    private B5(O5 o5, Q4 q42, InterfaceC1108x5 interfaceC1108x5) {
        this.f14236b = o5;
        this.f14238d = q42;
        this.f14235a = interfaceC1108x5;
    }

    static B5 j(O5 o5, Q4 q42, InterfaceC1108x5 interfaceC1108x5) {
        return new B5(o5, q42, interfaceC1108x5);
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean a(Object obj) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final Object b() {
        InterfaceC1108x5 interfaceC1108x5 = this.f14235a;
        return interfaceC1108x5 instanceof Z4 ? ((Z4) interfaceC1108x5).o() : interfaceC1108x5.d().n();
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final int c(Object obj) {
        int hashCode = ((Z4) obj).zzc.hashCode();
        if (!this.f14237c) {
            return hashCode;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final int d(Object obj) {
        int b5 = ((Z4) obj).zzc.b();
        if (!this.f14237c) {
            return b5;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void e(Object obj) {
        this.f14236b.a(obj);
        this.f14238d.a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void f(Object obj, Object obj2) {
        K5.u(this.f14236b, obj, obj2);
        if (this.f14237c) {
            K5.t(this.f14238d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean g(Object obj, Object obj2) {
        if (!((Z4) obj).zzc.equals(((Z4) obj2).zzc)) {
            return false;
        }
        if (!this.f14237c) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void h(Object obj, byte[] bArr, int i5, int i6, C1075t4 c1075t4) {
        Z4 z42 = (Z4) obj;
        if (z42.zzc == P5.c()) {
            z42.zzc = P5.f();
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void i(Object obj, Z5 z5) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }
}
