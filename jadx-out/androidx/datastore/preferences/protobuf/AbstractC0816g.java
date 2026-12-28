package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0816g {

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f9477f = 100;

    /* renamed from: a, reason: collision with root package name */
    int f9478a;

    /* renamed from: b, reason: collision with root package name */
    int f9479b;

    /* renamed from: c, reason: collision with root package name */
    int f9480c;

    /* renamed from: d, reason: collision with root package name */
    androidx.datastore.preferences.protobuf.C0817h f9481d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9482e;

    /* renamed from: androidx.datastore.preferences.protobuf.g$b */
    private static final class b extends androidx.datastore.preferences.protobuf.AbstractC0816g {

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f9483g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f9484h;

        /* renamed from: i, reason: collision with root package name */
        private int f9485i;

        /* renamed from: j, reason: collision with root package name */
        private int f9486j;

        /* renamed from: k, reason: collision with root package name */
        private int f9487k;

        /* renamed from: l, reason: collision with root package name */
        private int f9488l;

        /* renamed from: m, reason: collision with root package name */
        private int f9489m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f9490n;

        /* renamed from: o, reason: collision with root package name */
        private int f9491o;

        private void O() {
            int i9 = this.f9485i + this.f9486j;
            this.f9485i = i9;
            int i10 = i9 - this.f9488l;
            int i11 = this.f9491o;
            if (i10 <= i11) {
                this.f9486j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f9486j = i12;
            this.f9485i = i9 - i12;
        }

        private void Q() {
            if (this.f9485i - this.f9487k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f9483g;
                int i10 = this.f9487k;
                this.f9487k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        private void S() {
            for (int i9 = 0; i9 < 10; i9++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public java.lang.String A() {
            int L9 = L();
            if (L9 > 0) {
                int i9 = this.f9485i;
                int i10 = this.f9487k;
                if (L9 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.f9483g, i10, L9, androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b);
                    this.f9487k += L9;
                    return str;
                }
            }
            if (L9 == 0) {
                return "";
            }
            if (L9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            throw androidx.datastore.preferences.protobuf.C0830v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public java.lang.String B() {
            int L9 = L();
            if (L9 > 0) {
                int i9 = this.f9485i;
                int i10 = this.f9487k;
                if (L9 <= i9 - i10) {
                    java.lang.String a9 = androidx.datastore.preferences.protobuf.j0.a(this.f9483g, i10, L9);
                    this.f9487k += L9;
                    return a9;
                }
            }
            if (L9 == 0) {
                return "";
            }
            if (L9 <= 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            throw androidx.datastore.preferences.protobuf.C0830v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int C() {
            if (f()) {
                this.f9489m = 0;
                return 0;
            }
            int L9 = L();
            this.f9489m = L9;
            if (androidx.datastore.preferences.protobuf.k0.a(L9) != 0) {
                return this.f9489m;
            }
            throw androidx.datastore.preferences.protobuf.C0830v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int D() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long E() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean F(int i9) {
            int b9 = androidx.datastore.preferences.protobuf.k0.b(i9);
            if (b9 == 0) {
                Q();
                return true;
            }
            if (b9 == 1) {
                P(8);
                return true;
            }
            if (b9 == 2) {
                P(L());
                return true;
            }
            if (b9 == 3) {
                G();
                a(androidx.datastore.preferences.protobuf.k0.c(androidx.datastore.preferences.protobuf.k0.a(i9), 4));
                return true;
            }
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw androidx.datastore.preferences.protobuf.C0830v.e();
            }
            P(4);
            return true;
        }

        public byte H() {
            int i9 = this.f9487k;
            if (i9 == this.f9485i) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            byte[] bArr = this.f9483g;
            this.f9487k = i9 + 1;
            return bArr[i9];
        }

        public byte[] I(int i9) {
            if (i9 > 0) {
                int i10 = this.f9485i;
                int i11 = this.f9487k;
                if (i9 <= i10 - i11) {
                    int i12 = i9 + i11;
                    this.f9487k = i12;
                    return java.util.Arrays.copyOfRange(this.f9483g, i11, i12);
                }
            }
            if (i9 > 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            if (i9 == 0) {
                return androidx.datastore.preferences.protobuf.AbstractC0829u.f9682d;
            }
            throw androidx.datastore.preferences.protobuf.C0830v.g();
        }

        public int J() {
            int i9 = this.f9487k;
            if (this.f9485i - i9 < 4) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            byte[] bArr = this.f9483g;
            this.f9487k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        public long K() {
            int i9 = this.f9487k;
            if (this.f9485i - i9 < 8) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            byte[] bArr = this.f9483g;
            this.f9487k = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        public int L() {
            int i9;
            int i10 = this.f9487k;
            int i11 = this.f9485i;
            if (i11 != i10) {
                byte[] bArr = this.f9483g;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f9487k = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.f9487k = i13;
                    return i9;
                }
            }
            return (int) N();
        }

        public long M() {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.f9487k;
            int i10 = this.f9485i;
            if (i10 != i9) {
                byte[] bArr = this.f9483g;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f9487k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                j12 = (-2080896) ^ i17;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (bArr[i16] << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    i16 = i9 + 6;
                                    long j15 = j14 ^ (bArr[i12] << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (bArr[i16] << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i16 = i9 + 8;
                                            j15 = j14 ^ (bArr[i12] << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (bArr[i16] << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i18 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i18;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j12 = j10 ^ j15;
                                }
                                j9 = j11 ^ j14;
                            }
                            i12 = i16;
                            j9 = j12;
                        }
                    }
                    this.f9487k = i12;
                    return j9;
                }
            }
            return N();
        }

        long N() {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((H() & 128) == 0) {
                    return j9;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        public void P(int i9) {
            if (i9 >= 0) {
                int i10 = this.f9485i;
                int i11 = this.f9487k;
                if (i9 <= i10 - i11) {
                    this.f9487k = i11 + i9;
                    return;
                }
            }
            if (i9 >= 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            throw androidx.datastore.preferences.protobuf.C0830v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public void a(int i9) {
            if (this.f9489m != i9) {
                throw androidx.datastore.preferences.protobuf.C0830v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int e() {
            return this.f9487k - this.f9488l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean f() {
            return this.f9487k == this.f9485i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public void l(int i9) {
            this.f9491o = i9;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int m(int i9) {
            if (i9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            int e9 = i9 + e();
            if (e9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.h();
            }
            int i10 = this.f9491o;
            if (e9 > i10) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            this.f9491o = e9;
            O();
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean n() {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public androidx.datastore.preferences.protobuf.AbstractC0815f o() {
            int L9 = L();
            if (L9 > 0) {
                int i9 = this.f9485i;
                int i10 = this.f9487k;
                if (L9 <= i9 - i10) {
                    androidx.datastore.preferences.protobuf.AbstractC0815f u9 = (this.f9484h && this.f9490n) ? androidx.datastore.preferences.protobuf.AbstractC0815f.u(this.f9483g, i10, L9) : androidx.datastore.preferences.protobuf.AbstractC0815f.g(this.f9483g, i10, L9);
                    this.f9487k += L9;
                    return u9;
                }
            }
            return L9 == 0 ? androidx.datastore.preferences.protobuf.AbstractC0815f.f9466b : androidx.datastore.preferences.protobuf.AbstractC0815f.t(I(L9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public double p() {
            return java.lang.Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int q() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int r() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long s() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public float t() {
            return java.lang.Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int u() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long v() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int w() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long x() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int y() {
            return androidx.datastore.preferences.protobuf.AbstractC0816g.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long z() {
            return androidx.datastore.preferences.protobuf.AbstractC0816g.d(M());
        }

        private b(byte[] bArr, int i9, int i10, boolean z9) {
            super();
            this.f9491o = com.google.protobuf.Reader.READ_DONE;
            this.f9483g = bArr;
            this.f9485i = i10 + i9;
            this.f9487k = i9;
            this.f9488l = i9;
            this.f9484h = z9;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.g$c */
    private static final class c extends androidx.datastore.preferences.protobuf.AbstractC0816g {

        /* renamed from: g, reason: collision with root package name */
        private final java.io.InputStream f9492g;

        /* renamed from: h, reason: collision with root package name */
        private final byte[] f9493h;

        /* renamed from: i, reason: collision with root package name */
        private int f9494i;

        /* renamed from: j, reason: collision with root package name */
        private int f9495j;

        /* renamed from: k, reason: collision with root package name */
        private int f9496k;

        /* renamed from: l, reason: collision with root package name */
        private int f9497l;

        /* renamed from: m, reason: collision with root package name */
        private int f9498m;

        /* renamed from: n, reason: collision with root package name */
        private int f9499n;

        private static int H(java.io.InputStream inputStream) {
            try {
                return inputStream.available();
            } catch (androidx.datastore.preferences.protobuf.C0830v e9) {
                e9.j();
                throw e9;
            }
        }

        private static int I(java.io.InputStream inputStream, byte[] bArr, int i9, int i10) {
            try {
                return inputStream.read(bArr, i9, i10);
            } catch (androidx.datastore.preferences.protobuf.C0830v e9) {
                e9.j();
                throw e9;
            }
        }

        private androidx.datastore.preferences.protobuf.AbstractC0815f J(int i9) {
            byte[] M9 = M(i9);
            if (M9 != null) {
                return androidx.datastore.preferences.protobuf.AbstractC0815f.f(M9);
            }
            int i10 = this.f9496k;
            int i11 = this.f9494i;
            int i12 = i11 - i10;
            this.f9498m += i11;
            this.f9496k = 0;
            this.f9494i = 0;
            java.util.List<byte[]> N9 = N(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f9493h, i10, bArr, 0, i12);
            for (byte[] bArr2 : N9) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return androidx.datastore.preferences.protobuf.AbstractC0815f.t(bArr);
        }

        private byte[] L(int i9, boolean z9) {
            byte[] M9 = M(i9);
            if (M9 != null) {
                return z9 ? (byte[]) M9.clone() : M9;
            }
            int i10 = this.f9496k;
            int i11 = this.f9494i;
            int i12 = i11 - i10;
            this.f9498m += i11;
            this.f9496k = 0;
            this.f9494i = 0;
            java.util.List<byte[]> N9 = N(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f9493h, i10, bArr, 0, i12);
            for (byte[] bArr2 : N9) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i9) {
            if (i9 == 0) {
                return androidx.datastore.preferences.protobuf.AbstractC0829u.f9682d;
            }
            if (i9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            int i10 = this.f9498m;
            int i11 = this.f9496k;
            int i12 = i10 + i11 + i9;
            if (i12 - this.f9480c > 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.l();
            }
            int i13 = this.f9499n;
            if (i12 > i13) {
                W((i13 - i10) - i11);
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            int i14 = this.f9494i - i11;
            int i15 = i9 - i14;
            if (i15 >= 4096 && i15 > H(this.f9492g)) {
                return null;
            }
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f9493h, this.f9496k, bArr, 0, i14);
            this.f9498m += this.f9494i;
            this.f9496k = 0;
            this.f9494i = 0;
            while (i14 < i9) {
                int I9 = I(this.f9492g, bArr, i14, i9 - i14);
                if (I9 == -1) {
                    throw androidx.datastore.preferences.protobuf.C0830v.m();
                }
                this.f9498m += I9;
                i14 += I9;
            }
            return bArr;
        }

        private java.util.List N(int i9) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (i9 > 0) {
                int min = java.lang.Math.min(i9, 4096);
                byte[] bArr = new byte[min];
                int i10 = 0;
                while (i10 < min) {
                    int read = this.f9492g.read(bArr, i10, min - i10);
                    if (read == -1) {
                        throw androidx.datastore.preferences.protobuf.C0830v.m();
                    }
                    this.f9498m += read;
                    i10 += read;
                }
                i9 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i9 = this.f9494i + this.f9495j;
            this.f9494i = i9;
            int i10 = this.f9498m + i9;
            int i11 = this.f9499n;
            if (i10 <= i11) {
                this.f9495j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f9495j = i12;
            this.f9494i = i9 - i12;
        }

        private void U(int i9) {
            if (b0(i9)) {
                return;
            }
            if (i9 <= (this.f9480c - this.f9498m) - this.f9496k) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            throw androidx.datastore.preferences.protobuf.C0830v.l();
        }

        private static long V(java.io.InputStream inputStream, long j9) {
            try {
                return inputStream.skip(j9);
            } catch (androidx.datastore.preferences.protobuf.C0830v e9) {
                e9.j();
                throw e9;
            }
        }

        private void X(int i9) {
            if (i9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            int i10 = this.f9498m;
            int i11 = this.f9496k;
            int i12 = i10 + i11 + i9;
            int i13 = this.f9499n;
            if (i12 > i13) {
                W((i13 - i10) - i11);
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            this.f9498m = i10 + i11;
            int i14 = this.f9494i - i11;
            this.f9494i = 0;
            this.f9496k = 0;
            while (i14 < i9) {
                try {
                    long j9 = i9 - i14;
                    long V8 = V(this.f9492g, j9);
                    if (V8 < 0 || V8 > j9) {
                        throw new java.lang.IllegalStateException(this.f9492g.getClass() + "#skip returned invalid result: " + V8 + "\nThe InputStream implementation is buggy.");
                    }
                    if (V8 == 0) {
                        break;
                    } else {
                        i14 += (int) V8;
                    }
                } finally {
                    this.f9498m += i14;
                    T();
                }
            }
            if (i14 >= i9) {
                return;
            }
            int i15 = this.f9494i;
            int i16 = i15 - this.f9496k;
            this.f9496k = i15;
            U(1);
            while (true) {
                int i17 = i9 - i16;
                int i18 = this.f9494i;
                if (i17 <= i18) {
                    this.f9496k = i17;
                    return;
                } else {
                    i16 += i18;
                    this.f9496k = i18;
                    U(1);
                }
            }
        }

        private void Y() {
            if (this.f9494i - this.f9496k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f9493h;
                int i10 = this.f9496k;
                this.f9496k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        private void a0() {
            for (int i9 = 0; i9 < 10; i9++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        private boolean b0(int i9) {
            int i10 = this.f9496k;
            int i11 = i10 + i9;
            int i12 = this.f9494i;
            if (i11 <= i12) {
                throw new java.lang.IllegalStateException("refillBuffer() called when " + i9 + " bytes were already available in buffer");
            }
            int i13 = this.f9480c;
            int i14 = this.f9498m;
            if (i9 > (i13 - i14) - i10 || i14 + i10 + i9 > this.f9499n) {
                return false;
            }
            if (i10 > 0) {
                if (i12 > i10) {
                    byte[] bArr = this.f9493h;
                    java.lang.System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f9498m += i10;
                this.f9494i -= i10;
                this.f9496k = 0;
            }
            java.io.InputStream inputStream = this.f9492g;
            byte[] bArr2 = this.f9493h;
            int i15 = this.f9494i;
            int I9 = I(inputStream, bArr2, i15, java.lang.Math.min(bArr2.length - i15, (this.f9480c - this.f9498m) - i15));
            if (I9 == 0 || I9 < -1 || I9 > this.f9493h.length) {
                throw new java.lang.IllegalStateException(this.f9492g.getClass() + "#read(byte[]) returned invalid result: " + I9 + "\nThe InputStream implementation is buggy.");
            }
            if (I9 <= 0) {
                return false;
            }
            this.f9494i += I9;
            T();
            if (this.f9494i >= i9) {
                return true;
            }
            return b0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public java.lang.String A() {
            int Q8 = Q();
            if (Q8 > 0) {
                int i9 = this.f9494i;
                int i10 = this.f9496k;
                if (Q8 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.f9493h, i10, Q8, androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b);
                    this.f9496k += Q8;
                    return str;
                }
            }
            if (Q8 == 0) {
                return "";
            }
            if (Q8 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            if (Q8 > this.f9494i) {
                return new java.lang.String(L(Q8, false), androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b);
            }
            U(Q8);
            java.lang.String str2 = new java.lang.String(this.f9493h, this.f9496k, Q8, androidx.datastore.preferences.protobuf.AbstractC0829u.f9680b);
            this.f9496k += Q8;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public java.lang.String B() {
            byte[] L9;
            int Q8 = Q();
            int i9 = this.f9496k;
            int i10 = this.f9494i;
            if (Q8 <= i10 - i9 && Q8 > 0) {
                L9 = this.f9493h;
                this.f9496k = i9 + Q8;
            } else {
                if (Q8 == 0) {
                    return "";
                }
                if (Q8 < 0) {
                    throw androidx.datastore.preferences.protobuf.C0830v.g();
                }
                i9 = 0;
                if (Q8 <= i10) {
                    U(Q8);
                    L9 = this.f9493h;
                    this.f9496k = Q8;
                } else {
                    L9 = L(Q8, false);
                }
            }
            return androidx.datastore.preferences.protobuf.j0.a(L9, i9, Q8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int C() {
            if (f()) {
                this.f9497l = 0;
                return 0;
            }
            int Q8 = Q();
            this.f9497l = Q8;
            if (androidx.datastore.preferences.protobuf.k0.a(Q8) != 0) {
                return this.f9497l;
            }
            throw androidx.datastore.preferences.protobuf.C0830v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int D() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long E() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean F(int i9) {
            int b9 = androidx.datastore.preferences.protobuf.k0.b(i9);
            if (b9 == 0) {
                Y();
                return true;
            }
            if (b9 == 1) {
                W(8);
                return true;
            }
            if (b9 == 2) {
                W(Q());
                return true;
            }
            if (b9 == 3) {
                G();
                a(androidx.datastore.preferences.protobuf.k0.c(androidx.datastore.preferences.protobuf.k0.a(i9), 4));
                return true;
            }
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw androidx.datastore.preferences.protobuf.C0830v.e();
            }
            W(4);
            return true;
        }

        public byte K() {
            if (this.f9496k == this.f9494i) {
                U(1);
            }
            byte[] bArr = this.f9493h;
            int i9 = this.f9496k;
            this.f9496k = i9 + 1;
            return bArr[i9];
        }

        public int O() {
            int i9 = this.f9496k;
            if (this.f9494i - i9 < 4) {
                U(4);
                i9 = this.f9496k;
            }
            byte[] bArr = this.f9493h;
            this.f9496k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        public long P() {
            int i9 = this.f9496k;
            if (this.f9494i - i9 < 8) {
                U(8);
                i9 = this.f9496k;
            }
            byte[] bArr = this.f9493h;
            this.f9496k = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        public int Q() {
            int i9;
            int i10 = this.f9496k;
            int i11 = this.f9494i;
            if (i11 != i10) {
                byte[] bArr = this.f9493h;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f9496k = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.f9496k = i13;
                    return i9;
                }
            }
            return (int) S();
        }

        public long R() {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.f9496k;
            int i10 = this.f9494i;
            if (i10 != i9) {
                byte[] bArr = this.f9493h;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f9496k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                j12 = (-2080896) ^ i17;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (bArr[i16] << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    i16 = i9 + 6;
                                    long j15 = j14 ^ (bArr[i12] << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (bArr[i16] << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i16 = i9 + 8;
                                            j15 = j14 ^ (bArr[i12] << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (bArr[i16] << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i18 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i18;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j12 = j10 ^ j15;
                                }
                                j9 = j11 ^ j14;
                            }
                            i12 = i16;
                            j9 = j12;
                        }
                    }
                    this.f9496k = i12;
                    return j9;
                }
            }
            return S();
        }

        long S() {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((K() & 128) == 0) {
                    return j9;
                }
            }
            throw androidx.datastore.preferences.protobuf.C0830v.f();
        }

        public void W(int i9) {
            int i10 = this.f9494i;
            int i11 = this.f9496k;
            if (i9 > i10 - i11 || i9 < 0) {
                X(i9);
            } else {
                this.f9496k = i11 + i9;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public void a(int i9) {
            if (this.f9497l != i9) {
                throw androidx.datastore.preferences.protobuf.C0830v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int e() {
            return this.f9498m + this.f9496k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean f() {
            return this.f9496k == this.f9494i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public void l(int i9) {
            this.f9499n = i9;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int m(int i9) {
            if (i9 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.g();
            }
            int i10 = i9 + this.f9498m + this.f9496k;
            if (i10 < 0) {
                throw androidx.datastore.preferences.protobuf.C0830v.h();
            }
            int i11 = this.f9499n;
            if (i10 > i11) {
                throw androidx.datastore.preferences.protobuf.C0830v.m();
            }
            this.f9499n = i10;
            T();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public boolean n() {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public androidx.datastore.preferences.protobuf.AbstractC0815f o() {
            int Q8 = Q();
            int i9 = this.f9494i;
            int i10 = this.f9496k;
            if (Q8 <= i9 - i10 && Q8 > 0) {
                androidx.datastore.preferences.protobuf.AbstractC0815f g9 = androidx.datastore.preferences.protobuf.AbstractC0815f.g(this.f9493h, i10, Q8);
                this.f9496k += Q8;
                return g9;
            }
            if (Q8 == 0) {
                return androidx.datastore.preferences.protobuf.AbstractC0815f.f9466b;
            }
            if (Q8 >= 0) {
                return J(Q8);
            }
            throw androidx.datastore.preferences.protobuf.C0830v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public double p() {
            return java.lang.Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int q() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int r() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long s() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public float t() {
            return java.lang.Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int u() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long v() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int w() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long x() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public int y() {
            return androidx.datastore.preferences.protobuf.AbstractC0816g.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0816g
        public long z() {
            return androidx.datastore.preferences.protobuf.AbstractC0816g.d(R());
        }

        private c(java.io.InputStream inputStream, int i9) {
            super();
            this.f9499n = com.google.protobuf.Reader.READ_DONE;
            androidx.datastore.preferences.protobuf.AbstractC0829u.b(inputStream, "input");
            this.f9492g = inputStream;
            this.f9493h = new byte[i9];
            this.f9494i = 0;
            this.f9496k = 0;
            this.f9498m = 0;
        }
    }

    public static int c(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    public static long d(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0816g g(java.io.InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0816g h(java.io.InputStream inputStream, int i9) {
        if (i9 > 0) {
            return inputStream == null ? i(androidx.datastore.preferences.protobuf.AbstractC0829u.f9682d) : new androidx.datastore.preferences.protobuf.AbstractC0816g.c(inputStream, i9);
        }
        throw new java.lang.IllegalArgumentException("bufferSize must be > 0");
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0816g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static androidx.datastore.preferences.protobuf.AbstractC0816g j(byte[] bArr, int i9, int i10) {
        return k(bArr, i9, i10, false);
    }

    static androidx.datastore.preferences.protobuf.AbstractC0816g k(byte[] bArr, int i9, int i10, boolean z9) {
        androidx.datastore.preferences.protobuf.AbstractC0816g.b bVar = new androidx.datastore.preferences.protobuf.AbstractC0816g.b(bArr, i9, i10, z9);
        try {
            bVar.m(i10);
            return bVar;
        } catch (androidx.datastore.preferences.protobuf.C0830v e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public abstract java.lang.String A();

    public abstract java.lang.String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i9);

    public void G() {
        int C9;
        do {
            C9 = C();
            if (C9 == 0) {
                return;
            }
            b();
            this.f9478a++;
            this.f9478a--;
        } while (F(C9));
    }

    public abstract void a(int i9);

    public void b() {
        if (this.f9478a >= this.f9479b) {
            throw androidx.datastore.preferences.protobuf.C0830v.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i9);

    public abstract int m(int i9);

    public abstract boolean n();

    public abstract androidx.datastore.preferences.protobuf.AbstractC0815f o();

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

    private AbstractC0816g() {
        this.f9479b = f9477f;
        this.f9480c = com.google.protobuf.Reader.READ_DONE;
        this.f9482e = false;
    }
}
