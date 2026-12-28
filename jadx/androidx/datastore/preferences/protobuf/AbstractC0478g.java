package androidx.datastore.preferences.protobuf;

import com.appff.haptic.base.Utils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0478g {

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f6511f = 100;

    /* renamed from: a, reason: collision with root package name */
    int f6512a;

    /* renamed from: b, reason: collision with root package name */
    int f6513b;

    /* renamed from: c, reason: collision with root package name */
    int f6514c;

    /* renamed from: d, reason: collision with root package name */
    C0479h f6515d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6516e;

    /* renamed from: androidx.datastore.preferences.protobuf.g$b */
    private static final class b extends AbstractC0478g {

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f6517g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f6518h;

        /* renamed from: i, reason: collision with root package name */
        private int f6519i;

        /* renamed from: j, reason: collision with root package name */
        private int f6520j;

        /* renamed from: k, reason: collision with root package name */
        private int f6521k;

        /* renamed from: l, reason: collision with root package name */
        private int f6522l;

        /* renamed from: m, reason: collision with root package name */
        private int f6523m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f6524n;

        /* renamed from: o, reason: collision with root package name */
        private int f6525o;

        private void O() {
            int i5 = this.f6519i + this.f6520j;
            this.f6519i = i5;
            int i6 = i5 - this.f6522l;
            int i7 = this.f6525o;
            if (i6 <= i7) {
                this.f6520j = 0;
                return;
            }
            int i8 = i6 - i7;
            this.f6520j = i8;
            this.f6519i = i5 - i8;
        }

        private void Q() {
            if (this.f6519i - this.f6521k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() {
            for (int i5 = 0; i5 < 10; i5++) {
                byte[] bArr = this.f6517g;
                int i6 = this.f6521k;
                this.f6521k = i6 + 1;
                if (bArr[i6] >= 0) {
                    return;
                }
            }
            throw C0492v.f();
        }

        private void S() {
            for (int i5 = 0; i5 < 10; i5++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw C0492v.f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public String A() {
            int L5 = L();
            if (L5 > 0) {
                int i5 = this.f6519i;
                int i6 = this.f6521k;
                if (L5 <= i5 - i6) {
                    String str = new String(this.f6517g, i6, L5, AbstractC0491u.f6714b);
                    this.f6521k += L5;
                    return str;
                }
            }
            if (L5 == 0) {
                return "";
            }
            if (L5 < 0) {
                throw C0492v.g();
            }
            throw C0492v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public String B() {
            int L5 = L();
            if (L5 > 0) {
                int i5 = this.f6519i;
                int i6 = this.f6521k;
                if (L5 <= i5 - i6) {
                    String a5 = j0.a(this.f6517g, i6, L5);
                    this.f6521k += L5;
                    return a5;
                }
            }
            if (L5 == 0) {
                return "";
            }
            if (L5 <= 0) {
                throw C0492v.g();
            }
            throw C0492v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int C() {
            if (f()) {
                this.f6523m = 0;
                return 0;
            }
            int L5 = L();
            this.f6523m = L5;
            if (k0.a(L5) != 0) {
                return this.f6523m;
            }
            throw C0492v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int D() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long E() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean F(int i5) {
            int b5 = k0.b(i5);
            if (b5 == 0) {
                Q();
                return true;
            }
            if (b5 == 1) {
                P(8);
                return true;
            }
            if (b5 == 2) {
                P(L());
                return true;
            }
            if (b5 == 3) {
                G();
                a(k0.c(k0.a(i5), 4));
                return true;
            }
            if (b5 == 4) {
                return false;
            }
            if (b5 != 5) {
                throw C0492v.e();
            }
            P(4);
            return true;
        }

        public byte H() {
            int i5 = this.f6521k;
            if (i5 == this.f6519i) {
                throw C0492v.m();
            }
            byte[] bArr = this.f6517g;
            this.f6521k = i5 + 1;
            return bArr[i5];
        }

        public byte[] I(int i5) {
            if (i5 > 0) {
                int i6 = this.f6519i;
                int i7 = this.f6521k;
                if (i5 <= i6 - i7) {
                    int i8 = i5 + i7;
                    this.f6521k = i8;
                    return Arrays.copyOfRange(this.f6517g, i7, i8);
                }
            }
            if (i5 > 0) {
                throw C0492v.m();
            }
            if (i5 == 0) {
                return AbstractC0491u.f6716d;
            }
            throw C0492v.g();
        }

        public int J() {
            int i5 = this.f6521k;
            if (this.f6519i - i5 < 4) {
                throw C0492v.m();
            }
            byte[] bArr = this.f6517g;
            this.f6521k = i5 + 4;
            return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
        }

        public long K() {
            int i5 = this.f6521k;
            if (this.f6519i - i5 < 8) {
                throw C0492v.m();
            }
            byte[] bArr = this.f6517g;
            this.f6521k = i5 + 8;
            return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
        }

        public int L() {
            int i5;
            int i6 = this.f6521k;
            int i7 = this.f6519i;
            if (i7 != i6) {
                byte[] bArr = this.f6517g;
                int i8 = i6 + 1;
                byte b5 = bArr[i6];
                if (b5 >= 0) {
                    this.f6521k = i8;
                    return b5;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b5;
                    if (i10 < 0) {
                        i5 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            i5 = i12 ^ 16256;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                i5 = (-2080896) ^ i14;
                            } else {
                                i11 = i6 + 5;
                                byte b6 = bArr[i13];
                                int i15 = (i14 ^ (b6 << 28)) ^ 266354560;
                                if (b6 < 0) {
                                    i13 = i6 + 6;
                                    if (bArr[i11] < 0) {
                                        i11 = i6 + 7;
                                        if (bArr[i13] < 0) {
                                            i13 = i6 + 8;
                                            if (bArr[i11] < 0) {
                                                i11 = i6 + 9;
                                                if (bArr[i13] < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i9 = i16;
                                                        i5 = i15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i5 = i15;
                                }
                                i5 = i15;
                            }
                            i9 = i13;
                        }
                        i9 = i11;
                    }
                    this.f6521k = i9;
                    return i5;
                }
            }
            return (int) N();
        }

        public long M() {
            long j5;
            long j6;
            long j7;
            long j8;
            int i5 = this.f6521k;
            int i6 = this.f6519i;
            if (i6 != i5) {
                byte[] bArr = this.f6517g;
                int i7 = i5 + 1;
                byte b5 = bArr[i5];
                if (b5 >= 0) {
                    this.f6521k = i7;
                    return b5;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b5;
                    if (i9 < 0) {
                        j5 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            j5 = i11 ^ 16256;
                            i8 = i10;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                j8 = (-2080896) ^ i13;
                            } else {
                                long j9 = i13;
                                i8 = i5 + 5;
                                long j10 = j9 ^ (bArr[i12] << 28);
                                if (j10 >= 0) {
                                    j7 = 266354560;
                                } else {
                                    i12 = i5 + 6;
                                    long j11 = j10 ^ (bArr[i8] << 35);
                                    if (j11 < 0) {
                                        j6 = -34093383808L;
                                    } else {
                                        i8 = i5 + 7;
                                        j10 = j11 ^ (bArr[i12] << 42);
                                        if (j10 >= 0) {
                                            j7 = 4363953127296L;
                                        } else {
                                            i12 = i5 + 8;
                                            j11 = j10 ^ (bArr[i8] << 49);
                                            if (j11 < 0) {
                                                j6 = -558586000294016L;
                                            } else {
                                                i8 = i5 + 9;
                                                long j12 = (j11 ^ (bArr[i12] << 56)) ^ 71499008037633920L;
                                                if (j12 < 0) {
                                                    int i14 = i5 + 10;
                                                    if (bArr[i8] >= 0) {
                                                        i8 = i14;
                                                    }
                                                }
                                                j5 = j12;
                                            }
                                        }
                                    }
                                    j8 = j6 ^ j11;
                                }
                                j5 = j7 ^ j10;
                            }
                            i8 = i12;
                            j5 = j8;
                        }
                    }
                    this.f6521k = i8;
                    return j5;
                }
            }
            return N();
        }

        long N() {
            long j5 = 0;
            for (int i5 = 0; i5 < 64; i5 += 7) {
                j5 |= (r3 & Byte.MAX_VALUE) << i5;
                if ((H() & 128) == 0) {
                    return j5;
                }
            }
            throw C0492v.f();
        }

        public void P(int i5) {
            if (i5 >= 0) {
                int i6 = this.f6519i;
                int i7 = this.f6521k;
                if (i5 <= i6 - i7) {
                    this.f6521k = i7 + i5;
                    return;
                }
            }
            if (i5 >= 0) {
                throw C0492v.m();
            }
            throw C0492v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public void a(int i5) {
            if (this.f6523m != i5) {
                throw C0492v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int e() {
            return this.f6521k - this.f6522l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean f() {
            return this.f6521k == this.f6519i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public void l(int i5) {
            this.f6525o = i5;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int m(int i5) {
            if (i5 < 0) {
                throw C0492v.g();
            }
            int e5 = i5 + e();
            if (e5 < 0) {
                throw C0492v.h();
            }
            int i6 = this.f6525o;
            if (e5 > i6) {
                throw C0492v.m();
            }
            this.f6525o = e5;
            O();
            return i6;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean n() {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public AbstractC0477f o() {
            int L5 = L();
            if (L5 > 0) {
                int i5 = this.f6519i;
                int i6 = this.f6521k;
                if (L5 <= i5 - i6) {
                    AbstractC0477f u5 = (this.f6518h && this.f6524n) ? AbstractC0477f.u(this.f6517g, i6, L5) : AbstractC0477f.g(this.f6517g, i6, L5);
                    this.f6521k += L5;
                    return u5;
                }
            }
            return L5 == 0 ? AbstractC0477f.f6500b : AbstractC0477f.t(I(L5));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public double p() {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int q() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int r() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long s() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public float t() {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int u() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long v() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int w() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long x() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int y() {
            return AbstractC0478g.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long z() {
            return AbstractC0478g.d(M());
        }

        private b(byte[] bArr, int i5, int i6, boolean z5) {
            super();
            this.f6525o = Integer.MAX_VALUE;
            this.f6517g = bArr;
            this.f6519i = i6 + i5;
            this.f6521k = i5;
            this.f6522l = i5;
            this.f6518h = z5;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.g$c */
    private static final class c extends AbstractC0478g {

        /* renamed from: g, reason: collision with root package name */
        private final InputStream f6526g;

        /* renamed from: h, reason: collision with root package name */
        private final byte[] f6527h;

        /* renamed from: i, reason: collision with root package name */
        private int f6528i;

        /* renamed from: j, reason: collision with root package name */
        private int f6529j;

        /* renamed from: k, reason: collision with root package name */
        private int f6530k;

        /* renamed from: l, reason: collision with root package name */
        private int f6531l;

        /* renamed from: m, reason: collision with root package name */
        private int f6532m;

        /* renamed from: n, reason: collision with root package name */
        private int f6533n;

        private static int H(InputStream inputStream) {
            try {
                return inputStream.available();
            } catch (C0492v e5) {
                e5.j();
                throw e5;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i5, int i6) {
            try {
                return inputStream.read(bArr, i5, i6);
            } catch (C0492v e5) {
                e5.j();
                throw e5;
            }
        }

        private AbstractC0477f J(int i5) {
            byte[] M5 = M(i5);
            if (M5 != null) {
                return AbstractC0477f.f(M5);
            }
            int i6 = this.f6530k;
            int i7 = this.f6528i;
            int i8 = i7 - i6;
            this.f6532m += i7;
            this.f6530k = 0;
            this.f6528i = 0;
            List<byte[]> N5 = N(i5 - i8);
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f6527h, i6, bArr, 0, i8);
            for (byte[] bArr2 : N5) {
                System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
                i8 += bArr2.length;
            }
            return AbstractC0477f.t(bArr);
        }

        private byte[] L(int i5, boolean z5) {
            byte[] M5 = M(i5);
            if (M5 != null) {
                return z5 ? (byte[]) M5.clone() : M5;
            }
            int i6 = this.f6530k;
            int i7 = this.f6528i;
            int i8 = i7 - i6;
            this.f6532m += i7;
            this.f6530k = 0;
            this.f6528i = 0;
            List<byte[]> N5 = N(i5 - i8);
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f6527h, i6, bArr, 0, i8);
            for (byte[] bArr2 : N5) {
                System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
                i8 += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i5) {
            if (i5 == 0) {
                return AbstractC0491u.f6716d;
            }
            if (i5 < 0) {
                throw C0492v.g();
            }
            int i6 = this.f6532m;
            int i7 = this.f6530k;
            int i8 = i6 + i7 + i5;
            if (i8 - this.f6514c > 0) {
                throw C0492v.l();
            }
            int i9 = this.f6533n;
            if (i8 > i9) {
                W((i9 - i6) - i7);
                throw C0492v.m();
            }
            int i10 = this.f6528i - i7;
            int i11 = i5 - i10;
            if (i11 >= 4096 && i11 > H(this.f6526g)) {
                return null;
            }
            byte[] bArr = new byte[i5];
            System.arraycopy(this.f6527h, this.f6530k, bArr, 0, i10);
            this.f6532m += this.f6528i;
            this.f6530k = 0;
            this.f6528i = 0;
            while (i10 < i5) {
                int I5 = I(this.f6526g, bArr, i10, i5 - i10);
                if (I5 == -1) {
                    throw C0492v.m();
                }
                this.f6532m += I5;
                i10 += I5;
            }
            return bArr;
        }

        private List N(int i5) {
            ArrayList arrayList = new ArrayList();
            while (i5 > 0) {
                int min = Math.min(i5, Utils.CONTINUOUS_EVENT);
                byte[] bArr = new byte[min];
                int i6 = 0;
                while (i6 < min) {
                    int read = this.f6526g.read(bArr, i6, min - i6);
                    if (read == -1) {
                        throw C0492v.m();
                    }
                    this.f6532m += read;
                    i6 += read;
                }
                i5 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i5 = this.f6528i + this.f6529j;
            this.f6528i = i5;
            int i6 = this.f6532m + i5;
            int i7 = this.f6533n;
            if (i6 <= i7) {
                this.f6529j = 0;
                return;
            }
            int i8 = i6 - i7;
            this.f6529j = i8;
            this.f6528i = i5 - i8;
        }

        private void U(int i5) {
            if (b0(i5)) {
                return;
            }
            if (i5 <= (this.f6514c - this.f6532m) - this.f6530k) {
                throw C0492v.m();
            }
            throw C0492v.l();
        }

        private static long V(InputStream inputStream, long j5) {
            try {
                return inputStream.skip(j5);
            } catch (C0492v e5) {
                e5.j();
                throw e5;
            }
        }

        private void X(int i5) {
            if (i5 < 0) {
                throw C0492v.g();
            }
            int i6 = this.f6532m;
            int i7 = this.f6530k;
            int i8 = i6 + i7 + i5;
            int i9 = this.f6533n;
            if (i8 > i9) {
                W((i9 - i6) - i7);
                throw C0492v.m();
            }
            this.f6532m = i6 + i7;
            int i10 = this.f6528i - i7;
            this.f6528i = 0;
            this.f6530k = 0;
            while (i10 < i5) {
                try {
                    long j5 = i5 - i10;
                    long V5 = V(this.f6526g, j5);
                    if (V5 < 0 || V5 > j5) {
                        throw new IllegalStateException(this.f6526g.getClass() + "#skip returned invalid result: " + V5 + "\nThe InputStream implementation is buggy.");
                    }
                    if (V5 == 0) {
                        break;
                    } else {
                        i10 += (int) V5;
                    }
                } finally {
                    this.f6532m += i10;
                    T();
                }
            }
            if (i10 >= i5) {
                return;
            }
            int i11 = this.f6528i;
            int i12 = i11 - this.f6530k;
            this.f6530k = i11;
            U(1);
            while (true) {
                int i13 = i5 - i12;
                int i14 = this.f6528i;
                if (i13 <= i14) {
                    this.f6530k = i13;
                    return;
                } else {
                    i12 += i14;
                    this.f6530k = i14;
                    U(1);
                }
            }
        }

        private void Y() {
            if (this.f6528i - this.f6530k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() {
            for (int i5 = 0; i5 < 10; i5++) {
                byte[] bArr = this.f6527h;
                int i6 = this.f6530k;
                this.f6530k = i6 + 1;
                if (bArr[i6] >= 0) {
                    return;
                }
            }
            throw C0492v.f();
        }

        private void a0() {
            for (int i5 = 0; i5 < 10; i5++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw C0492v.f();
        }

        private boolean b0(int i5) {
            int i6 = this.f6530k;
            int i7 = i6 + i5;
            int i8 = this.f6528i;
            if (i7 <= i8) {
                throw new IllegalStateException("refillBuffer() called when " + i5 + " bytes were already available in buffer");
            }
            int i9 = this.f6514c;
            int i10 = this.f6532m;
            if (i5 > (i9 - i10) - i6 || i10 + i6 + i5 > this.f6533n) {
                return false;
            }
            if (i6 > 0) {
                if (i8 > i6) {
                    byte[] bArr = this.f6527h;
                    System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
                }
                this.f6532m += i6;
                this.f6528i -= i6;
                this.f6530k = 0;
            }
            InputStream inputStream = this.f6526g;
            byte[] bArr2 = this.f6527h;
            int i11 = this.f6528i;
            int I5 = I(inputStream, bArr2, i11, Math.min(bArr2.length - i11, (this.f6514c - this.f6532m) - i11));
            if (I5 == 0 || I5 < -1 || I5 > this.f6527h.length) {
                throw new IllegalStateException(this.f6526g.getClass() + "#read(byte[]) returned invalid result: " + I5 + "\nThe InputStream implementation is buggy.");
            }
            if (I5 <= 0) {
                return false;
            }
            this.f6528i += I5;
            T();
            if (this.f6528i >= i5) {
                return true;
            }
            return b0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public String A() {
            int Q5 = Q();
            if (Q5 > 0) {
                int i5 = this.f6528i;
                int i6 = this.f6530k;
                if (Q5 <= i5 - i6) {
                    String str = new String(this.f6527h, i6, Q5, AbstractC0491u.f6714b);
                    this.f6530k += Q5;
                    return str;
                }
            }
            if (Q5 == 0) {
                return "";
            }
            if (Q5 < 0) {
                throw C0492v.g();
            }
            if (Q5 > this.f6528i) {
                return new String(L(Q5, false), AbstractC0491u.f6714b);
            }
            U(Q5);
            String str2 = new String(this.f6527h, this.f6530k, Q5, AbstractC0491u.f6714b);
            this.f6530k += Q5;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public String B() {
            byte[] L5;
            int Q5 = Q();
            int i5 = this.f6530k;
            int i6 = this.f6528i;
            if (Q5 <= i6 - i5 && Q5 > 0) {
                L5 = this.f6527h;
                this.f6530k = i5 + Q5;
            } else {
                if (Q5 == 0) {
                    return "";
                }
                if (Q5 < 0) {
                    throw C0492v.g();
                }
                i5 = 0;
                if (Q5 <= i6) {
                    U(Q5);
                    L5 = this.f6527h;
                    this.f6530k = Q5;
                } else {
                    L5 = L(Q5, false);
                }
            }
            return j0.a(L5, i5, Q5);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int C() {
            if (f()) {
                this.f6531l = 0;
                return 0;
            }
            int Q5 = Q();
            this.f6531l = Q5;
            if (k0.a(Q5) != 0) {
                return this.f6531l;
            }
            throw C0492v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int D() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long E() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean F(int i5) {
            int b5 = k0.b(i5);
            if (b5 == 0) {
                Y();
                return true;
            }
            if (b5 == 1) {
                W(8);
                return true;
            }
            if (b5 == 2) {
                W(Q());
                return true;
            }
            if (b5 == 3) {
                G();
                a(k0.c(k0.a(i5), 4));
                return true;
            }
            if (b5 == 4) {
                return false;
            }
            if (b5 != 5) {
                throw C0492v.e();
            }
            W(4);
            return true;
        }

        public byte K() {
            if (this.f6530k == this.f6528i) {
                U(1);
            }
            byte[] bArr = this.f6527h;
            int i5 = this.f6530k;
            this.f6530k = i5 + 1;
            return bArr[i5];
        }

        public int O() {
            int i5 = this.f6530k;
            if (this.f6528i - i5 < 4) {
                U(4);
                i5 = this.f6530k;
            }
            byte[] bArr = this.f6527h;
            this.f6530k = i5 + 4;
            return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
        }

        public long P() {
            int i5 = this.f6530k;
            if (this.f6528i - i5 < 8) {
                U(8);
                i5 = this.f6530k;
            }
            byte[] bArr = this.f6527h;
            this.f6530k = i5 + 8;
            return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
        }

        public int Q() {
            int i5;
            int i6 = this.f6530k;
            int i7 = this.f6528i;
            if (i7 != i6) {
                byte[] bArr = this.f6527h;
                int i8 = i6 + 1;
                byte b5 = bArr[i6];
                if (b5 >= 0) {
                    this.f6530k = i8;
                    return b5;
                }
                if (i7 - i8 >= 9) {
                    int i9 = i6 + 2;
                    int i10 = (bArr[i8] << 7) ^ b5;
                    if (i10 < 0) {
                        i5 = i10 ^ (-128);
                    } else {
                        int i11 = i6 + 3;
                        int i12 = (bArr[i9] << 14) ^ i10;
                        if (i12 >= 0) {
                            i5 = i12 ^ 16256;
                        } else {
                            int i13 = i6 + 4;
                            int i14 = i12 ^ (bArr[i11] << 21);
                            if (i14 < 0) {
                                i5 = (-2080896) ^ i14;
                            } else {
                                i11 = i6 + 5;
                                byte b6 = bArr[i13];
                                int i15 = (i14 ^ (b6 << 28)) ^ 266354560;
                                if (b6 < 0) {
                                    i13 = i6 + 6;
                                    if (bArr[i11] < 0) {
                                        i11 = i6 + 7;
                                        if (bArr[i13] < 0) {
                                            i13 = i6 + 8;
                                            if (bArr[i11] < 0) {
                                                i11 = i6 + 9;
                                                if (bArr[i13] < 0) {
                                                    int i16 = i6 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i9 = i16;
                                                        i5 = i15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i5 = i15;
                                }
                                i5 = i15;
                            }
                            i9 = i13;
                        }
                        i9 = i11;
                    }
                    this.f6530k = i9;
                    return i5;
                }
            }
            return (int) S();
        }

        public long R() {
            long j5;
            long j6;
            long j7;
            long j8;
            int i5 = this.f6530k;
            int i6 = this.f6528i;
            if (i6 != i5) {
                byte[] bArr = this.f6527h;
                int i7 = i5 + 1;
                byte b5 = bArr[i5];
                if (b5 >= 0) {
                    this.f6530k = i7;
                    return b5;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b5;
                    if (i9 < 0) {
                        j5 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            j5 = i11 ^ 16256;
                            i8 = i10;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                j8 = (-2080896) ^ i13;
                            } else {
                                long j9 = i13;
                                i8 = i5 + 5;
                                long j10 = j9 ^ (bArr[i12] << 28);
                                if (j10 >= 0) {
                                    j7 = 266354560;
                                } else {
                                    i12 = i5 + 6;
                                    long j11 = j10 ^ (bArr[i8] << 35);
                                    if (j11 < 0) {
                                        j6 = -34093383808L;
                                    } else {
                                        i8 = i5 + 7;
                                        j10 = j11 ^ (bArr[i12] << 42);
                                        if (j10 >= 0) {
                                            j7 = 4363953127296L;
                                        } else {
                                            i12 = i5 + 8;
                                            j11 = j10 ^ (bArr[i8] << 49);
                                            if (j11 < 0) {
                                                j6 = -558586000294016L;
                                            } else {
                                                i8 = i5 + 9;
                                                long j12 = (j11 ^ (bArr[i12] << 56)) ^ 71499008037633920L;
                                                if (j12 < 0) {
                                                    int i14 = i5 + 10;
                                                    if (bArr[i8] >= 0) {
                                                        i8 = i14;
                                                    }
                                                }
                                                j5 = j12;
                                            }
                                        }
                                    }
                                    j8 = j6 ^ j11;
                                }
                                j5 = j7 ^ j10;
                            }
                            i8 = i12;
                            j5 = j8;
                        }
                    }
                    this.f6530k = i8;
                    return j5;
                }
            }
            return S();
        }

        long S() {
            long j5 = 0;
            for (int i5 = 0; i5 < 64; i5 += 7) {
                j5 |= (r3 & Byte.MAX_VALUE) << i5;
                if ((K() & 128) == 0) {
                    return j5;
                }
            }
            throw C0492v.f();
        }

        public void W(int i5) {
            int i6 = this.f6528i;
            int i7 = this.f6530k;
            if (i5 > i6 - i7 || i5 < 0) {
                X(i5);
            } else {
                this.f6530k = i7 + i5;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public void a(int i5) {
            if (this.f6531l != i5) {
                throw C0492v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int e() {
            return this.f6532m + this.f6530k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean f() {
            return this.f6530k == this.f6528i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public void l(int i5) {
            this.f6533n = i5;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int m(int i5) {
            if (i5 < 0) {
                throw C0492v.g();
            }
            int i6 = i5 + this.f6532m + this.f6530k;
            if (i6 < 0) {
                throw C0492v.h();
            }
            int i7 = this.f6533n;
            if (i6 > i7) {
                throw C0492v.m();
            }
            this.f6533n = i6;
            T();
            return i7;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public boolean n() {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public AbstractC0477f o() {
            int Q5 = Q();
            int i5 = this.f6528i;
            int i6 = this.f6530k;
            if (Q5 <= i5 - i6 && Q5 > 0) {
                AbstractC0477f g5 = AbstractC0477f.g(this.f6527h, i6, Q5);
                this.f6530k += Q5;
                return g5;
            }
            if (Q5 == 0) {
                return AbstractC0477f.f6500b;
            }
            if (Q5 >= 0) {
                return J(Q5);
            }
            throw C0492v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public double p() {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int q() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int r() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long s() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public float t() {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int u() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long v() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int w() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long x() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public int y() {
            return AbstractC0478g.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0478g
        public long z() {
            return AbstractC0478g.d(R());
        }

        private c(InputStream inputStream, int i5) {
            super();
            this.f6533n = Integer.MAX_VALUE;
            AbstractC0491u.b(inputStream, "input");
            this.f6526g = inputStream;
            this.f6527h = new byte[i5];
            this.f6528i = 0;
            this.f6530k = 0;
            this.f6532m = 0;
        }
    }

    public static int c(int i5) {
        return (-(i5 & 1)) ^ (i5 >>> 1);
    }

    public static long d(long j5) {
        return (-(j5 & 1)) ^ (j5 >>> 1);
    }

    public static AbstractC0478g g(InputStream inputStream) {
        return h(inputStream, Utils.CONTINUOUS_EVENT);
    }

    public static AbstractC0478g h(InputStream inputStream, int i5) {
        if (i5 > 0) {
            return inputStream == null ? i(AbstractC0491u.f6716d) : new c(inputStream, i5);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static AbstractC0478g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static AbstractC0478g j(byte[] bArr, int i5, int i6) {
        return k(bArr, i5, i6, false);
    }

    static AbstractC0478g k(byte[] bArr, int i5, int i6, boolean z5) {
        b bVar = new b(bArr, i5, i6, z5);
        try {
            bVar.m(i6);
            return bVar;
        } catch (C0492v e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i5);

    public void G() {
        int C5;
        do {
            C5 = C();
            if (C5 == 0) {
                return;
            }
            b();
            this.f6512a++;
            this.f6512a--;
        } while (F(C5));
    }

    public abstract void a(int i5);

    public void b() {
        if (this.f6512a >= this.f6513b) {
            throw C0492v.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i5);

    public abstract int m(int i5);

    public abstract boolean n();

    public abstract AbstractC0477f o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();

    private AbstractC0478g() {
        this.f6513b = f6511f;
        this.f6514c = Integer.MAX_VALUE;
        this.f6516e = false;
    }
}
