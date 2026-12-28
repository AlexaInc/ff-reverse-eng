package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I4 extends L4 {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f14301e;

    /* renamed from: f, reason: collision with root package name */
    private final int f14302f;

    /* renamed from: g, reason: collision with root package name */
    private int f14303g;

    I4(byte[] bArr, int i5, int i6) {
        super(null);
        int length = bArr.length;
        if (((length - i6) | i6) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i6)));
        }
        this.f14301e = bArr;
        this.f14303g = 0;
        this.f14302f = i6;
    }

    public final void A(byte[] bArr, int i5, int i6) {
        try {
            System.arraycopy(bArr, 0, this.f14301e, this.f14303g, i6);
            this.f14303g += i6;
        } catch (IndexOutOfBoundsException e5) {
            throw new J4(this.f14303g, this.f14302f, i6, e5);
        }
    }

    public final void B(String str) {
        int i5 = this.f14303g;
        try {
            int z5 = L4.z(str.length() * 3);
            int z6 = L4.z(str.length());
            if (z6 != z5) {
                t(Y5.c(str));
                byte[] bArr = this.f14301e;
                int i6 = this.f14303g;
                this.f14303g = Y5.b(str, bArr, i6, this.f14302f - i6);
                return;
            }
            int i7 = i5 + z6;
            this.f14303g = i7;
            int b5 = Y5.b(str, this.f14301e, i7, this.f14302f - i7);
            this.f14303g = i5;
            t((b5 - i5) - z6);
            this.f14303g = b5;
        } catch (X5 e5) {
            this.f14303g = i5;
            c(str, e5);
        } catch (IndexOutOfBoundsException e6) {
            throw new J4(e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final int e() {
        return this.f14302f - this.f14303g;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void f(byte b5) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i5 = this.f14303g;
        try {
            int i6 = i5 + 1;
            try {
                this.f14301e[i5] = b5;
                this.f14303g = i6;
            } catch (IndexOutOfBoundsException e5) {
                indexOutOfBoundsException = e5;
                i5 = i6;
                throw new J4(i5, this.f14302f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e6) {
            indexOutOfBoundsException = e6;
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void g(int i5, boolean z5) {
        t(i5 << 3);
        f(z5 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void h(int i5, E4 e42) {
        t((i5 << 3) | 2);
        t(e42.d());
        e42.g(this);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void i(int i5, int i6) {
        t((i5 << 3) | 5);
        j(i6);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void j(int i5) {
        int i6 = this.f14303g;
        try {
            byte[] bArr = this.f14301e;
            bArr[i6] = (byte) i5;
            bArr[i6 + 1] = (byte) (i5 >> 8);
            bArr[i6 + 2] = (byte) (i5 >> 16);
            bArr[i6 + 3] = (byte) (i5 >> 24);
            this.f14303g = i6 + 4;
        } catch (IndexOutOfBoundsException e5) {
            throw new J4(i6, this.f14302f, 4, e5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void k(int i5, long j5) {
        t((i5 << 3) | 1);
        l(j5);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void l(long j5) {
        int i5 = this.f14303g;
        try {
            byte[] bArr = this.f14301e;
            bArr[i5] = (byte) j5;
            bArr[i5 + 1] = (byte) (j5 >> 8);
            bArr[i5 + 2] = (byte) (j5 >> 16);
            bArr[i5 + 3] = (byte) (j5 >> 24);
            bArr[i5 + 4] = (byte) (j5 >> 32);
            bArr[i5 + 5] = (byte) (j5 >> 40);
            bArr[i5 + 6] = (byte) (j5 >> 48);
            bArr[i5 + 7] = (byte) (j5 >> 56);
            this.f14303g = i5 + 8;
        } catch (IndexOutOfBoundsException e5) {
            throw new J4(i5, this.f14302f, 8, e5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void m(int i5, int i6) {
        t(i5 << 3);
        n(i6);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void n(int i5) {
        if (i5 >= 0) {
            t(i5);
        } else {
            v(i5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void o(byte[] bArr, int i5, int i6) {
        A(bArr, 0, i6);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    final void p(int i5, InterfaceC1108x5 interfaceC1108x5, I5 i52) {
        t((i5 << 3) | 2);
        t(((AbstractC1052q4) interfaceC1108x5).e(i52));
        i52.i(interfaceC1108x5, this.f14320a);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void q(int i5, String str) {
        t((i5 << 3) | 2);
        B(str);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void r(int i5, int i6) {
        t((i5 << 3) | i6);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void s(int i5, int i6) {
        t(i5 << 3);
        t(i6);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void t(int i5) {
        int i6;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i7 = this.f14303g;
        while ((i5 & (-128)) != 0) {
            try {
                i6 = i7 + 1;
                try {
                    this.f14301e[i7] = (byte) (i5 | 128);
                    i5 >>>= 7;
                    i7 = i6;
                } catch (IndexOutOfBoundsException e5) {
                    indexOutOfBoundsException = e5;
                    i7 = i6;
                    throw new J4(i7, this.f14302f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e6) {
                indexOutOfBoundsException = e6;
                throw new J4(i7, this.f14302f, 1, indexOutOfBoundsException);
            }
        }
        i6 = i7 + 1;
        this.f14301e[i7] = (byte) i5;
        this.f14303g = i6;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void u(int i5, long j5) {
        t(i5 << 3);
        v(j5);
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final void v(long j5) {
        boolean z5;
        int i5;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i6 = this.f14303g;
        z5 = L4.f14318c;
        if (!z5 || this.f14302f - i6 < 10) {
            int i7 = i6;
            while ((j5 & (-128)) != 0) {
                try {
                    int i8 = i7 + 1;
                    try {
                        this.f14301e[i7] = (byte) (((int) j5) | 128);
                        j5 >>>= 7;
                        i7 = i8;
                    } catch (IndexOutOfBoundsException e5) {
                        indexOutOfBoundsException = e5;
                        i7 = i8;
                        throw new J4(i7, this.f14302f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e6) {
                    indexOutOfBoundsException = e6;
                }
            }
            i5 = i7 + 1;
            try {
                this.f14301e[i7] = (byte) j5;
            } catch (IndexOutOfBoundsException e7) {
                indexOutOfBoundsException = e7;
                i7 = i5;
                throw new J4(i7, this.f14302f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j5 & (-128)) != 0) {
                V5.s(this.f14301e, i6, (byte) (((int) j5) | 128));
                j5 >>>= 7;
                i6++;
            }
            i5 = i6 + 1;
            V5.s(this.f14301e, i6, (byte) j5);
        }
        this.f14303g = i5;
    }
}
