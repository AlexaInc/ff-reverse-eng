package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
class C4 extends com.google.android.gms.internal.measurement.B4 {

    /* renamed from: c, reason: collision with root package name */
    protected final byte[] f17329c;

    C4(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f17329c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public byte b(int i9) {
        return this.f17329c[i9];
    }

    @Override // com.google.android.gms.internal.measurement.E4
    byte c(int i9) {
        return this.f17329c[i9];
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public int d() {
        return this.f17329c.length;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    protected final int e(int i9, int i10, int i11) {
        return com.google.android.gms.internal.measurement.AbstractC1325g5.b(i9, this.f17329c, 0, i11);
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.E4) || d() != ((com.google.android.gms.internal.measurement.E4) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.C4)) {
            return obj.equals(this);
        }
        com.google.android.gms.internal.measurement.C4 c42 = (com.google.android.gms.internal.measurement.C4) obj;
        int j9 = j();
        int j10 = c42.j();
        if (j9 != 0 && j10 != 0 && j9 != j10) {
            return false;
        }
        int d9 = d();
        if (d9 > c42.d()) {
            throw new java.lang.IllegalArgumentException("Length too large: " + d9 + d());
        }
        if (d9 > c42.d()) {
            throw new java.lang.IllegalArgumentException("Ran off end of other: 0, " + d9 + ", " + c42.d());
        }
        byte[] bArr = this.f17329c;
        byte[] bArr2 = c42.f17329c;
        c42.l();
        int i9 = 0;
        int i10 = 0;
        while (i9 < d9) {
            if (bArr[i9] != bArr2[i10]) {
                return false;
            }
            i9++;
            i10++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.E4
    public final com.google.android.gms.internal.measurement.E4 f(int i9, int i10) {
        int h9 = com.google.android.gms.internal.measurement.E4.h(0, i10, d());
        return h9 == 0 ? com.google.android.gms.internal.measurement.E4.f17340b : new com.google.android.gms.internal.measurement.C1475y4(this.f17329c, 0, h9);
    }

    @Override // com.google.android.gms.internal.measurement.E4
    final void g(com.google.android.gms.internal.measurement.AbstractC1451v4 abstractC1451v4) {
        ((com.google.android.gms.internal.measurement.I4) abstractC1451v4).A(this.f17329c, 0, d());
    }

    protected int l() {
        return 0;
    }
}
