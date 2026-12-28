package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.j0;
import com.appff.haptic.base.Utils;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0480i extends AbstractC0476e {

    /* renamed from: c, reason: collision with root package name */
    private static final Logger f6545c = Logger.getLogger(AbstractC0480i.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f6546d = i0.B();

    /* renamed from: a, reason: collision with root package name */
    C0481j f6547a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6548b;

    /* renamed from: androidx.datastore.preferences.protobuf.i$b */
    private static abstract class b extends AbstractC0480i {

        /* renamed from: e, reason: collision with root package name */
        final byte[] f6549e;

        /* renamed from: f, reason: collision with root package name */
        final int f6550f;

        /* renamed from: g, reason: collision with root package name */
        int f6551g;

        /* renamed from: h, reason: collision with root package name */
        int f6552h;

        b(int i5) {
            super();
            if (i5 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i5, 20)];
            this.f6549e = bArr;
            this.f6550f = bArr.length;
        }

        final void R0(byte b5) {
            byte[] bArr = this.f6549e;
            int i5 = this.f6551g;
            this.f6551g = i5 + 1;
            bArr[i5] = b5;
            this.f6552h++;
        }

        final void S0(int i5) {
            byte[] bArr = this.f6549e;
            int i6 = this.f6551g;
            int i7 = i6 + 1;
            this.f6551g = i7;
            bArr[i6] = (byte) (i5 & Utils.MAX_STRENGTH_VALUE);
            int i8 = i6 + 2;
            this.f6551g = i8;
            bArr[i7] = (byte) ((i5 >> 8) & Utils.MAX_STRENGTH_VALUE);
            int i9 = i6 + 3;
            this.f6551g = i9;
            bArr[i8] = (byte) ((i5 >> 16) & Utils.MAX_STRENGTH_VALUE);
            this.f6551g = i6 + 4;
            bArr[i9] = (byte) ((i5 >> 24) & Utils.MAX_STRENGTH_VALUE);
            this.f6552h += 4;
        }

        final void T0(long j5) {
            byte[] bArr = this.f6549e;
            int i5 = this.f6551g;
            int i6 = i5 + 1;
            this.f6551g = i6;
            bArr[i5] = (byte) (j5 & 255);
            int i7 = i5 + 2;
            this.f6551g = i7;
            bArr[i6] = (byte) ((j5 >> 8) & 255);
            int i8 = i5 + 3;
            this.f6551g = i8;
            bArr[i7] = (byte) ((j5 >> 16) & 255);
            int i9 = i5 + 4;
            this.f6551g = i9;
            bArr[i8] = (byte) (255 & (j5 >> 24));
            int i10 = i5 + 5;
            this.f6551g = i10;
            bArr[i9] = (byte) (((int) (j5 >> 32)) & Utils.MAX_STRENGTH_VALUE);
            int i11 = i5 + 6;
            this.f6551g = i11;
            bArr[i10] = (byte) (((int) (j5 >> 40)) & Utils.MAX_STRENGTH_VALUE);
            int i12 = i5 + 7;
            this.f6551g = i12;
            bArr[i11] = (byte) (((int) (j5 >> 48)) & Utils.MAX_STRENGTH_VALUE);
            this.f6551g = i5 + 8;
            bArr[i12] = (byte) (((int) (j5 >> 56)) & Utils.MAX_STRENGTH_VALUE);
            this.f6552h += 8;
        }

        final void U0(int i5) {
            if (i5 >= 0) {
                W0(i5);
            } else {
                X0(i5);
            }
        }

        final void V0(int i5, int i6) {
            W0(k0.c(i5, i6));
        }

        final void W0(int i5) {
            if (!AbstractC0480i.f6546d) {
                while ((i5 & (-128)) != 0) {
                    byte[] bArr = this.f6549e;
                    int i6 = this.f6551g;
                    this.f6551g = i6 + 1;
                    bArr[i6] = (byte) ((i5 | 128) & Utils.MAX_STRENGTH_VALUE);
                    this.f6552h++;
                    i5 >>>= 7;
                }
                byte[] bArr2 = this.f6549e;
                int i7 = this.f6551g;
                this.f6551g = i7 + 1;
                bArr2[i7] = (byte) i5;
                this.f6552h++;
                return;
            }
            long j5 = this.f6551g;
            while ((i5 & (-128)) != 0) {
                byte[] bArr3 = this.f6549e;
                int i8 = this.f6551g;
                this.f6551g = i8 + 1;
                i0.H(bArr3, i8, (byte) ((i5 | 128) & Utils.MAX_STRENGTH_VALUE));
                i5 >>>= 7;
            }
            byte[] bArr4 = this.f6549e;
            int i9 = this.f6551g;
            this.f6551g = i9 + 1;
            i0.H(bArr4, i9, (byte) i5);
            this.f6552h += (int) (this.f6551g - j5);
        }

        final void X0(long j5) {
            if (!AbstractC0480i.f6546d) {
                while ((j5 & (-128)) != 0) {
                    byte[] bArr = this.f6549e;
                    int i5 = this.f6551g;
                    this.f6551g = i5 + 1;
                    bArr[i5] = (byte) ((((int) j5) | 128) & Utils.MAX_STRENGTH_VALUE);
                    this.f6552h++;
                    j5 >>>= 7;
                }
                byte[] bArr2 = this.f6549e;
                int i6 = this.f6551g;
                this.f6551g = i6 + 1;
                bArr2[i6] = (byte) j5;
                this.f6552h++;
                return;
            }
            long j6 = this.f6551g;
            while ((j5 & (-128)) != 0) {
                byte[] bArr3 = this.f6549e;
                int i7 = this.f6551g;
                this.f6551g = i7 + 1;
                i0.H(bArr3, i7, (byte) ((((int) j5) | 128) & Utils.MAX_STRENGTH_VALUE));
                j5 >>>= 7;
            }
            byte[] bArr4 = this.f6549e;
            int i8 = this.f6551g;
            this.f6551g = i8 + 1;
            i0.H(bArr4, i8, (byte) j5);
            this.f6552h += (int) (this.f6551g - j6);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$c */
    public static class c extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.i$d */
    private static final class d extends b {

        /* renamed from: i, reason: collision with root package name */
        private final OutputStream f6553i;

        d(OutputStream outputStream, int i5) {
            super(i5);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f6553i = outputStream;
        }

        private void Y0() {
            this.f6553i.write(this.f6549e, 0, this.f6551g);
            this.f6551g = 0;
        }

        private void Z0(int i5) {
            if (this.f6550f - this.f6551g < i5) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void A0(int i5, J j5) {
            M0(1, 3);
            N0(2, i5);
            b1(3, j5);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void B0(int i5, AbstractC0477f abstractC0477f) {
            M0(1, 3);
            N0(2, i5);
            e0(3, abstractC0477f);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void K0(int i5, String str) {
            M0(i5, 2);
            L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void L0(String str) {
            int c5;
            try {
                int length = str.length() * 3;
                int Q5 = AbstractC0480i.Q(length);
                int i5 = Q5 + length;
                int i6 = this.f6550f;
                if (i5 > i6) {
                    byte[] bArr = new byte[length];
                    int b5 = j0.b(str, bArr, 0, length);
                    O0(b5);
                    a(bArr, 0, b5);
                    return;
                }
                if (i5 > i6 - this.f6551g) {
                    Y0();
                }
                int Q6 = AbstractC0480i.Q(str.length());
                int i7 = this.f6551g;
                try {
                    if (Q6 == Q5) {
                        int i8 = i7 + Q6;
                        this.f6551g = i8;
                        int b6 = j0.b(str, this.f6549e, i8, this.f6550f - i8);
                        this.f6551g = i7;
                        c5 = (b6 - i7) - Q6;
                        W0(c5);
                        this.f6551g = b6;
                    } else {
                        c5 = j0.c(str);
                        W0(c5);
                        this.f6551g = j0.b(str, this.f6549e, this.f6551g, c5);
                    }
                    this.f6552h += c5;
                } catch (j0.d e5) {
                    this.f6552h -= this.f6551g - i7;
                    this.f6551g = i7;
                    throw e5;
                } catch (ArrayIndexOutOfBoundsException e6) {
                    throw new c(e6);
                }
            } catch (j0.d e7) {
                W(str, e7);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void M0(int i5, int i6) {
            O0(k0.c(i5, i6));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void N0(int i5, int i6) {
            Z0(20);
            V0(i5, 0);
            W0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void O0(int i5) {
            Z0(5);
            W0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void P0(int i5, long j5) {
            Z0(20);
            V0(i5, 0);
            X0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void Q0(long j5) {
            Z0(10);
            X0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void V() {
            if (this.f6551g > 0) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void Z(byte b5) {
            if (this.f6551g == this.f6550f) {
                Y0();
            }
            R0(b5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i, androidx.datastore.preferences.protobuf.AbstractC0476e
        public void a(byte[] bArr, int i5, int i6) {
            a1(bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void a0(int i5, boolean z5) {
            Z0(11);
            V0(i5, 0);
            R0(z5 ? (byte) 1 : (byte) 0);
        }

        public void a1(byte[] bArr, int i5, int i6) {
            int i7 = this.f6550f;
            int i8 = this.f6551g;
            if (i7 - i8 >= i6) {
                System.arraycopy(bArr, i5, this.f6549e, i8, i6);
                this.f6551g += i6;
                this.f6552h += i6;
                return;
            }
            int i9 = i7 - i8;
            System.arraycopy(bArr, i5, this.f6549e, i8, i9);
            int i10 = i5 + i9;
            int i11 = i6 - i9;
            this.f6551g = this.f6550f;
            this.f6552h += i9;
            Y0();
            if (i11 <= this.f6550f) {
                System.arraycopy(bArr, i10, this.f6549e, 0, i11);
                this.f6551g = i11;
            } else {
                this.f6553i.write(bArr, i10, i11);
            }
            this.f6552h += i11;
        }

        public void b1(int i5, J j5) {
            M0(i5, 2);
            z0(j5);
        }

        void c1(J j5, Y y5) {
            O0(((AbstractC0472a) j5).c(y5));
            y5.b(j5, this.f6547a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void d0(byte[] bArr, int i5, int i6) {
            O0(i6);
            a1(bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void e0(int i5, AbstractC0477f abstractC0477f) {
            M0(i5, 2);
            f0(abstractC0477f);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void f0(AbstractC0477f abstractC0477f) {
            O0(abstractC0477f.size());
            abstractC0477f.v(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void k0(int i5, int i6) {
            Z0(14);
            V0(i5, 5);
            S0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void l0(int i5) {
            Z0(4);
            S0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void m0(int i5, long j5) {
            Z0(18);
            V0(i5, 1);
            T0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void n0(long j5) {
            Z0(8);
            T0(j5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void u0(int i5, int i6) {
            Z0(20);
            V0(i5, 0);
            U0(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void v0(int i5) {
            if (i5 >= 0) {
                O0(i5);
            } else {
                Q0(i5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        void y0(int i5, J j5, Y y5) {
            M0(i5, 2);
            c1(j5, y5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0480i
        public void z0(J j5) {
            O0(j5.getSerializedSize());
            j5.a(this);
        }
    }

    public static int A(J j5) {
        return y(j5.getSerializedSize());
    }

    static int B(J j5, Y y5) {
        return y(((AbstractC0472a) j5).c(y5));
    }

    static int C(int i5) {
        return i5 > 4096 ? Utils.CONTINUOUS_EVENT : i5;
    }

    public static int D(int i5, AbstractC0477f abstractC0477f) {
        return (O(1) * 2) + P(2, i5) + f(3, abstractC0477f);
    }

    public static int E(int i5, int i6) {
        return O(i5) + F(i6);
    }

    public static int F(int i5) {
        return 4;
    }

    public static int G(int i5, long j5) {
        return O(i5) + H(j5);
    }

    public static int H(long j5) {
        return 8;
    }

    public static int I(int i5, int i6) {
        return O(i5) + J(i6);
    }

    public static int J(int i5) {
        return Q(T(i5));
    }

    public static int K(int i5, long j5) {
        return O(i5) + L(j5);
    }

    public static int L(long j5) {
        return S(U(j5));
    }

    public static int M(int i5, String str) {
        return O(i5) + N(str);
    }

    public static int N(String str) {
        int length;
        try {
            length = j0.c(str);
        } catch (j0.d unused) {
            length = str.getBytes(AbstractC0491u.f6714b).length;
        }
        return y(length);
    }

    public static int O(int i5) {
        return Q(k0.c(i5, 0));
    }

    public static int P(int i5, int i6) {
        return O(i5) + Q(i6);
    }

    public static int Q(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public static int R(int i5, long j5) {
        return O(i5) + S(j5);
    }

    public static int S(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    public static int T(int i5) {
        return (i5 >> 31) ^ (i5 << 1);
    }

    public static long U(long j5) {
        return (j5 >> 63) ^ (j5 << 1);
    }

    public static AbstractC0480i Y(OutputStream outputStream, int i5) {
        return new d(outputStream, i5);
    }

    public static int c(int i5, boolean z5) {
        return O(i5) + d(z5);
    }

    public static int d(boolean z5) {
        return 1;
    }

    public static int e(byte[] bArr) {
        return y(bArr.length);
    }

    public static int f(int i5, AbstractC0477f abstractC0477f) {
        return O(i5) + g(abstractC0477f);
    }

    public static int g(AbstractC0477f abstractC0477f) {
        return y(abstractC0477f.size());
    }

    public static int h(int i5, double d5) {
        return O(i5) + i(d5);
    }

    public static int i(double d5) {
        return 8;
    }

    public static int j(int i5, int i6) {
        return O(i5) + k(i6);
    }

    public static int k(int i5) {
        return v(i5);
    }

    public static int l(int i5, int i6) {
        return O(i5) + m(i6);
    }

    public static int m(int i5) {
        return 4;
    }

    public static int n(int i5, long j5) {
        return O(i5) + o(j5);
    }

    public static int o(long j5) {
        return 8;
    }

    public static int p(int i5, float f5) {
        return O(i5) + q(f5);
    }

    public static int q(float f5) {
        return 4;
    }

    static int r(int i5, J j5, Y y5) {
        return (O(i5) * 2) + t(j5, y5);
    }

    public static int s(J j5) {
        return j5.getSerializedSize();
    }

    static int t(J j5, Y y5) {
        return ((AbstractC0472a) j5).c(y5);
    }

    public static int u(int i5, int i6) {
        return O(i5) + v(i6);
    }

    public static int v(int i5) {
        return S(i5);
    }

    public static int w(int i5, long j5) {
        return O(i5) + x(j5);
    }

    public static int x(long j5) {
        return S(j5);
    }

    static int y(int i5) {
        return Q(i5) + i5;
    }

    static int z(int i5, J j5, Y y5) {
        return O(i5) + B(j5, y5);
    }

    public abstract void A0(int i5, J j5);

    public abstract void B0(int i5, AbstractC0477f abstractC0477f);

    public final void C0(int i5, int i6) {
        k0(i5, i6);
    }

    public final void D0(int i5) {
        l0(i5);
    }

    public final void E0(int i5, long j5) {
        m0(i5, j5);
    }

    public final void F0(long j5) {
        n0(j5);
    }

    public final void G0(int i5, int i6) {
        N0(i5, T(i6));
    }

    public final void H0(int i5) {
        O0(T(i5));
    }

    public final void I0(int i5, long j5) {
        P0(i5, U(j5));
    }

    public final void J0(long j5) {
        Q0(U(j5));
    }

    public abstract void K0(int i5, String str);

    public abstract void L0(String str);

    public abstract void M0(int i5, int i6);

    public abstract void N0(int i5, int i6);

    public abstract void O0(int i5);

    public abstract void P0(int i5, long j5);

    public abstract void Q0(long j5);

    public abstract void V();

    final void W(String str, j0.d dVar) {
        f6545c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(AbstractC0491u.f6714b);
        try {
            O0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e5) {
            throw new c(e5);
        }
    }

    boolean X() {
        return this.f6548b;
    }

    public abstract void Z(byte b5);

    @Override // androidx.datastore.preferences.protobuf.AbstractC0476e
    public abstract void a(byte[] bArr, int i5, int i6);

    public abstract void a0(int i5, boolean z5);

    public final void b0(boolean z5) {
        Z(z5 ? (byte) 1 : (byte) 0);
    }

    public final void c0(byte[] bArr) {
        d0(bArr, 0, bArr.length);
    }

    abstract void d0(byte[] bArr, int i5, int i6);

    public abstract void e0(int i5, AbstractC0477f abstractC0477f);

    public abstract void f0(AbstractC0477f abstractC0477f);

    public final void g0(int i5, double d5) {
        m0(i5, Double.doubleToRawLongBits(d5));
    }

    public final void h0(double d5) {
        n0(Double.doubleToRawLongBits(d5));
    }

    public final void i0(int i5, int i6) {
        u0(i5, i6);
    }

    public final void j0(int i5) {
        v0(i5);
    }

    public abstract void k0(int i5, int i6);

    public abstract void l0(int i5);

    public abstract void m0(int i5, long j5);

    public abstract void n0(long j5);

    public final void o0(int i5, float f5) {
        k0(i5, Float.floatToRawIntBits(f5));
    }

    public final void p0(float f5) {
        l0(Float.floatToRawIntBits(f5));
    }

    public final void q0(int i5, J j5) {
        M0(i5, 3);
        s0(j5);
        M0(i5, 4);
    }

    final void r0(int i5, J j5, Y y5) {
        M0(i5, 3);
        t0(j5, y5);
        M0(i5, 4);
    }

    public final void s0(J j5) {
        j5.a(this);
    }

    final void t0(J j5, Y y5) {
        y5.b(j5, this.f6547a);
    }

    public abstract void u0(int i5, int i6);

    public abstract void v0(int i5);

    public final void w0(int i5, long j5) {
        P0(i5, j5);
    }

    public final void x0(long j5) {
        Q0(j5);
    }

    abstract void y0(int i5, J j5, Y y5);

    public abstract void z0(J j5);

    private AbstractC0480i() {
    }
}
