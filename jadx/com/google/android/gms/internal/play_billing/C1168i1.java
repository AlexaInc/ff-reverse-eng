package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C1168i1 extends AbstractC1163h1 {

    /* renamed from: c, reason: collision with root package name */
    protected final byte[] f15494c;

    C1168i1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f15494c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    public byte b(int i5) {
        return this.f15494c[i5];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    byte c(int i5) {
        return this.f15494c[i5];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    public int d() {
        return this.f15494c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    protected final int e(int i5, int i6, int i7) {
        return L1.b(i5, this.f15494c, 0, i7);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1178k1) || d() != ((AbstractC1178k1) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof C1168i1)) {
            return obj.equals(this);
        }
        C1168i1 c1168i1 = (C1168i1) obj;
        int j5 = j();
        int j6 = c1168i1.j();
        if (j5 != 0 && j6 != 0 && j5 != j6) {
            return false;
        }
        int d5 = d();
        if (d5 > c1168i1.d()) {
            throw new IllegalArgumentException("Length too large: " + d5 + d());
        }
        if (d5 > c1168i1.d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + d5 + ", " + c1168i1.d());
        }
        byte[] bArr = this.f15494c;
        byte[] bArr2 = c1168i1.f15494c;
        c1168i1.l();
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    public final AbstractC1178k1 f(int i5, int i6) {
        int h5 = AbstractC1178k1.h(0, i6, d());
        return h5 == 0 ? AbstractC1178k1.f15514b : new C1153f1(this.f15494c, 0, h5);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1178k1
    final void g(AbstractC1133b1 abstractC1133b1) {
        ((C1198o1) abstractC1133b1).A(this.f15494c, 0, d());
    }

    protected int l() {
        return 0;
    }
}
