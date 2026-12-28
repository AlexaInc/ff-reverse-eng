package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.o1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1558o1 extends com.google.android.gms.internal.play_billing.AbstractC1572r1 {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f18621e;

    /* renamed from: f, reason: collision with root package name */
    private final int f18622f;

    /* renamed from: g, reason: collision with root package name */
    private int f18623g;

    C1558o1(byte[] bArr, int i9, int i10) {
        super(null);
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", java.lang.Integer.valueOf(length), 0, java.lang.Integer.valueOf(i10)));
        }
        this.f18621e = bArr;
        this.f18623g = 0;
        this.f18622f = i10;
    }

    public final void A(byte[] bArr, int i9, int i10) {
        try {
            java.lang.System.arraycopy(bArr, 0, this.f18621e, this.f18623g, i10);
            this.f18623g += i10;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.play_billing.C1563p1(this.f18623g, this.f18622f, i10, e9);
        }
    }

    public final void B(com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1) {
        w(abstractC1538k1.d());
        abstractC1538k1.g(this);
    }

    public final void C(java.lang.String str) {
        int i9 = this.f18623g;
        try {
            int c9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(str.length() * 3);
            int c10 = com.google.android.gms.internal.play_billing.AbstractC1572r1.c(str.length());
            if (c10 != c9) {
                w(com.google.android.gms.internal.play_billing.B2.c(str));
                byte[] bArr = this.f18621e;
                int i10 = this.f18623g;
                this.f18623g = com.google.android.gms.internal.play_billing.B2.b(str, bArr, i10, this.f18622f - i10);
                return;
            }
            int i11 = i9 + c10;
            this.f18623g = i11;
            int b9 = com.google.android.gms.internal.play_billing.B2.b(str, this.f18621e, i11, this.f18622f - i11);
            this.f18623g = i9;
            w((b9 - i9) - c10);
            this.f18623g = b9;
        } catch (com.google.android.gms.internal.play_billing.A2 e9) {
            this.f18623g = i9;
            f(str, e9);
        } catch (java.lang.IndexOutOfBoundsException e10) {
            throw new com.google.android.gms.internal.play_billing.C1563p1(e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final int h() {
        return this.f18622f - this.f18623g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void i(byte b9) {
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i9 = this.f18623g;
        try {
            int i10 = i9 + 1;
            try {
                this.f18621e[i9] = b9;
                this.f18623g = i10;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                indexOutOfBoundsException = e9;
                i9 = i10;
                throw new com.google.android.gms.internal.play_billing.C1563p1(i9, this.f18622f, 1, indexOutOfBoundsException);
            }
        } catch (java.lang.IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void j(int i9, boolean z9) {
        w(i9 << 3);
        i(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void k(int i9, com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1) {
        w((i9 << 3) | 2);
        B(abstractC1538k1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void l(int i9, int i10) {
        w((i9 << 3) | 5);
        m(i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void m(int i9) {
        int i10 = this.f18623g;
        try {
            byte[] bArr = this.f18621e;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) (i9 >> 8);
            bArr[i10 + 2] = (byte) (i9 >> 16);
            bArr[i10 + 3] = (byte) (i9 >> 24);
            this.f18623g = i10 + 4;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.play_billing.C1563p1(i10, this.f18622f, 4, e9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void n(int i9, long j9) {
        w((i9 << 3) | 1);
        o(j9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void o(long j9) {
        int i9 = this.f18623g;
        try {
            byte[] bArr = this.f18621e;
            bArr[i9] = (byte) j9;
            bArr[i9 + 1] = (byte) (j9 >> 8);
            bArr[i9 + 2] = (byte) (j9 >> 16);
            bArr[i9 + 3] = (byte) (j9 >> 24);
            bArr[i9 + 4] = (byte) (j9 >> 32);
            bArr[i9 + 5] = (byte) (j9 >> 40);
            bArr[i9 + 6] = (byte) (j9 >> 48);
            bArr[i9 + 7] = (byte) (j9 >> 56);
            this.f18623g = i9 + 8;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.play_billing.C1563p1(i9, this.f18622f, 8, e9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void p(int i9, int i10) {
        w(i9 << 3);
        q(i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void q(int i9) {
        if (i9 >= 0) {
            w(i9);
        } else {
            y(i9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void r(byte[] bArr, int i9, int i10) {
        A(bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    final void s(int i9, com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        w((i9 << 3) | 2);
        w(((com.google.android.gms.internal.play_billing.W0) interfaceC1494b2).c(interfaceC1544l2));
        interfaceC1544l2.h(interfaceC1494b2, this.f18651a);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void t(int i9, java.lang.String str) {
        w((i9 << 3) | 2);
        C(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void u(int i9, int i10) {
        w((i9 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void v(int i9, int i10) {
        w(i9 << 3);
        w(i10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void w(int i9) {
        int i10;
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f18623g;
        while ((i9 & (-128)) != 0) {
            try {
                i10 = i11 + 1;
                try {
                    this.f18621e[i11] = (byte) (i9 | 128);
                    i9 >>>= 7;
                    i11 = i10;
                } catch (java.lang.IndexOutOfBoundsException e9) {
                    indexOutOfBoundsException = e9;
                    i11 = i10;
                    throw new com.google.android.gms.internal.play_billing.C1563p1(i11, this.f18622f, 1, indexOutOfBoundsException);
                }
            } catch (java.lang.IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                throw new com.google.android.gms.internal.play_billing.C1563p1(i11, this.f18622f, 1, indexOutOfBoundsException);
            }
        }
        i10 = i11 + 1;
        this.f18621e[i11] = (byte) i9;
        this.f18623g = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void x(int i9, long j9) {
        w(i9 << 3);
        y(j9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1572r1
    public final void y(long j9) {
        boolean z9;
        int i9;
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f18623g;
        z9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.f18649c;
        if (!z9 || this.f18622f - i10 < 10) {
            int i11 = i10;
            while ((j9 & (-128)) != 0) {
                try {
                    int i12 = i11 + 1;
                    try {
                        this.f18621e[i11] = (byte) (((int) j9) | 128);
                        j9 >>>= 7;
                        i11 = i12;
                    } catch (java.lang.IndexOutOfBoundsException e9) {
                        indexOutOfBoundsException = e9;
                        i11 = i12;
                        throw new com.google.android.gms.internal.play_billing.C1563p1(i11, this.f18622f, 1, indexOutOfBoundsException);
                    }
                } catch (java.lang.IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                }
            }
            i9 = i11 + 1;
            try {
                this.f18621e[i11] = (byte) j9;
            } catch (java.lang.IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                i11 = i9;
                throw new com.google.android.gms.internal.play_billing.C1563p1(i11, this.f18622f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j9 & (-128)) != 0) {
                com.google.android.gms.internal.play_billing.AbstractC1601y2.s(this.f18621e, i10, (byte) (((int) j9) | 128));
                j9 >>>= 7;
                i10++;
            }
            i9 = i10 + 1;
            com.google.android.gms.internal.play_billing.AbstractC1601y2.s(this.f18621e, i10, (byte) j9);
        }
        this.f18623g = i9;
    }
}
