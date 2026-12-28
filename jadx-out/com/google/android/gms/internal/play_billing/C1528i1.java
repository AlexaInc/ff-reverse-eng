package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C1528i1 extends com.google.android.gms.internal.play_billing.AbstractC1523h1 {

    /* renamed from: c, reason: collision with root package name */
    protected final byte[] f18577c;

    C1528i1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f18577c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    public byte b(int i9) {
        return this.f18577c[i9];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    byte c(int i9) {
        return this.f18577c[i9];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    public int d() {
        return this.f18577c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    protected final int e(int i9, int i10, int i11) {
        return com.google.android.gms.internal.play_billing.L1.b(i9, this.f18577c, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.play_billing.AbstractC1538k1) || d() != ((com.google.android.gms.internal.play_billing.AbstractC1538k1) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.play_billing.C1528i1)) {
            return obj.equals(this);
        }
        com.google.android.gms.internal.play_billing.C1528i1 c1528i1 = (com.google.android.gms.internal.play_billing.C1528i1) obj;
        int j9 = j();
        int j10 = c1528i1.j();
        if (j9 != 0 && j10 != 0 && j9 != j10) {
            return false;
        }
        int d9 = d();
        if (d9 > c1528i1.d()) {
            throw new java.lang.IllegalArgumentException("Length too large: " + d9 + d());
        }
        if (d9 > c1528i1.d()) {
            throw new java.lang.IllegalArgumentException("Ran off end of other: 0, " + d9 + ", " + c1528i1.d());
        }
        byte[] bArr = this.f18577c;
        byte[] bArr2 = c1528i1.f18577c;
        c1528i1.l();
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    public final com.google.android.gms.internal.play_billing.AbstractC1538k1 f(int i9, int i10) {
        int h9 = com.google.android.gms.internal.play_billing.AbstractC1538k1.h(0, i10, d());
        return h9 == 0 ? com.google.android.gms.internal.play_billing.AbstractC1538k1.f18597b : new com.google.android.gms.internal.play_billing.C1513f1(this.f18577c, 0, h9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1538k1
    final void g(com.google.android.gms.internal.play_billing.AbstractC1493b1 abstractC1493b1) {
        ((com.google.android.gms.internal.play_billing.C1558o1) abstractC1493b1).A(this.f18577c, 0, d());
    }

    protected int l() {
        return 0;
    }
}
