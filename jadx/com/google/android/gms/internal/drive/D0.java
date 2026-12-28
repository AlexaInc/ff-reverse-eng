package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class D0 extends AbstractC0871o0 {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f13735b = Logger.getLogger(D0.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f13736c = a2.r();

    /* renamed from: a, reason: collision with root package name */
    F0 f13737a;

    static class a extends D0 {

        /* renamed from: d, reason: collision with root package name */
        private final byte[] f13738d;

        /* renamed from: e, reason: collision with root package name */
        private final int f13739e;

        /* renamed from: f, reason: collision with root package name */
        private final int f13740f;

        /* renamed from: g, reason: collision with root package name */
        private int f13741g;

        a(byte[] bArr, int i5, int i6) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i6) | i6) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i6)));
            }
            this.f13738d = bArr;
            this.f13739e = 0;
            this.f13741g = 0;
            this.f13740f = i6;
        }

        private final void B0(byte[] bArr, int i5, int i6) {
            try {
                System.arraycopy(bArr, i5, this.f13738d, this.f13741g, i6);
                this.f13741g += i6;
            } catch (IndexOutOfBoundsException e5) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), Integer.valueOf(i6)), e5);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void F(int i5, int i6) {
            z0((i5 << 3) | i6);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void H(int i5, AbstractC0874p0 abstractC0874p0) {
            F(1, 3);
            a0(2, i5);
            h(3, abstractC0874p0);
            F(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void I(int i5, boolean z5) {
            F(i5, 0);
            P(z5 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void J(InterfaceC0878q1 interfaceC0878q1) {
            z0(interfaceC0878q1.c());
            interfaceC0878q1.b(this);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void P(byte b5) {
            try {
                byte[] bArr = this.f13738d;
                int i5 = this.f13741g;
                this.f13741g = i5 + 1;
                bArr[i5] = b5;
            } catch (IndexOutOfBoundsException e5) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), 1), e5);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void Q(int i5, int i6) {
            F(i5, 0);
            y0(i6);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void R(int i5, long j5) {
            F(i5, 1);
            r0(j5);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final int T() {
            return this.f13740f - this.f13741g;
        }

        @Override // com.google.android.gms.internal.drive.AbstractC0871o0
        public final void a(byte[] bArr, int i5, int i6) {
            B0(bArr, i5, i6);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void a0(int i5, int i6) {
            F(i5, 0);
            z0(i6);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void e0(int i5, int i6) {
            F(i5, 5);
            n(i6);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void g(int i5, long j5) {
            F(i5, 0);
            n0(j5);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void h(int i5, AbstractC0874p0 abstractC0874p0) {
            F(i5, 2);
            l(abstractC0874p0);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void i(int i5, InterfaceC0878q1 interfaceC0878q1) {
            F(1, 3);
            a0(2, i5);
            F(3, 2);
            J(interfaceC0878q1);
            F(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.D0
        final void j(int i5, InterfaceC0878q1 interfaceC0878q1, C1 c12) {
            F(i5, 2);
            AbstractC0856j0 abstractC0856j0 = (AbstractC0856j0) interfaceC0878q1;
            int f5 = abstractC0856j0.f();
            if (f5 == -1) {
                f5 = c12.a(abstractC0856j0);
                abstractC0856j0.g(f5);
            }
            z0(f5);
            c12.b(interfaceC0878q1, this.f13737a);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void k(int i5, String str) {
            F(i5, 2);
            o0(str);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void l(AbstractC0874p0 abstractC0874p0) {
            z0(abstractC0874p0.size());
            abstractC0874p0.f(this);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void n(int i5) {
            try {
                byte[] bArr = this.f13738d;
                int i6 = this.f13741g;
                int i7 = i6 + 1;
                this.f13741g = i7;
                bArr[i6] = (byte) i5;
                int i8 = i6 + 2;
                this.f13741g = i8;
                bArr[i7] = (byte) (i5 >> 8);
                int i9 = i6 + 3;
                this.f13741g = i9;
                bArr[i8] = (byte) (i5 >> 16);
                this.f13741g = i6 + 4;
                bArr[i9] = (byte) (i5 >>> 24);
            } catch (IndexOutOfBoundsException e5) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), 1), e5);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void n0(long j5) {
            if (D0.f13736c && T() >= 10) {
                while ((j5 & (-128)) != 0) {
                    byte[] bArr = this.f13738d;
                    int i5 = this.f13741g;
                    this.f13741g = i5 + 1;
                    a2.i(bArr, i5, (byte) ((((int) j5) & 127) | 128));
                    j5 >>>= 7;
                }
                byte[] bArr2 = this.f13738d;
                int i6 = this.f13741g;
                this.f13741g = 1 + i6;
                a2.i(bArr2, i6, (byte) j5);
                return;
            }
            while ((j5 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f13738d;
                    int i7 = this.f13741g;
                    this.f13741g = i7 + 1;
                    bArr3[i7] = (byte) ((((int) j5) & 127) | 128);
                    j5 >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), 1), e5);
                }
            }
            byte[] bArr4 = this.f13738d;
            int i8 = this.f13741g;
            this.f13741g = i8 + 1;
            bArr4[i8] = (byte) j5;
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void o0(String str) {
            int i5 = this.f13741g;
            try {
                int q5 = D0.q(str.length() * 3);
                int q6 = D0.q(str.length());
                if (q6 != q5) {
                    z0(c2.a(str));
                    this.f13741g = c2.b(str, this.f13738d, this.f13741g, T());
                    return;
                }
                int i6 = i5 + q6;
                this.f13741g = i6;
                int b5 = c2.b(str, this.f13738d, i6, T());
                this.f13741g = i5;
                z0((b5 - i5) - q6);
                this.f13741g = b5;
            } catch (f2 e5) {
                this.f13741g = i5;
                m(str, e5);
            } catch (IndexOutOfBoundsException e6) {
                throw new b(e6);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void r0(long j5) {
            try {
                byte[] bArr = this.f13738d;
                int i5 = this.f13741g;
                int i6 = i5 + 1;
                this.f13741g = i6;
                bArr[i5] = (byte) j5;
                int i7 = i5 + 2;
                this.f13741g = i7;
                bArr[i6] = (byte) (j5 >> 8);
                int i8 = i5 + 3;
                this.f13741g = i8;
                bArr[i7] = (byte) (j5 >> 16);
                int i9 = i5 + 4;
                this.f13741g = i9;
                bArr[i8] = (byte) (j5 >> 24);
                int i10 = i5 + 5;
                this.f13741g = i10;
                bArr[i9] = (byte) (j5 >> 32);
                int i11 = i5 + 6;
                this.f13741g = i11;
                bArr[i10] = (byte) (j5 >> 40);
                int i12 = i5 + 7;
                this.f13741g = i12;
                bArr[i11] = (byte) (j5 >> 48);
                this.f13741g = i5 + 8;
                bArr[i12] = (byte) (j5 >> 56);
            } catch (IndexOutOfBoundsException e5) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), 1), e5);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void y0(int i5) {
            if (i5 >= 0) {
                z0(i5);
            } else {
                n0(i5);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void z0(int i5) {
            if (!D0.f13736c || AbstractC0868n0.a() || T() < 5) {
                while ((i5 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f13738d;
                        int i6 = this.f13741g;
                        this.f13741g = i6 + 1;
                        bArr[i6] = (byte) ((i5 & 127) | 128);
                        i5 >>>= 7;
                    } catch (IndexOutOfBoundsException e5) {
                        throw new b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13741g), Integer.valueOf(this.f13740f), 1), e5);
                    }
                }
                byte[] bArr2 = this.f13738d;
                int i7 = this.f13741g;
                this.f13741g = i7 + 1;
                bArr2[i7] = (byte) i5;
                return;
            }
            if ((i5 & (-128)) == 0) {
                byte[] bArr3 = this.f13738d;
                int i8 = this.f13741g;
                this.f13741g = 1 + i8;
                a2.i(bArr3, i8, (byte) i5);
                return;
            }
            byte[] bArr4 = this.f13738d;
            int i9 = this.f13741g;
            this.f13741g = i9 + 1;
            a2.i(bArr4, i9, (byte) (i5 | 128));
            int i10 = i5 >>> 7;
            if ((i10 & (-128)) == 0) {
                byte[] bArr5 = this.f13738d;
                int i11 = this.f13741g;
                this.f13741g = 1 + i11;
                a2.i(bArr5, i11, (byte) i10);
                return;
            }
            byte[] bArr6 = this.f13738d;
            int i12 = this.f13741g;
            this.f13741g = i12 + 1;
            a2.i(bArr6, i12, (byte) (i10 | 128));
            int i13 = i5 >>> 14;
            if ((i13 & (-128)) == 0) {
                byte[] bArr7 = this.f13738d;
                int i14 = this.f13741g;
                this.f13741g = 1 + i14;
                a2.i(bArr7, i14, (byte) i13);
                return;
            }
            byte[] bArr8 = this.f13738d;
            int i15 = this.f13741g;
            this.f13741g = i15 + 1;
            a2.i(bArr8, i15, (byte) (i13 | 128));
            int i16 = i5 >>> 21;
            if ((i16 & (-128)) == 0) {
                byte[] bArr9 = this.f13738d;
                int i17 = this.f13741g;
                this.f13741g = 1 + i17;
                a2.i(bArr9, i17, (byte) i16);
                return;
            }
            byte[] bArr10 = this.f13738d;
            int i18 = this.f13741g;
            this.f13741g = i18 + 1;
            a2.i(bArr10, i18, (byte) (i16 | 128));
            byte[] bArr11 = this.f13738d;
            int i19 = this.f13741g;
            this.f13741g = 1 + i19;
            a2.i(bArr11, i19, (byte) (i5 >>> 28));
        }
    }

    public static class b extends IOException {
        b(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        b(java.lang.String r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                if (r0 == 0) goto L11
                java.lang.String r3 = r1.concat(r3)
                goto L16
            L11:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L16:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.D0.b.<init>(java.lang.String, java.lang.Throwable):void");
        }
    }

    private D0() {
    }

    public static int A(int i5, float f5) {
        return o(i5) + 4;
    }

    static int B(int i5, InterfaceC0878q1 interfaceC0878q1, C1 c12) {
        return o(i5) + b(interfaceC0878q1, c12);
    }

    public static int C(int i5, String str) {
        return o(i5) + p0(str);
    }

    public static int D(AbstractC0874p0 abstractC0874p0) {
        int size = abstractC0874p0.size();
        return q(size) + size;
    }

    public static D0 E(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int K(int i5, AbstractC0874p0 abstractC0874p0) {
        int o5 = o(i5);
        int size = abstractC0874p0.size();
        return o5 + q(size) + size;
    }

    static int L(int i5, InterfaceC0878q1 interfaceC0878q1, C1 c12) {
        int o5 = o(i5) << 1;
        AbstractC0856j0 abstractC0856j0 = (AbstractC0856j0) interfaceC0878q1;
        int f5 = abstractC0856j0.f();
        if (f5 == -1) {
            f5 = c12.a(abstractC0856j0);
            abstractC0856j0.g(f5);
        }
        return o5 + f5;
    }

    public static int M(int i5, boolean z5) {
        return o(i5) + 1;
    }

    public static int N(InterfaceC0878q1 interfaceC0878q1) {
        int c5 = interfaceC0878q1.c();
        return q(c5) + c5;
    }

    public static int O(byte[] bArr) {
        int length = bArr.length;
        return q(length) + length;
    }

    public static int W(int i5, long j5) {
        return o(i5) + t0(j5);
    }

    public static int X(int i5, AbstractC0874p0 abstractC0874p0) {
        return (o(1) << 1) + h0(2, i5) + K(3, abstractC0874p0);
    }

    public static int Y(InterfaceC0878q1 interfaceC0878q1) {
        return interfaceC0878q1.c();
    }

    public static int Z(boolean z5) {
        return 1;
    }

    static int b(InterfaceC0878q1 interfaceC0878q1, C1 c12) {
        AbstractC0856j0 abstractC0856j0 = (AbstractC0856j0) interfaceC0878q1;
        int f5 = abstractC0856j0.f();
        if (f5 == -1) {
            f5 = c12.a(abstractC0856j0);
            abstractC0856j0.g(f5);
        }
        return q(f5) + f5;
    }

    public static int b0(int i5, long j5) {
        return o(i5) + t0(j5);
    }

    public static int d0(int i5, long j5) {
        return o(i5) + t0(x0(j5));
    }

    public static int f0(int i5, int i6) {
        return o(i5) + p(i6);
    }

    public static int g0(int i5, long j5) {
        return o(i5) + 8;
    }

    public static int h0(int i5, int i6) {
        return o(i5) + q(i6);
    }

    public static int i0(int i5, long j5) {
        return o(i5) + 8;
    }

    public static int j0(int i5, int i6) {
        return o(i5) + q(v(i6));
    }

    public static int k0(int i5, int i6) {
        return o(i5) + 4;
    }

    public static int l0(int i5, int i6) {
        return o(i5) + 4;
    }

    public static int m0(int i5, int i6) {
        return o(i5) + p(i6);
    }

    public static int o(int i5) {
        return q(i5 << 3);
    }

    public static int p(int i5) {
        if (i5 >= 0) {
            return q(i5);
        }
        return 10;
    }

    public static int p0(String str) {
        int length;
        try {
            length = c2.a(str);
        } catch (f2 unused) {
            length = str.getBytes(U0.f13911a).length;
        }
        return q(length) + length;
    }

    public static int q(int i5) {
        if ((i5 & (-128)) == 0) {
            return 1;
        }
        if ((i5 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i5) == 0) {
            return 3;
        }
        return (i5 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int r(int i5) {
        return q(v(i5));
    }

    public static int s(int i5) {
        return 4;
    }

    public static int s0(long j5) {
        return t0(j5);
    }

    public static int t(int i5) {
        return 4;
    }

    public static int t0(long j5) {
        int i5;
        if (((-128) & j5) == 0) {
            return 1;
        }
        if (j5 < 0) {
            return 10;
        }
        if (((-34359738368L) & j5) != 0) {
            j5 >>>= 28;
            i5 = 6;
        } else {
            i5 = 2;
        }
        if (((-2097152) & j5) != 0) {
            i5 += 2;
            j5 >>>= 14;
        }
        return (j5 & (-16384)) != 0 ? i5 + 1 : i5;
    }

    public static int u(int i5) {
        return p(i5);
    }

    public static int u0(long j5) {
        return t0(x0(j5));
    }

    private static int v(int i5) {
        return (i5 >> 31) ^ (i5 << 1);
    }

    public static int v0(long j5) {
        return 8;
    }

    public static int w(int i5) {
        return q(i5);
    }

    public static int w0(long j5) {
        return 8;
    }

    public static int x(double d5) {
        return 8;
    }

    private static long x0(long j5) {
        return (j5 >> 63) ^ (j5 << 1);
    }

    public static int y(float f5) {
        return 4;
    }

    public static int z(int i5, double d5) {
        return o(i5) + 8;
    }

    public final void A0(int i5) {
        z0(v(i5));
    }

    public abstract void F(int i5, int i6);

    public final void G(int i5, long j5) {
        g(i5, x0(j5));
    }

    public abstract void H(int i5, AbstractC0874p0 abstractC0874p0);

    public abstract void I(int i5, boolean z5);

    public abstract void J(InterfaceC0878q1 interfaceC0878q1);

    public abstract void P(byte b5);

    public abstract void Q(int i5, int i6);

    public abstract void R(int i5, long j5);

    public final void S(boolean z5) {
        P(z5 ? (byte) 1 : (byte) 0);
    }

    public abstract int T();

    public final void U() {
        if (T() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void a0(int i5, int i6);

    public final void c(double d5) {
        r0(Double.doubleToRawLongBits(d5));
    }

    public final void c0(int i5, int i6) {
        a0(i5, v(i6));
    }

    public final void d(float f5) {
        n(Float.floatToRawIntBits(f5));
    }

    public final void e(int i5, double d5) {
        R(i5, Double.doubleToRawLongBits(d5));
    }

    public abstract void e0(int i5, int i6);

    public final void f(int i5, float f5) {
        e0(i5, Float.floatToRawIntBits(f5));
    }

    public abstract void g(int i5, long j5);

    public abstract void h(int i5, AbstractC0874p0 abstractC0874p0);

    public abstract void i(int i5, InterfaceC0878q1 interfaceC0878q1);

    abstract void j(int i5, InterfaceC0878q1 interfaceC0878q1, C1 c12);

    public abstract void k(int i5, String str);

    public abstract void l(AbstractC0874p0 abstractC0874p0);

    final void m(String str, f2 f2Var) {
        f13735b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) f2Var);
        byte[] bytes = str.getBytes(U0.f13911a);
        try {
            z0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (b e5) {
            throw e5;
        } catch (IndexOutOfBoundsException e6) {
            throw new b(e6);
        }
    }

    public abstract void n(int i5);

    public abstract void n0(long j5);

    public abstract void o0(String str);

    public final void q0(long j5) {
        n0(x0(j5));
    }

    public abstract void r0(long j5);

    public abstract void y0(int i5);

    public abstract void z0(int i5);
}
