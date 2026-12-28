package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1821k extends com.google.crypto.tink.shaded.protobuf.AbstractC1817g {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.logging.Logger f21623c = java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.AbstractC1821k.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f21624d = com.google.crypto.tink.shaded.protobuf.o0.E();

    /* renamed from: a, reason: collision with root package name */
    com.google.crypto.tink.shaded.protobuf.C1822l f21625a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f21626b;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    private static class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1821k {

        /* renamed from: e, reason: collision with root package name */
        private final byte[] f21627e;

        /* renamed from: f, reason: collision with root package name */
        private final int f21628f;

        /* renamed from: g, reason: collision with root package name */
        private final int f21629g;

        /* renamed from: h, reason: collision with root package name */
        private int f21630h;

        b(byte[] bArr, int i9, int i10) {
            super();
            if (bArr == null) {
                throw new java.lang.NullPointerException("buffer");
            }
            int i11 = i9 + i10;
            if ((i9 | i10 | (bArr.length - i11)) < 0) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", java.lang.Integer.valueOf(bArr.length), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
            }
            this.f21627e = bArr;
            this.f21628f = i9;
            this.f21630h = i9;
            this.f21629g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void C0(int i9, java.lang.String str) {
            D0(i9, 2);
            M0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void D0(int i9, int i10) {
            F0(com.google.crypto.tink.shaded.protobuf.q0.c(i9, i10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void E0(int i9, int i10) {
            D0(i9, 0);
            F0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void F0(int i9) {
            while ((i9 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f21627e;
                    int i10 = this.f21630h;
                    this.f21630h = i10 + 1;
                    bArr[i10] = (byte) ((i9 & 127) | 128);
                    i9 >>>= 7;
                } catch (java.lang.IndexOutOfBoundsException e9) {
                    throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), 1), e9);
                }
            }
            byte[] bArr2 = this.f21627e;
            int i11 = this.f21630h;
            this.f21630h = i11 + 1;
            bArr2[i11] = (byte) i9;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void G0(int i9, long j9) {
            D0(i9, 0);
            H0(j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void H0(long j9) {
            if (com.google.crypto.tink.shaded.protobuf.AbstractC1821k.f21624d && W() >= 10) {
                while ((j9 & (-128)) != 0) {
                    byte[] bArr = this.f21627e;
                    int i9 = this.f21630h;
                    this.f21630h = i9 + 1;
                    com.google.crypto.tink.shaded.protobuf.o0.K(bArr, i9, (byte) ((((int) j9) & 127) | 128));
                    j9 >>>= 7;
                }
                byte[] bArr2 = this.f21627e;
                int i10 = this.f21630h;
                this.f21630h = 1 + i10;
                com.google.crypto.tink.shaded.protobuf.o0.K(bArr2, i10, (byte) j9);
                return;
            }
            while ((j9 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f21627e;
                    int i11 = this.f21630h;
                    this.f21630h = i11 + 1;
                    bArr3[i11] = (byte) ((((int) j9) & 127) | 128);
                    j9 >>>= 7;
                } catch (java.lang.IndexOutOfBoundsException e9) {
                    throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), 1), e9);
                }
            }
            byte[] bArr4 = this.f21627e;
            int i12 = this.f21630h;
            this.f21630h = i12 + 1;
            bArr4[i12] = (byte) j9;
        }

        public final void I0(byte[] bArr, int i9, int i10) {
            try {
                java.lang.System.arraycopy(bArr, i9, this.f21627e, this.f21630h, i10);
                this.f21630h += i10;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), java.lang.Integer.valueOf(i10)), e9);
            }
        }

        public final void J0(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            F0(abstractC1818h.size());
            abstractC1818h.B(this);
        }

        public final void K0(int i9, com.google.crypto.tink.shaded.protobuf.O o9) {
            D0(i9, 2);
            L0(o9);
        }

        public final void L0(com.google.crypto.tink.shaded.protobuf.O o9) {
            F0(o9.getSerializedSize());
            o9.a(this);
        }

        public final void M0(java.lang.String str) {
            int i9 = this.f21630h;
            try {
                int N9 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.N(str.length() * 3);
                int N10 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.N(str.length());
                if (N10 != N9) {
                    F0(com.google.crypto.tink.shaded.protobuf.p0.g(str));
                    this.f21630h = com.google.crypto.tink.shaded.protobuf.p0.f(str, this.f21627e, this.f21630h, W());
                    return;
                }
                int i10 = i9 + N10;
                this.f21630h = i10;
                int f9 = com.google.crypto.tink.shaded.protobuf.p0.f(str, this.f21627e, i10, W());
                this.f21630h = i9;
                F0((f9 - i9) - N10);
                this.f21630h = f9;
            } catch (com.google.crypto.tink.shaded.protobuf.p0.d e9) {
                this.f21630h = i9;
                S(str, e9);
            } catch (java.lang.IndexOutOfBoundsException e10) {
                throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final int W() {
            return this.f21629g - this.f21630h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void X(byte b9) {
            try {
                byte[] bArr = this.f21627e;
                int i9 = this.f21630h;
                this.f21630h = i9 + 1;
                bArr[i9] = b9;
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void Y(int i9, boolean z9) {
            D0(i9, 0);
            X(z9 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k, com.google.crypto.tink.shaded.protobuf.AbstractC1817g
        public final void a(byte[] bArr, int i9, int i10) {
            I0(bArr, i9, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void a0(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            D0(i9, 2);
            J0(abstractC1818h);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void f0(int i9, int i10) {
            D0(i9, 5);
            g0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void g0(int i9) {
            try {
                byte[] bArr = this.f21627e;
                int i10 = this.f21630h;
                int i11 = i10 + 1;
                this.f21630h = i11;
                bArr[i10] = (byte) (i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i12 = i10 + 2;
                this.f21630h = i12;
                bArr[i11] = (byte) ((i9 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i13 = i10 + 3;
                this.f21630h = i13;
                bArr[i12] = (byte) ((i9 >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                this.f21630h = i10 + 4;
                bArr[i13] = (byte) ((i9 >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void h0(int i9, long j9) {
            D0(i9, 1);
            i0(j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void i0(long j9) {
            try {
                byte[] bArr = this.f21627e;
                int i9 = this.f21630h;
                int i10 = i9 + 1;
                this.f21630h = i10;
                bArr[i9] = (byte) (((int) j9) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i11 = i9 + 2;
                this.f21630h = i11;
                bArr[i10] = (byte) (((int) (j9 >> 8)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i12 = i9 + 3;
                this.f21630h = i12;
                bArr[i11] = (byte) (((int) (j9 >> 16)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i13 = i9 + 4;
                this.f21630h = i13;
                bArr[i12] = (byte) (((int) (j9 >> 24)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i14 = i9 + 5;
                this.f21630h = i14;
                bArr[i13] = (byte) (((int) (j9 >> 32)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i15 = i9 + 6;
                this.f21630h = i15;
                bArr[i14] = (byte) (((int) (j9 >> 40)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                int i16 = i9 + 7;
                this.f21630h = i16;
                bArr[i15] = (byte) (((int) (j9 >> 48)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                this.f21630h = i9 + 8;
                bArr[i16] = (byte) (((int) (j9 >> 56)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            } catch (java.lang.IndexOutOfBoundsException e9) {
                throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.f21630h), java.lang.Integer.valueOf(this.f21629g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void n0(int i9, int i10) {
            D0(i9, 0);
            o0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void o0(int i9) {
            if (i9 >= 0) {
                F0(i9);
            } else {
                H0(i9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        final void r0(int i9, com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
            D0(i9, 2);
            F0(((com.google.crypto.tink.shaded.protobuf.AbstractC1811a) o9).b(e0Var));
            e0Var.b(o9, this.f21625a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void s0(int i9, com.google.crypto.tink.shaded.protobuf.O o9) {
            D0(1, 3);
            E0(2, i9);
            K0(3, o9);
            D0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1821k
        public final void t0(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            D0(1, 3);
            E0(2, i9);
            a0(3, abstractC1818h);
            D0(1, 4);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.k$c */
    public static class c extends java.io.IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        c(java.lang.Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        c(java.lang.String str, java.lang.Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    public static int A(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        return (L(1) * 2) + M(2, i9) + f(3, abstractC1818h);
    }

    public static int B(int i9, int i10) {
        return L(i9) + C(i10);
    }

    public static int C(int i9) {
        return 4;
    }

    public static int D(int i9, long j9) {
        return L(i9) + E(j9);
    }

    public static int E(long j9) {
        return 8;
    }

    public static int F(int i9, int i10) {
        return L(i9) + G(i10);
    }

    public static int G(int i9) {
        return N(Q(i9));
    }

    public static int H(int i9, long j9) {
        return L(i9) + I(j9);
    }

    public static int I(long j9) {
        return P(R(j9));
    }

    public static int J(int i9, java.lang.String str) {
        return L(i9) + K(str);
    }

    public static int K(java.lang.String str) {
        int length;
        try {
            length = com.google.crypto.tink.shaded.protobuf.p0.g(str);
        } catch (com.google.crypto.tink.shaded.protobuf.p0.d unused) {
            length = str.getBytes(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b).length;
        }
        return x(length);
    }

    public static int L(int i9) {
        return N(com.google.crypto.tink.shaded.protobuf.q0.c(i9, 0));
    }

    public static int M(int i9, int i10) {
        return L(i9) + N(i10);
    }

    public static int N(int i9) {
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

    public static int O(int i9, long j9) {
        return L(i9) + P(j9);
    }

    public static int P(long j9) {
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

    public static int Q(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    public static long R(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1821k U(byte[] bArr) {
        return V(bArr, 0, bArr.length);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1821k V(byte[] bArr, int i9, int i10) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.b(bArr, i9, i10);
    }

    public static int d(int i9, boolean z9) {
        return L(i9) + e(z9);
    }

    public static int e(boolean z9) {
        return 1;
    }

    public static int f(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        return L(i9) + g(abstractC1818h);
    }

    public static int g(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        return x(abstractC1818h.size());
    }

    public static int h(int i9, double d9) {
        return L(i9) + i(d9);
    }

    public static int i(double d9) {
        return 8;
    }

    public static int j(int i9, int i10) {
        return L(i9) + k(i10);
    }

    public static int k(int i9) {
        return u(i9);
    }

    public static int l(int i9, int i10) {
        return L(i9) + m(i10);
    }

    public static int m(int i9) {
        return 4;
    }

    public static int n(int i9, long j9) {
        return L(i9) + o(j9);
    }

    public static int o(long j9) {
        return 8;
    }

    public static int p(int i9, float f9) {
        return L(i9) + q(f9);
    }

    public static int q(float f9) {
        return 4;
    }

    static int r(int i9, com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        return (L(i9) * 2) + s(o9, e0Var);
    }

    static int s(com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        return ((com.google.crypto.tink.shaded.protobuf.AbstractC1811a) o9).b(e0Var);
    }

    public static int t(int i9, int i10) {
        return L(i9) + u(i10);
    }

    public static int u(int i9) {
        if (i9 >= 0) {
            return N(i9);
        }
        return 10;
    }

    public static int v(int i9, long j9) {
        return L(i9) + w(j9);
    }

    public static int w(long j9) {
        return P(j9);
    }

    static int x(int i9) {
        return N(i9) + i9;
    }

    static int y(int i9, com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        return L(i9) + z(o9, e0Var);
    }

    static int z(com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        return x(((com.google.crypto.tink.shaded.protobuf.AbstractC1811a) o9).b(e0Var));
    }

    public final void A0(int i9, long j9) {
        G0(i9, R(j9));
    }

    public final void B0(long j9) {
        H0(R(j9));
    }

    public abstract void C0(int i9, java.lang.String str);

    public abstract void D0(int i9, int i10);

    public abstract void E0(int i9, int i10);

    public abstract void F0(int i9);

    public abstract void G0(int i9, long j9);

    public abstract void H0(long j9);

    final void S(java.lang.String str, com.google.crypto.tink.shaded.protobuf.p0.d dVar) {
        f21623c.log(java.util.logging.Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) dVar);
        byte[] bytes = str.getBytes(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
        try {
            F0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.crypto.tink.shaded.protobuf.AbstractC1821k.c(e9);
        }
    }

    boolean T() {
        return this.f21626b;
    }

    public abstract int W();

    public abstract void X(byte b9);

    public abstract void Y(int i9, boolean z9);

    public final void Z(boolean z9) {
        X(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1817g
    public abstract void a(byte[] bArr, int i9, int i10);

    public abstract void a0(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h);

    public final void b0(int i9, double d9) {
        h0(i9, java.lang.Double.doubleToRawLongBits(d9));
    }

    public final void c() {
        if (W() != 0) {
            throw new java.lang.IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void c0(double d9) {
        i0(java.lang.Double.doubleToRawLongBits(d9));
    }

    public final void d0(int i9, int i10) {
        n0(i9, i10);
    }

    public final void e0(int i9) {
        o0(i9);
    }

    public abstract void f0(int i9, int i10);

    public abstract void g0(int i9);

    public abstract void h0(int i9, long j9);

    public abstract void i0(long j9);

    public final void j0(int i9, float f9) {
        f0(i9, java.lang.Float.floatToRawIntBits(f9));
    }

    public final void k0(float f9) {
        g0(java.lang.Float.floatToRawIntBits(f9));
    }

    final void l0(int i9, com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        D0(i9, 3);
        m0(o9, e0Var);
        D0(i9, 4);
    }

    final void m0(com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        e0Var.b(o9, this.f21625a);
    }

    public abstract void n0(int i9, int i10);

    public abstract void o0(int i9);

    public final void p0(int i9, long j9) {
        G0(i9, j9);
    }

    public final void q0(long j9) {
        H0(j9);
    }

    abstract void r0(int i9, com.google.crypto.tink.shaded.protobuf.O o9, com.google.crypto.tink.shaded.protobuf.e0 e0Var);

    public abstract void s0(int i9, com.google.crypto.tink.shaded.protobuf.O o9);

    public abstract void t0(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h);

    public final void u0(int i9, int i10) {
        f0(i9, i10);
    }

    public final void v0(int i9) {
        g0(i9);
    }

    public final void w0(int i9, long j9) {
        h0(i9, j9);
    }

    public final void x0(long j9) {
        i0(j9);
    }

    public final void y0(int i9, int i10) {
        E0(i9, Q(i10));
    }

    public final void z0(int i9) {
        F0(Q(i9));
    }

    private AbstractC1821k() {
    }
}
