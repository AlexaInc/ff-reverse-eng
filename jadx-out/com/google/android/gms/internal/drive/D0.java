package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class D0 extends com.google.android.gms.internal.drive.AbstractC1231o0 {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.logging.Logger f16818b = java.util.logging.Logger.getLogger(com.google.android.gms.internal.drive.D0.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f16819c = com.google.android.gms.internal.drive.a2.r();

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.drive.F0 f16820a;

    static class a extends com.google.android.gms.internal.drive.D0 {

        /* renamed from: d, reason: collision with root package name */
        private final byte[] f16821d;

        /* renamed from: e, reason: collision with root package name */
        private final int f16822e;

        /* renamed from: f, reason: collision with root package name */
        private final int f16823f;

        /* renamed from: g, reason: collision with root package name */
        private int f16824g;

        a(byte[] bArr, int i9, int i10) {
            super();
            if (bArr == null) {
                throw new java.lang.NullPointerException("buffer");
            }
            if (((bArr.length - i10) | i10) < 0) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", java.lang.Integer.valueOf(bArr.length), 0, java.lang.Integer.valueOf(i10)));
            }
            this.f16821d = bArr;
            this.f16822e = 0;
            this.f16824g = 0;
            this.f16823f = i10;
        }

        private final void B0(byte[] bArr, int i9, int i10) {
            try {
                java.lang.System.arraycopy(bArr, i9, this.f16821d, this.f16824g, i10);
                this.f16824g += i10;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), java.lang.Integer.valueOf(i10)), e9);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void F(int i9, int i10) {
            z0((i9 << 3) | i10);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void H(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
            F(1, 3);
            a0(2, i9);
            h(3, abstractC1234p0);
            F(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void I(int i9, boolean z9) {
            F(i9, 0);
            P(z9 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void J(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
            z0(interfaceC1238q1.c());
            interfaceC1238q1.b(this);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void P(byte b9) {
            try {
                byte[] bArr = this.f16821d;
                int i9 = this.f16824g;
                this.f16824g = i9 + 1;
                bArr[i9] = b9;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), 1), e9);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void Q(int i9, int i10) {
            F(i9, 0);
            y0(i10);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void R(int i9, long j9) {
            F(i9, 1);
            r0(j9);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final int T() {
            return this.f16823f - this.f16824g;
        }

        @Override // com.google.android.gms.internal.drive.AbstractC1231o0
        public final void a(byte[] bArr, int i9, int i10) {
            B0(bArr, i9, i10);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void a0(int i9, int i10) {
            F(i9, 0);
            z0(i10);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void e0(int i9, int i10) {
            F(i9, 5);
            n(i10);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void g(int i9, long j9) {
            F(i9, 0);
            n0(j9);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void h(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
            F(i9, 2);
            l(abstractC1234p0);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void i(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
            F(1, 3);
            a0(2, i9);
            F(3, 2);
            J(interfaceC1238q1);
            F(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.D0
        final void j(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, com.google.android.gms.internal.drive.C1 c12) {
            F(i9, 2);
            com.google.android.gms.internal.drive.AbstractC1216j0 abstractC1216j0 = (com.google.android.gms.internal.drive.AbstractC1216j0) interfaceC1238q1;
            int f9 = abstractC1216j0.f();
            if (f9 == -1) {
                f9 = c12.a(abstractC1216j0);
                abstractC1216j0.g(f9);
            }
            z0(f9);
            c12.b(interfaceC1238q1, this.f16820a);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void k(int i9, java.lang.String str) {
            F(i9, 2);
            o0(str);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void l(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
            z0(abstractC1234p0.size());
            abstractC1234p0.f(this);
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void n(int i9) {
            try {
                byte[] bArr = this.f16821d;
                int i10 = this.f16824g;
                int i11 = i10 + 1;
                this.f16824g = i11;
                bArr[i10] = (byte) i9;
                int i12 = i10 + 2;
                this.f16824g = i12;
                bArr[i11] = (byte) (i9 >> 8);
                int i13 = i10 + 3;
                this.f16824g = i13;
                bArr[i12] = (byte) (i9 >> 16);
                this.f16824g = i10 + 4;
                bArr[i13] = (byte) (i9 >>> 24);
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), 1), e9);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void n0(long j9) {
            if (com.google.android.gms.internal.drive.D0.f16819c && T() >= 10) {
                while ((j9 & (-128)) != 0) {
                    byte[] bArr = this.f16821d;
                    int i9 = this.f16824g;
                    this.f16824g = i9 + 1;
                    com.google.android.gms.internal.drive.a2.i(bArr, i9, (byte) ((((int) j9) & 127) | 128));
                    j9 >>>= 7;
                }
                byte[] bArr2 = this.f16821d;
                int i10 = this.f16824g;
                this.f16824g = 1 + i10;
                com.google.android.gms.internal.drive.a2.i(bArr2, i10, (byte) j9);
                return;
            }
            while ((j9 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f16821d;
                    int i11 = this.f16824g;
                    this.f16824g = i11 + 1;
                    bArr3[i11] = (byte) ((((int) j9) & 127) | 128);
                    j9 >>>= 7;
                } catch (java.lang.IndexOutOfBoundsException e9) {
                    throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), 1), e9);
                }
            }
            byte[] bArr4 = this.f16821d;
            int i12 = this.f16824g;
            this.f16824g = i12 + 1;
            bArr4[i12] = (byte) j9;
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void o0(java.lang.String str) {
            int i9 = this.f16824g;
            try {
                int q9 = com.google.android.gms.internal.drive.D0.q(str.length() * 3);
                int q10 = com.google.android.gms.internal.drive.D0.q(str.length());
                if (q10 != q9) {
                    z0(com.google.android.gms.internal.drive.c2.a(str));
                    this.f16824g = com.google.android.gms.internal.drive.c2.b(str, this.f16821d, this.f16824g, T());
                    return;
                }
                int i10 = i9 + q10;
                this.f16824g = i10;
                int b9 = com.google.android.gms.internal.drive.c2.b(str, this.f16821d, i10, T());
                this.f16824g = i9;
                z0((b9 - i9) - q10);
                this.f16824g = b9;
            } catch (com.google.android.gms.internal.drive.f2 e9) {
                this.f16824g = i9;
                m(str, e9);
            } catch (java.lang.IndexOutOfBoundsException e10) {
                throw new com.google.android.gms.internal.drive.D0.b(e10);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void r0(long j9) {
            try {
                byte[] bArr = this.f16821d;
                int i9 = this.f16824g;
                int i10 = i9 + 1;
                this.f16824g = i10;
                bArr[i9] = (byte) j9;
                int i11 = i9 + 2;
                this.f16824g = i11;
                bArr[i10] = (byte) (j9 >> 8);
                int i12 = i9 + 3;
                this.f16824g = i12;
                bArr[i11] = (byte) (j9 >> 16);
                int i13 = i9 + 4;
                this.f16824g = i13;
                bArr[i12] = (byte) (j9 >> 24);
                int i14 = i9 + 5;
                this.f16824g = i14;
                bArr[i13] = (byte) (j9 >> 32);
                int i15 = i9 + 6;
                this.f16824g = i15;
                bArr[i14] = (byte) (j9 >> 40);
                int i16 = i9 + 7;
                this.f16824g = i16;
                bArr[i15] = (byte) (j9 >> 48);
                this.f16824g = i9 + 8;
                bArr[i16] = (byte) (j9 >> 56);
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), 1), e9);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void y0(int i9) {
            if (i9 >= 0) {
                z0(i9);
            } else {
                n0(i9);
            }
        }

        @Override // com.google.android.gms.internal.drive.D0
        public final void z0(int i9) {
            if (!com.google.android.gms.internal.drive.D0.f16819c || com.google.android.gms.internal.drive.AbstractC1228n0.a() || T() < 5) {
                while ((i9 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f16821d;
                        int i10 = this.f16824g;
                        this.f16824g = i10 + 1;
                        bArr[i10] = (byte) ((i9 & 127) | 128);
                        i9 >>>= 7;
                    } catch (java.lang.IndexOutOfBoundsException e9) {
                        throw new com.google.android.gms.internal.drive.D0.b(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f16824g), java.lang.Integer.valueOf(this.f16823f), 1), e9);
                    }
                }
                byte[] bArr2 = this.f16821d;
                int i11 = this.f16824g;
                this.f16824g = i11 + 1;
                bArr2[i11] = (byte) i9;
                return;
            }
            if ((i9 & (-128)) == 0) {
                byte[] bArr3 = this.f16821d;
                int i12 = this.f16824g;
                this.f16824g = 1 + i12;
                com.google.android.gms.internal.drive.a2.i(bArr3, i12, (byte) i9);
                return;
            }
            byte[] bArr4 = this.f16821d;
            int i13 = this.f16824g;
            this.f16824g = i13 + 1;
            com.google.android.gms.internal.drive.a2.i(bArr4, i13, (byte) (i9 | 128));
            int i14 = i9 >>> 7;
            if ((i14 & (-128)) == 0) {
                byte[] bArr5 = this.f16821d;
                int i15 = this.f16824g;
                this.f16824g = 1 + i15;
                com.google.android.gms.internal.drive.a2.i(bArr5, i15, (byte) i14);
                return;
            }
            byte[] bArr6 = this.f16821d;
            int i16 = this.f16824g;
            this.f16824g = i16 + 1;
            com.google.android.gms.internal.drive.a2.i(bArr6, i16, (byte) (i14 | 128));
            int i17 = i9 >>> 14;
            if ((i17 & (-128)) == 0) {
                byte[] bArr7 = this.f16821d;
                int i18 = this.f16824g;
                this.f16824g = 1 + i18;
                com.google.android.gms.internal.drive.a2.i(bArr7, i18, (byte) i17);
                return;
            }
            byte[] bArr8 = this.f16821d;
            int i19 = this.f16824g;
            this.f16824g = i19 + 1;
            com.google.android.gms.internal.drive.a2.i(bArr8, i19, (byte) (i17 | 128));
            int i20 = i9 >>> 21;
            if ((i20 & (-128)) == 0) {
                byte[] bArr9 = this.f16821d;
                int i21 = this.f16824g;
                this.f16824g = 1 + i21;
                com.google.android.gms.internal.drive.a2.i(bArr9, i21, (byte) i20);
                return;
            }
            byte[] bArr10 = this.f16821d;
            int i22 = this.f16824g;
            this.f16824g = i22 + 1;
            com.google.android.gms.internal.drive.a2.i(bArr10, i22, (byte) (i20 | 128));
            byte[] bArr11 = this.f16821d;
            int i23 = this.f16824g;
            this.f16824g = 1 + i23;
            com.google.android.gms.internal.drive.a2.i(bArr11, i23, (byte) (i9 >>> 28));
        }
    }

    public static class b extends java.io.IOException {
        b(java.lang.Throwable th) {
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

    public static int A(int i9, float f9) {
        return o(i9) + 4;
    }

    static int B(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, com.google.android.gms.internal.drive.C1 c12) {
        return o(i9) + b(interfaceC1238q1, c12);
    }

    public static int C(int i9, java.lang.String str) {
        return o(i9) + p0(str);
    }

    public static int D(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
        int size = abstractC1234p0.size();
        return q(size) + size;
    }

    public static com.google.android.gms.internal.drive.D0 E(byte[] bArr) {
        return new com.google.android.gms.internal.drive.D0.a(bArr, 0, bArr.length);
    }

    public static int K(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
        int o9 = o(i9);
        int size = abstractC1234p0.size();
        return o9 + q(size) + size;
    }

    static int L(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, com.google.android.gms.internal.drive.C1 c12) {
        int o9 = o(i9) << 1;
        com.google.android.gms.internal.drive.AbstractC1216j0 abstractC1216j0 = (com.google.android.gms.internal.drive.AbstractC1216j0) interfaceC1238q1;
        int f9 = abstractC1216j0.f();
        if (f9 == -1) {
            f9 = c12.a(abstractC1216j0);
            abstractC1216j0.g(f9);
        }
        return o9 + f9;
    }

    public static int M(int i9, boolean z9) {
        return o(i9) + 1;
    }

    public static int N(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
        int c9 = interfaceC1238q1.c();
        return q(c9) + c9;
    }

    public static int O(byte[] bArr) {
        int length = bArr.length;
        return q(length) + length;
    }

    public static int W(int i9, long j9) {
        return o(i9) + t0(j9);
    }

    public static int X(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
        return (o(1) << 1) + h0(2, i9) + K(3, abstractC1234p0);
    }

    public static int Y(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
        return interfaceC1238q1.c();
    }

    public static int Z(boolean z9) {
        return 1;
    }

    static int b(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, com.google.android.gms.internal.drive.C1 c12) {
        com.google.android.gms.internal.drive.AbstractC1216j0 abstractC1216j0 = (com.google.android.gms.internal.drive.AbstractC1216j0) interfaceC1238q1;
        int f9 = abstractC1216j0.f();
        if (f9 == -1) {
            f9 = c12.a(abstractC1216j0);
            abstractC1216j0.g(f9);
        }
        return q(f9) + f9;
    }

    public static int b0(int i9, long j9) {
        return o(i9) + t0(j9);
    }

    public static int d0(int i9, long j9) {
        return o(i9) + t0(x0(j9));
    }

    public static int f0(int i9, int i10) {
        return o(i9) + p(i10);
    }

    public static int g0(int i9, long j9) {
        return o(i9) + 8;
    }

    public static int h0(int i9, int i10) {
        return o(i9) + q(i10);
    }

    public static int i0(int i9, long j9) {
        return o(i9) + 8;
    }

    public static int j0(int i9, int i10) {
        return o(i9) + q(v(i10));
    }

    public static int k0(int i9, int i10) {
        return o(i9) + 4;
    }

    public static int l0(int i9, int i10) {
        return o(i9) + 4;
    }

    public static int m0(int i9, int i10) {
        return o(i9) + p(i10);
    }

    public static int o(int i9) {
        return q(i9 << 3);
    }

    public static int p(int i9) {
        if (i9 >= 0) {
            return q(i9);
        }
        return 10;
    }

    public static int p0(java.lang.String str) {
        int length;
        try {
            length = com.google.android.gms.internal.drive.c2.a(str);
        } catch (com.google.android.gms.internal.drive.f2 unused) {
            length = str.getBytes(com.google.android.gms.internal.drive.U0.f16994a).length;
        }
        return q(length) + length;
    }

    public static int q(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int r(int i9) {
        return q(v(i9));
    }

    public static int s(int i9) {
        return 4;
    }

    public static int s0(long j9) {
        return t0(j9);
    }

    public static int t(int i9) {
        return 4;
    }

    public static int t0(long j9) {
        int i9;
        if (((-128) & j9) == 0) {
            return 1;
        }
        if (j9 < 0) {
            return 10;
        }
        if (((-34359738368L) & j9) != 0) {
            j9 >>>= 28;
            i9 = 6;
        } else {
            i9 = 2;
        }
        if (((-2097152) & j9) != 0) {
            i9 += 2;
            j9 >>>= 14;
        }
        return (j9 & (-16384)) != 0 ? i9 + 1 : i9;
    }

    public static int u(int i9) {
        return p(i9);
    }

    public static int u0(long j9) {
        return t0(x0(j9));
    }

    private static int v(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    public static int v0(long j9) {
        return 8;
    }

    public static int w(int i9) {
        return q(i9);
    }

    public static int w0(long j9) {
        return 8;
    }

    public static int x(double d9) {
        return 8;
    }

    private static long x0(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    public static int y(float f9) {
        return 4;
    }

    public static int z(int i9, double d9) {
        return o(i9) + 8;
    }

    public final void A0(int i9) {
        z0(v(i9));
    }

    public abstract void F(int i9, int i10);

    public final void G(int i9, long j9) {
        g(i9, x0(j9));
    }

    public abstract void H(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0);

    public abstract void I(int i9, boolean z9);

    public abstract void J(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1);

    public abstract void P(byte b9);

    public abstract void Q(int i9, int i10);

    public abstract void R(int i9, long j9);

    public final void S(boolean z9) {
        P(z9 ? (byte) 1 : (byte) 0);
    }

    public abstract int T();

    public final void U() {
        if (T() != 0) {
            throw new java.lang.IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void a0(int i9, int i10);

    public final void c(double d9) {
        r0(java.lang.Double.doubleToRawLongBits(d9));
    }

    public final void c0(int i9, int i10) {
        a0(i9, v(i10));
    }

    public final void d(float f9) {
        n(java.lang.Float.floatToRawIntBits(f9));
    }

    public final void e(int i9, double d9) {
        R(i9, java.lang.Double.doubleToRawLongBits(d9));
    }

    public abstract void e0(int i9, int i10);

    public final void f(int i9, float f9) {
        e0(i9, java.lang.Float.floatToRawIntBits(f9));
    }

    public abstract void g(int i9, long j9);

    public abstract void h(int i9, com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0);

    public abstract void i(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1);

    abstract void j(int i9, com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, com.google.android.gms.internal.drive.C1 c12);

    public abstract void k(int i9, java.lang.String str);

    public abstract void l(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0);

    final void m(java.lang.String str, com.google.android.gms.internal.drive.f2 f2Var) {
        f16818b.logp(java.util.logging.Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) f2Var);
        byte[] bytes = str.getBytes(com.google.android.gms.internal.drive.U0.f16994a);
        try {
            z0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (com.google.android.gms.internal.drive.D0.b e9) {
            throw e9;
        } catch (java.lang.IndexOutOfBoundsException e10) {
            throw new com.google.android.gms.internal.drive.D0.b(e10);
        }
    }

    public abstract void n(int i9);

    public abstract void n0(long j9);

    public abstract void o0(java.lang.String str);

    public final void q0(long j9) {
        n0(x0(j9));
    }

    public abstract void r0(long j9);

    public abstract void y0(int i9);

    public abstract void z0(int i9);
}
