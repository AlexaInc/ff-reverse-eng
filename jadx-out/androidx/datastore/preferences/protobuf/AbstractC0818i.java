package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0818i extends androidx.datastore.preferences.protobuf.AbstractC0814e {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.logging.Logger f9511c = java.util.logging.Logger.getLogger(androidx.datastore.preferences.protobuf.AbstractC0818i.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f9512d = androidx.datastore.preferences.protobuf.i0.B();

    /* renamed from: a, reason: collision with root package name */
    androidx.datastore.preferences.protobuf.C0819j f9513a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9514b;

    /* renamed from: androidx.datastore.preferences.protobuf.i$b */
    private static abstract class b extends androidx.datastore.preferences.protobuf.AbstractC0818i {

        /* renamed from: e, reason: collision with root package name */
        final byte[] f9515e;

        /* renamed from: f, reason: collision with root package name */
        final int f9516f;

        /* renamed from: g, reason: collision with root package name */
        int f9517g;

        /* renamed from: h, reason: collision with root package name */
        int f9518h;

        b(int i9) {
            super();
            if (i9 < 0) {
                throw new java.lang.IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[java.lang.Math.max(i9, 20)];
            this.f9515e = bArr;
            this.f9516f = bArr.length;
        }

        final void R0(byte b9) {
            byte[] bArr = this.f9515e;
            int i9 = this.f9517g;
            this.f9517g = i9 + 1;
            bArr[i9] = b9;
            this.f9518h++;
        }

        final void S0(int i9) {
            byte[] bArr = this.f9515e;
            int i10 = this.f9517g;
            int i11 = i10 + 1;
            this.f9517g = i11;
            bArr[i10] = (byte) (i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            int i12 = i10 + 2;
            this.f9517g = i12;
            bArr[i11] = (byte) ((i9 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            int i13 = i10 + 3;
            this.f9517g = i13;
            bArr[i12] = (byte) ((i9 >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            this.f9517g = i10 + 4;
            bArr[i13] = (byte) ((i9 >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            this.f9518h += 4;
        }

        final void T0(long j9) {
            byte[] bArr = this.f9515e;
            int i9 = this.f9517g;
            int i10 = i9 + 1;
            this.f9517g = i10;
            bArr[i9] = (byte) (j9 & 255);
            int i11 = i9 + 2;
            this.f9517g = i11;
            bArr[i10] = (byte) ((j9 >> 8) & 255);
            int i12 = i9 + 3;
            this.f9517g = i12;
            bArr[i11] = (byte) ((j9 >> 16) & 255);
            int i13 = i9 + 4;
            this.f9517g = i13;
            bArr[i12] = (byte) (255 & (j9 >> 24));
            int i14 = i9 + 5;
            this.f9517g = i14;
            bArr[i13] = (byte) (((int) (j9 >> 32)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            int i15 = i9 + 6;
            this.f9517g = i15;
            bArr[i14] = (byte) (((int) (j9 >> 40)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            int i16 = i9 + 7;
            this.f9517g = i16;
            bArr[i15] = (byte) (((int) (j9 >> 48)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            this.f9517g = i9 + 8;
            bArr[i16] = (byte) (((int) (j9 >> 56)) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            this.f9518h += 8;
        }

        final void U0(int i9) {
            if (i9 >= 0) {
                W0(i9);
            } else {
                X0(i9);
            }
        }

        final void V0(int i9, int i10) {
            W0(androidx.datastore.preferences.protobuf.k0.c(i9, i10));
        }

        final void W0(int i9) {
            if (!androidx.datastore.preferences.protobuf.AbstractC0818i.f9512d) {
                while ((i9 & (-128)) != 0) {
                    byte[] bArr = this.f9515e;
                    int i10 = this.f9517g;
                    this.f9517g = i10 + 1;
                    bArr[i10] = (byte) ((i9 | 128) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                    this.f9518h++;
                    i9 >>>= 7;
                }
                byte[] bArr2 = this.f9515e;
                int i11 = this.f9517g;
                this.f9517g = i11 + 1;
                bArr2[i11] = (byte) i9;
                this.f9518h++;
                return;
            }
            long j9 = this.f9517g;
            while ((i9 & (-128)) != 0) {
                byte[] bArr3 = this.f9515e;
                int i12 = this.f9517g;
                this.f9517g = i12 + 1;
                androidx.datastore.preferences.protobuf.i0.H(bArr3, i12, (byte) ((i9 | 128) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
                i9 >>>= 7;
            }
            byte[] bArr4 = this.f9515e;
            int i13 = this.f9517g;
            this.f9517g = i13 + 1;
            androidx.datastore.preferences.protobuf.i0.H(bArr4, i13, (byte) i9);
            this.f9518h += (int) (this.f9517g - j9);
        }

        final void X0(long j9) {
            if (!androidx.datastore.preferences.protobuf.AbstractC0818i.f9512d) {
                while ((j9 & (-128)) != 0) {
                    byte[] bArr = this.f9515e;
                    int i9 = this.f9517g;
                    this.f9517g = i9 + 1;
                    bArr[i9] = (byte) ((((int) j9) | 128) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                    this.f9518h++;
                    j9 >>>= 7;
                }
                byte[] bArr2 = this.f9515e;
                int i10 = this.f9517g;
                this.f9517g = i10 + 1;
                bArr2[i10] = (byte) j9;
                this.f9518h++;
                return;
            }
            long j10 = this.f9517g;
            while ((j9 & (-128)) != 0) {
                byte[] bArr3 = this.f9515e;
                int i11 = this.f9517g;
                this.f9517g = i11 + 1;
                androidx.datastore.preferences.protobuf.i0.H(bArr3, i11, (byte) ((((int) j9) | 128) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
                j9 >>>= 7;
            }
            byte[] bArr4 = this.f9515e;
            int i12 = this.f9517g;
            this.f9517g = i12 + 1;
            androidx.datastore.preferences.protobuf.i0.H(bArr4, i12, (byte) j9);
            this.f9518h += (int) (this.f9517g - j10);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$c */
    public static class c extends java.io.IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        c(java.lang.Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$d */
    private static final class d extends androidx.datastore.preferences.protobuf.AbstractC0818i.b {

        /* renamed from: i, reason: collision with root package name */
        private final java.io.OutputStream f9519i;

        d(java.io.OutputStream outputStream, int i9) {
            super(i9);
            if (outputStream == null) {
                throw new java.lang.NullPointerException("out");
            }
            this.f9519i = outputStream;
        }

        private void Y0() {
            this.f9519i.write(this.f9515e, 0, this.f9517g);
            this.f9517g = 0;
        }

        private void Z0(int i9) {
            if (this.f9516f - this.f9517g < i9) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void A0(int i9, androidx.datastore.preferences.protobuf.J j9) {
            M0(1, 3);
            N0(2, i9);
            b1(3, j9);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void B0(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
            M0(1, 3);
            N0(2, i9);
            e0(3, abstractC0815f);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void K0(int i9, java.lang.String str) {
            M0(i9, 2);
            L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void L0(java.lang.String str) {
            int c9;
            try {
                int length = str.length() * 3;
                int Q8 = androidx.datastore.preferences.protobuf.AbstractC0818i.Q(length);
                int i9 = Q8 + length;
                int i10 = this.f9516f;
                if (i9 > i10) {
                    byte[] bArr = new byte[length];
                    int b9 = androidx.datastore.preferences.protobuf.j0.b(str, bArr, 0, length);
                    O0(b9);
                    a(bArr, 0, b9);
                    return;
                }
                if (i9 > i10 - this.f9517g) {
                    Y0();
                }
                int Q9 = androidx.datastore.preferences.protobuf.AbstractC0818i.Q(str.length());
                int i11 = this.f9517g;
                try {
                    if (Q9 == Q8) {
                        int i12 = i11 + Q9;
                        this.f9517g = i12;
                        int b10 = androidx.datastore.preferences.protobuf.j0.b(str, this.f9515e, i12, this.f9516f - i12);
                        this.f9517g = i11;
                        c9 = (b10 - i11) - Q9;
                        W0(c9);
                        this.f9517g = b10;
                    } else {
                        c9 = androidx.datastore.preferences.protobuf.j0.c(str);
                        W0(c9);
                        this.f9517g = androidx.datastore.preferences.protobuf.j0.b(str, this.f9515e, this.f9517g, c9);
                    }
                    this.f9518h += c9;
                } catch (androidx.datastore.preferences.protobuf.j0.d e9) {
                    this.f9518h -= this.f9517g - i11;
                    this.f9517g = i11;
                    throw e9;
                } catch (java.lang.ArrayIndexOutOfBoundsException e10) {
                    throw new androidx.datastore.preferences.protobuf.AbstractC0818i.c(e10);
                }
            } catch (androidx.datastore.preferences.protobuf.j0.d e11) {
                W(str, e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void M0(int i9, int i10) {
            O0(androidx.datastore.preferences.protobuf.k0.c(i9, i10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void N0(int i9, int i10) {
            Z0(20);
            V0(i9, 0);
            W0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void O0(int i9) {
            Z0(5);
            W0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void P0(int i9, long j9) {
            Z0(20);
            V0(i9, 0);
            X0(j9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void Q0(long j9) {
            Z0(10);
            X0(j9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void V() {
            if (this.f9517g > 0) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void Z(byte b9) {
            if (this.f9517g == this.f9516f) {
                Y0();
            }
            R0(b9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i, androidx.datastore.preferences.protobuf.AbstractC0814e
        public void a(byte[] bArr, int i9, int i10) {
            a1(bArr, i9, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void a0(int i9, boolean z9) {
            Z0(11);
            V0(i9, 0);
            R0(z9 ? (byte) 1 : (byte) 0);
        }

        public void a1(byte[] bArr, int i9, int i10) {
            int i11 = this.f9516f;
            int i12 = this.f9517g;
            if (i11 - i12 >= i10) {
                java.lang.System.arraycopy(bArr, i9, this.f9515e, i12, i10);
                this.f9517g += i10;
                this.f9518h += i10;
                return;
            }
            int i13 = i11 - i12;
            java.lang.System.arraycopy(bArr, i9, this.f9515e, i12, i13);
            int i14 = i9 + i13;
            int i15 = i10 - i13;
            this.f9517g = this.f9516f;
            this.f9518h += i13;
            Y0();
            if (i15 <= this.f9516f) {
                java.lang.System.arraycopy(bArr, i14, this.f9515e, 0, i15);
                this.f9517g = i15;
            } else {
                this.f9519i.write(bArr, i14, i15);
            }
            this.f9518h += i15;
        }

        public void b1(int i9, androidx.datastore.preferences.protobuf.J j9) {
            M0(i9, 2);
            z0(j9);
        }

        void c1(androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
            O0(((androidx.datastore.preferences.protobuf.AbstractC0810a) j9).c(y9));
            y9.b(j9, this.f9513a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void d0(byte[] bArr, int i9, int i10) {
            O0(i10);
            a1(bArr, i9, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void e0(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
            M0(i9, 2);
            f0(abstractC0815f);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void f0(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
            O0(abstractC0815f.size());
            abstractC0815f.v(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void k0(int i9, int i10) {
            Z0(14);
            V0(i9, 5);
            S0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void l0(int i9) {
            Z0(4);
            S0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void m0(int i9, long j9) {
            Z0(18);
            V0(i9, 1);
            T0(j9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void n0(long j9) {
            Z0(8);
            T0(j9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void u0(int i9, int i10) {
            Z0(20);
            V0(i9, 0);
            U0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void v0(int i9) {
            if (i9 >= 0) {
                O0(i9);
            } else {
                Q0(i9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        void y0(int i9, androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
            M0(i9, 2);
            c1(j9, y9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0818i
        public void z0(androidx.datastore.preferences.protobuf.J j9) {
            O0(j9.getSerializedSize());
            j9.a(this);
        }
    }

    public static int A(androidx.datastore.preferences.protobuf.J j9) {
        return y(j9.getSerializedSize());
    }

    static int B(androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        return y(((androidx.datastore.preferences.protobuf.AbstractC0810a) j9).c(y9));
    }

    static int C(int i9) {
        if (i9 > 4096) {
            return 4096;
        }
        return i9;
    }

    public static int D(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
        return (O(1) * 2) + P(2, i9) + f(3, abstractC0815f);
    }

    public static int E(int i9, int i10) {
        return O(i9) + F(i10);
    }

    public static int F(int i9) {
        return 4;
    }

    public static int G(int i9, long j9) {
        return O(i9) + H(j9);
    }

    public static int H(long j9) {
        return 8;
    }

    public static int I(int i9, int i10) {
        return O(i9) + J(i10);
    }

    public static int J(int i9) {
        return Q(T(i9));
    }

    public static int K(int i9, long j9) {
        return O(i9) + L(j9);
    }

    public static int L(long j9) {
        return S(U(j9));
    }

    public static int M(int i9, java.lang.String str) {
        return O(i9) + N(str);
    }

    public static int N(java.lang.String str) {
        int length;
        try {
            length = androidx.datastore.preferences.protobuf.j0.c(str);
        } catch (androidx.datastore.preferences.protobuf.j0.d unused) {
            length = str.getBytes(androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b).length;
        }
        return y(length);
    }

    public static int O(int i9) {
        return Q(androidx.datastore.preferences.protobuf.k0.c(i9, 0));
    }

    public static int P(int i9, int i10) {
        return O(i9) + Q(i10);
    }

    public static int Q(int i9) {
        return (352 - (java.lang.Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public static int R(int i9, long j9) {
        return O(i9) + S(j9);
    }

    public static int S(long j9) {
        return (640 - (java.lang.Long.numberOfLeadingZeros(j9) * 9)) >>> 6;
    }

    public static int T(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    public static long U(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0818i Y(java.io.OutputStream outputStream, int i9) {
        return new androidx.datastore.preferences.protobuf.AbstractC0818i.d(outputStream, i9);
    }

    public static int c(int i9, boolean z9) {
        return O(i9) + d(z9);
    }

    public static int d(boolean z9) {
        return 1;
    }

    public static int e(byte[] bArr) {
        return y(bArr.length);
    }

    public static int f(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
        return O(i9) + g(abstractC0815f);
    }

    public static int g(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
        return y(abstractC0815f.size());
    }

    public static int h(int i9, double d9) {
        return O(i9) + i(d9);
    }

    public static int i(double d9) {
        return 8;
    }

    public static int j(int i9, int i10) {
        return O(i9) + k(i10);
    }

    public static int k(int i9) {
        return v(i9);
    }

    public static int l(int i9, int i10) {
        return O(i9) + m(i10);
    }

    public static int m(int i9) {
        return 4;
    }

    public static int n(int i9, long j9) {
        return O(i9) + o(j9);
    }

    public static int o(long j9) {
        return 8;
    }

    public static int p(int i9, float f9) {
        return O(i9) + q(f9);
    }

    public static int q(float f9) {
        return 4;
    }

    static int r(int i9, androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        return (O(i9) * 2) + t(j9, y9);
    }

    public static int s(androidx.datastore.preferences.protobuf.J j9) {
        return j9.getSerializedSize();
    }

    static int t(androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        return ((androidx.datastore.preferences.protobuf.AbstractC0810a) j9).c(y9);
    }

    public static int u(int i9, int i10) {
        return O(i9) + v(i10);
    }

    public static int v(int i9) {
        return S(i9);
    }

    public static int w(int i9, long j9) {
        return O(i9) + x(j9);
    }

    public static int x(long j9) {
        return S(j9);
    }

    static int y(int i9) {
        return Q(i9) + i9;
    }

    static int z(int i9, androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        return O(i9) + B(j9, y9);
    }

    public abstract void A0(int i9, androidx.datastore.preferences.protobuf.J j9);

    public abstract void B0(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f);

    public final void C0(int i9, int i10) {
        k0(i9, i10);
    }

    public final void D0(int i9) {
        l0(i9);
    }

    public final void E0(int i9, long j9) {
        m0(i9, j9);
    }

    public final void F0(long j9) {
        n0(j9);
    }

    public final void G0(int i9, int i10) {
        N0(i9, T(i10));
    }

    public final void H0(int i9) {
        O0(T(i9));
    }

    public final void I0(int i9, long j9) {
        P0(i9, U(j9));
    }

    public final void J0(long j9) {
        Q0(U(j9));
    }

    public abstract void K0(int i9, java.lang.String str);

    public abstract void L0(java.lang.String str);

    public abstract void M0(int i9, int i10);

    public abstract void N0(int i9, int i10);

    public abstract void O0(int i9);

    public abstract void P0(int i9, long j9);

    public abstract void Q0(long j9);

    public abstract void V();

    final void W(java.lang.String str, androidx.datastore.preferences.protobuf.j0.d dVar) {
        f9511c.log(java.util.logging.Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) dVar);
        byte[] bytes = str.getBytes(androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b);
        try {
            O0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new androidx.datastore.preferences.protobuf.AbstractC0818i.c(e9);
        }
    }

    boolean X() {
        return this.f9514b;
    }

    public abstract void Z(byte b9);

    @Override // androidx.datastore.preferences.protobuf.AbstractC0814e
    public abstract void a(byte[] bArr, int i9, int i10);

    public abstract void a0(int i9, boolean z9);

    public final void b0(boolean z9) {
        Z(z9 ? (byte) 1 : (byte) 0);
    }

    public final void c0(byte[] bArr) {
        d0(bArr, 0, bArr.length);
    }

    abstract void d0(byte[] bArr, int i9, int i10);

    public abstract void e0(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f);

    public abstract void f0(androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f);

    public final void g0(int i9, double d9) {
        m0(i9, java.lang.Double.doubleToRawLongBits(d9));
    }

    public final void h0(double d9) {
        n0(java.lang.Double.doubleToRawLongBits(d9));
    }

    public final void i0(int i9, int i10) {
        u0(i9, i10);
    }

    public final void j0(int i9) {
        v0(i9);
    }

    public abstract void k0(int i9, int i10);

    public abstract void l0(int i9);

    public abstract void m0(int i9, long j9);

    public abstract void n0(long j9);

    public final void o0(int i9, float f9) {
        k0(i9, java.lang.Float.floatToRawIntBits(f9));
    }

    public final void p0(float f9) {
        l0(java.lang.Float.floatToRawIntBits(f9));
    }

    public final void q0(int i9, androidx.datastore.preferences.protobuf.J j9) {
        M0(i9, 3);
        s0(j9);
        M0(i9, 4);
    }

    final void r0(int i9, androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        M0(i9, 3);
        t0(j9, y9);
        M0(i9, 4);
    }

    public final void s0(androidx.datastore.preferences.protobuf.J j9) {
        j9.a(this);
    }

    final void t0(androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9) {
        y9.b(j9, this.f9513a);
    }

    public abstract void u0(int i9, int i10);

    public abstract void v0(int i9);

    public final void w0(int i9, long j9) {
        P0(i9, j9);
    }

    public final void x0(long j9) {
        Q0(j9);
    }

    abstract void y0(int i9, androidx.datastore.preferences.protobuf.J j9, androidx.datastore.preferences.protobuf.Y y9);

    public abstract void z0(androidx.datastore.preferences.protobuf.J j9);

    private AbstractC0818i() {
    }
}
