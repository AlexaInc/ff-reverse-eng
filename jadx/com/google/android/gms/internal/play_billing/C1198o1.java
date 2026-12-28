package com.google.android.gms.internal.play_billing;

import java.util.Locale;

/* renamed from: com.google.android.gms.internal.play_billing.o1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1198o1 extends AbstractC1212r1 {

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f15538e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15539f;

    /* renamed from: g, reason: collision with root package name */
    private int f15540g;

    C1198o1(byte[] bArr, int i5, int i6) {
        super(null);
        int length = bArr.length;
        if (((length - i6) | i6) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i6)));
        }
        this.f15538e = bArr;
        this.f15540g = 0;
        this.f15539f = i6;
    }

    public final void A(byte[] bArr, int i5, int i6) {
        try {
            System.arraycopy(bArr, 0, this.f15538e, this.f15540g, i6);
            this.f15540g += i6;
        } catch (IndexOutOfBoundsException e5) {
            throw new C1203p1(this.f15540g, this.f15539f, i6, e5);
        }
    }

    public final void B(AbstractC1178k1 abstractC1178k1) {
        w(abstractC1178k1.d());
        abstractC1178k1.g(this);
    }

    public final void C(String str) {
        int i5 = this.f15540g;
        try {
            int c5 = AbstractC1212r1.c(str.length() * 3);
            int c6 = AbstractC1212r1.c(str.length());
            if (c6 != c5) {
                w(B2.c(str));
                byte[] bArr = this.f15538e;
                int i6 = this.f15540g;
                this.f15540g = B2.b(str, bArr, i6, this.f15539f - i6);
                return;
            }
            int i7 = i5 + c6;
            this.f15540g = i7;
            int b5 = B2.b(str, this.f15538e, i7, this.f15539f - i7);
            this.f15540g = i5;
            w((b5 - i5) - c6);
            this.f15540g = b5;
        } catch (A2 e5) {
            this.f15540g = i5;
            f(str, e5);
        } catch (IndexOutOfBoundsException e6) {
            throw new C1203p1(e6);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final int h() {
        return this.f15539f - this.f15540g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void i(byte b5) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i5 = this.f15540g;
        try {
            int i6 = i5 + 1;
            try {
                this.f15538e[i5] = b5;
                this.f15540g = i6;
            } catch (IndexOutOfBoundsException e5) {
                indexOutOfBoundsException = e5;
                i5 = i6;
                throw new C1203p1(i5, this.f15539f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e6) {
            indexOutOfBoundsException = e6;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void j(int i5, boolean z5) {
        w(i5 << 3);
        i(z5 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void k(int i5, AbstractC1178k1 abstractC1178k1) {
        w((i5 << 3) | 2);
        B(abstractC1178k1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void l(int i5, int i6) {
        w((i5 << 3) | 5);
        m(i6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void m(int i5) {
        int i6 = this.f15540g;
        try {
            byte[] bArr = this.f15538e;
            bArr[i6] = (byte) i5;
            bArr[i6 + 1] = (byte) (i5 >> 8);
            bArr[i6 + 2] = (byte) (i5 >> 16);
            bArr[i6 + 3] = (byte) (i5 >> 24);
            this.f15540g = i6 + 4;
        } catch (IndexOutOfBoundsException e5) {
            throw new C1203p1(i6, this.f15539f, 4, e5);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void n(int i5, long j5) {
        w((i5 << 3) | 1);
        o(j5);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void o(long j5) {
        int i5 = this.f15540g;
        try {
            byte[] bArr = this.f15538e;
            bArr[i5] = (byte) j5;
            bArr[i5 + 1] = (byte) (j5 >> 8);
            bArr[i5 + 2] = (byte) (j5 >> 16);
            bArr[i5 + 3] = (byte) (j5 >> 24);
            bArr[i5 + 4] = (byte) (j5 >> 32);
            bArr[i5 + 5] = (byte) (j5 >> 40);
            bArr[i5 + 6] = (byte) (j5 >> 48);
            bArr[i5 + 7] = (byte) (j5 >> 56);
            this.f15540g = i5 + 8;
        } catch (IndexOutOfBoundsException e5) {
            throw new C1203p1(i5, this.f15539f, 8, e5);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void p(int i5, int i6) {
        w(i5 << 3);
        q(i6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void q(int i5) {
        if (i5 >= 0) {
            w(i5);
        } else {
            y(i5);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void r(byte[] bArr, int i5, int i6) {
        A(bArr, 0, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    final void s(int i5, InterfaceC1134b2 interfaceC1134b2, InterfaceC1184l2 interfaceC1184l2) {
        w((i5 << 3) | 2);
        w(((W0) interfaceC1134b2).c(interfaceC1184l2));
        interfaceC1184l2.h(interfaceC1134b2, this.f15568a);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void t(int i5, String str) {
        w((i5 << 3) | 2);
        C(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void u(int i5, int i6) {
        w((i5 << 3) | i6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void v(int i5, int i6) {
        w(i5 << 3);
        w(i6);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void w(int i5) {
        int i6;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i7 = this.f15540g;
        while ((i5 & (-128)) != 0) {
            try {
                i6 = i7 + 1;
                try {
                    this.f15538e[i7] = (byte) (i5 | 128);
                    i5 >>>= 7;
                    i7 = i6;
                } catch (IndexOutOfBoundsException e5) {
                    indexOutOfBoundsException = e5;
                    i7 = i6;
                    throw new C1203p1(i7, this.f15539f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e6) {
                indexOutOfBoundsException = e6;
                throw new C1203p1(i7, this.f15539f, 1, indexOutOfBoundsException);
            }
        }
        i6 = i7 + 1;
        this.f15538e[i7] = (byte) i5;
        this.f15540g = i6;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void x(int i5, long j5) {
        w(i5 << 3);
        y(j5);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1212r1
    public final void y(long j5) {
        boolean z5;
        int i5;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i6 = this.f15540g;
        z5 = AbstractC1212r1.f15566c;
        if (!z5 || this.f15539f - i6 < 10) {
            int i7 = i6;
            while ((j5 & (-128)) != 0) {
                try {
                    int i8 = i7 + 1;
                    try {
                        this.f15538e[i7] = (byte) (((int) j5) | 128);
                        j5 >>>= 7;
                        i7 = i8;
                    } catch (IndexOutOfBoundsException e5) {
                        indexOutOfBoundsException = e5;
                        i7 = i8;
                        throw new C1203p1(i7, this.f15539f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e6) {
                    indexOutOfBoundsException = e6;
                }
            }
            i5 = i7 + 1;
            try {
                this.f15538e[i7] = (byte) j5;
            } catch (IndexOutOfBoundsException e7) {
                indexOutOfBoundsException = e7;
                i7 = i5;
                throw new C1203p1(i7, this.f15539f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j5 & (-128)) != 0) {
                AbstractC1241y2.s(this.f15538e, i6, (byte) (((int) j5) | 128));
                j5 >>>= 7;
                i6++;
            }
            i5 = i6 + 1;
            AbstractC1241y2.s(this.f15538e, i6, (byte) j5);
        }
        this.f15540g = i5;
    }
}
