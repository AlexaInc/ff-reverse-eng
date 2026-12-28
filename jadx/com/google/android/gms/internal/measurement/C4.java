package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C4 extends B4 {

    /* renamed from: c, reason: collision with root package name */
    protected final byte[] f14246c;

    C4(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f14246c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public byte b(int i5) {
        return this.f14246c[i5];
    }

    @Override // com.google.android.gms.internal.measurement.E4
    byte c(int i5) {
        return this.f14246c[i5];
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public int d() {
        return this.f14246c.length;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    protected final int e(int i5, int i6, int i7) {
        return AbstractC0965g5.b(i5, this.f14246c, 0, i7);
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E4) || d() != ((E4) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof C4)) {
            return obj.equals(this);
        }
        C4 c42 = (C4) obj;
        int j5 = j();
        int j6 = c42.j();
        if (j5 != 0 && j6 != 0 && j5 != j6) {
            return false;
        }
        int d5 = d();
        if (d5 > c42.d()) {
            throw new IllegalArgumentException("Length too large: " + d5 + d());
        }
        if (d5 > c42.d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + d5 + ", " + c42.d());
        }
        byte[] bArr = this.f14246c;
        byte[] bArr2 = c42.f14246c;
        c42.l();
        int i5 = 0;
        int i6 = 0;
        while (i5 < d5) {
            if (bArr[i5] != bArr2[i6]) {
                return false;
            }
            i5++;
            i6++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public final E4 f(int i5, int i6) {
        int h5 = E4.h(0, i6, d());
        return h5 == 0 ? E4.f14257b : new C1115y4(this.f14246c, 0, h5);
    }

    @Override // com.google.android.gms.internal.measurement.E4
    final void g(AbstractC1091v4 abstractC1091v4) {
        ((I4) abstractC1091v4).A(this.f14246c, 0, d());
    }

    protected int l() {
        return 0;
    }
}
