package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class I4 extends com.google.android.gms.internal.measurement.L4 {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f17384e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17385f;

    /* renamed from: g, reason: collision with root package name */
    private int f17386g;

    I4(byte[] bArr, int i9, int i10) {
        super(null);
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", java.lang.Integer.valueOf(length), 0, java.lang.Integer.valueOf(i10)));
        }
        this.f17384e = bArr;
        this.f17386g = 0;
        this.f17385f = i10;
    }

    public final void A(byte[] bArr, int i9, int i10) {
        try {
            java.lang.System.arraycopy(bArr, 0, this.f17384e, this.f17386g, i10);
            this.f17386g += i10;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.measurement.J4(this.f17386g, this.f17385f, i10, e9);
        }
    }

    public final void B(java.lang.String str) {
        int i9 = this.f17386g;
        try {
            int z9 = com.google.android.gms.internal.measurement.L4.z(str.length() * 3);
            int z10 = com.google.android.gms.internal.measurement.L4.z(str.length());
            if (z10 != z9) {
                t(com.google.android.gms.internal.measurement.Y5.c(str));
                byte[] bArr = this.f17384e;
                int i10 = this.f17386g;
                this.f17386g = com.google.android.gms.internal.measurement.Y5.b(str, bArr, i10, this.f17385f - i10);
                return;
            }
            int i11 = i9 + z10;
            this.f17386g = i11;
            int b9 = com.google.android.gms.internal.measurement.Y5.b(str, this.f17384e, i11, this.f17385f - i11);
            this.f17386g = i9;
            t((b9 - i9) - z10);
            this.f17386g = b9;
        } catch (com.google.android.gms.internal.measurement.X5 e9) {
            this.f17386g = i9;
            c(str, e9);
        } catch (java.lang.IndexOutOfBoundsException e10) {
            throw new com.google.android.gms.internal.measurement.J4(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final int e() {
        return this.f17385f - this.f17386g;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void f(byte b9) {
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i9 = this.f17386g;
        try {
            int i10 = i9 + 1;
            try {
                this.f17384e[i9] = b9;
                this.f17386g = i10;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                indexOutOfBoundsException = e9;
                i9 = i10;
                throw new com.google.android.gms.internal.measurement.J4(i9, this.f17385f, 1, indexOutOfBoundsException);
            }
        } catch (java.lang.IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void g(int i9, boolean z9) {
        t(i9 << 3);
        f(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void h(int i9, com.google.android.gms.internal.measurement.E4 e42) {
        t((i9 << 3) | 2);
        t(e42.d());
        e42.g(this);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void i(int i9, int i10) {
        t((i9 << 3) | 5);
        j(i10);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void j(int i9) {
        int i10 = this.f17386g;
        try {
            byte[] bArr = this.f17384e;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) (i9 >> 8);
            bArr[i10 + 2] = (byte) (i9 >> 16);
            bArr[i10 + 3] = (byte) (i9 >> 24);
            this.f17386g = i10 + 4;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.measurement.J4(i10, this.f17385f, 4, e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void k(int i9, long j9) {
        t((i9 << 3) | 1);
        l(j9);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void l(long j9) {
        int i9 = this.f17386g;
        try {
            byte[] bArr = this.f17384e;
            bArr[i9] = (byte) j9;
            bArr[i9 + 1] = (byte) (j9 >> 8);
            bArr[i9 + 2] = (byte) (j9 >> 16);
            bArr[i9 + 3] = (byte) (j9 >> 24);
            bArr[i9 + 4] = (byte) (j9 >> 32);
            bArr[i9 + 5] = (byte) (j9 >> 40);
            bArr[i9 + 6] = (byte) (j9 >> 48);
            bArr[i9 + 7] = (byte) (j9 >> 56);
            this.f17386g = i9 + 8;
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.measurement.J4(i9, this.f17385f, 8, e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void m(int i9, int i10) {
        t(i9 << 3);
        n(i10);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void n(int i9) {
        if (i9 >= 0) {
            t(i9);
        } else {
            v(i9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void o(byte[] bArr, int i9, int i10) {
        A(bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    final void p(int i9, com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, com.google.android.gms.internal.measurement.I5 i52) {
        t((i9 << 3) | 2);
        t(((com.google.android.gms.internal.measurement.AbstractC1412q4) interfaceC1468x5).e(i52));
        i52.i(interfaceC1468x5, this.f17403a);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void q(int i9, java.lang.String str) {
        t((i9 << 3) | 2);
        B(str);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void r(int i9, int i10) {
        t((i9 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void s(int i9, int i10) {
        t(i9 << 3);
        t(i10);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void t(int i9) {
        int i10;
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f17386g;
        while ((i9 & (-128)) != 0) {
            try {
                i10 = i11 + 1;
                try {
                    this.f17384e[i11] = (byte) (i9 | 128);
                    i9 >>>= 7;
                    i11 = i10;
                } catch (java.lang.IndexOutOfBoundsException e9) {
                    indexOutOfBoundsException = e9;
                    i11 = i10;
                    throw new com.google.android.gms.internal.measurement.J4(i11, this.f17385f, 1, indexOutOfBoundsException);
                }
            } catch (java.lang.IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                throw new com.google.android.gms.internal.measurement.J4(i11, this.f17385f, 1, indexOutOfBoundsException);
            }
        }
        i10 = i11 + 1;
        this.f17384e[i11] = (byte) i9;
        this.f17386g = i10;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void u(int i9, long j9) {
        t(i9 << 3);
        v(j9);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void v(long j9) {
        boolean z9;
        int i9;
        java.lang.IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f17386g;
        z9 = com.google.android.gms.internal.measurement.L4.f17401c;
        if (!z9 || this.f17385f - i10 < 10) {
            int i11 = i10;
            while ((j9 & (-128)) != 0) {
                try {
                    int i12 = i11 + 1;
                    try {
                        this.f17384e[i11] = (byte) (((int) j9) | 128);
                        j9 >>>= 7;
                        i11 = i12;
                    } catch (java.lang.IndexOutOfBoundsException e9) {
                        indexOutOfBoundsException = e9;
                        i11 = i12;
                        throw new com.google.android.gms.internal.measurement.J4(i11, this.f17385f, 1, indexOutOfBoundsException);
                    }
                } catch (java.lang.IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                }
            }
            i9 = i11 + 1;
            try {
                this.f17384e[i11] = (byte) j9;
            } catch (java.lang.IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                i11 = i9;
                throw new com.google.android.gms.internal.measurement.J4(i11, this.f17385f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j9 & (-128)) != 0) {
                com.google.android.gms.internal.measurement.V5.s(this.f17384e, i10, (byte) (((int) j9) | 128));
                j9 >>>= 7;
                i10++;
            }
            i9 = i10 + 1;
            com.google.android.gms.internal.measurement.V5.s(this.f17384e, i10, (byte) j9);
        }
        this.f17386g = i9;
    }
}
