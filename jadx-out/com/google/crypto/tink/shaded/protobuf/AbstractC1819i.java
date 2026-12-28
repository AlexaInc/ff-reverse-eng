package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1819i {

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f21594f = 100;

    /* renamed from: a, reason: collision with root package name */
    int f21595a;

    /* renamed from: b, reason: collision with root package name */
    int f21596b;

    /* renamed from: c, reason: collision with root package name */
    int f21597c;

    /* renamed from: d, reason: collision with root package name */
    com.google.crypto.tink.shaded.protobuf.C1820j f21598d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f21599e;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    private static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1819i {

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f21600g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f21601h;

        /* renamed from: i, reason: collision with root package name */
        private int f21602i;

        /* renamed from: j, reason: collision with root package name */
        private int f21603j;

        /* renamed from: k, reason: collision with root package name */
        private int f21604k;

        /* renamed from: l, reason: collision with root package name */
        private int f21605l;

        /* renamed from: m, reason: collision with root package name */
        private int f21606m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f21607n;

        /* renamed from: o, reason: collision with root package name */
        private int f21608o;

        private void M() {
            int i9 = this.f21602i + this.f21603j;
            this.f21602i = i9;
            int i10 = i9 - this.f21605l;
            int i11 = this.f21608o;
            if (i10 <= i11) {
                this.f21603j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f21603j = i12;
            this.f21602i = i9 - i12;
        }

        private void P() {
            if (this.f21602i - this.f21604k >= 10) {
                Q();
            } else {
                R();
            }
        }

        private void Q() {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f21600g;
                int i10 = this.f21604k;
                this.f21604k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        private void R() {
            for (int i9 = 0; i9 < 10; i9++) {
                if (F() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public java.lang.String A() {
            int J9 = J();
            if (J9 > 0) {
                int i9 = this.f21602i;
                int i10 = this.f21604k;
                if (J9 <= i9 - i10) {
                    java.lang.String e9 = com.google.crypto.tink.shaded.protobuf.p0.e(this.f21600g, i10, J9);
                    this.f21604k += J9;
                    return e9;
                }
            }
            if (J9 == 0) {
                return "";
            }
            if (J9 <= 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            throw com.google.crypto.tink.shaded.protobuf.A.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int B() {
            if (e()) {
                this.f21606m = 0;
                return 0;
            }
            int J9 = J();
            this.f21606m = J9;
            if (com.google.crypto.tink.shaded.protobuf.q0.a(J9) != 0) {
                return this.f21606m;
            }
            throw com.google.crypto.tink.shaded.protobuf.A.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int C() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long D() {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean E(int i9) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(i9);
            if (b9 == 0) {
                P();
                return true;
            }
            if (b9 == 1) {
                O(8);
                return true;
            }
            if (b9 == 2) {
                O(J());
                return true;
            }
            if (b9 == 3) {
                N();
                a(com.google.crypto.tink.shaded.protobuf.q0.c(com.google.crypto.tink.shaded.protobuf.q0.a(i9), 4));
                return true;
            }
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            O(4);
            return true;
        }

        public byte F() {
            int i9 = this.f21604k;
            if (i9 == this.f21602i) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            byte[] bArr = this.f21600g;
            this.f21604k = i9 + 1;
            return bArr[i9];
        }

        public byte[] G(int i9) {
            if (i9 > 0) {
                int i10 = this.f21602i;
                int i11 = this.f21604k;
                if (i9 <= i10 - i11) {
                    int i12 = i9 + i11;
                    this.f21604k = i12;
                    return java.util.Arrays.copyOfRange(this.f21600g, i11, i12);
                }
            }
            if (i9 > 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            if (i9 == 0) {
                return com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21800d;
            }
            throw com.google.crypto.tink.shaded.protobuf.A.g();
        }

        public int H() {
            int i9 = this.f21604k;
            if (this.f21602i - i9 < 4) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            byte[] bArr = this.f21600g;
            this.f21604k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        public long I() {
            int i9 = this.f21604k;
            if (this.f21602i - i9 < 8) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            byte[] bArr = this.f21600g;
            this.f21604k = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        public int J() {
            int i9;
            int i10 = this.f21604k;
            int i11 = this.f21602i;
            if (i11 != i10) {
                byte[] bArr = this.f21600g;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f21604k = i12;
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
                    this.f21604k = i13;
                    return i9;
                }
            }
            return (int) L();
        }

        public long K() {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.f21604k;
            int i10 = this.f21602i;
            if (i10 != i9) {
                byte[] bArr = this.f21600g;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f21604k = i11;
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
                    this.f21604k = i12;
                    return j9;
                }
            }
            return L();
        }

        long L() {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((F() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        public void N() {
            int B9;
            do {
                B9 = B();
                if (B9 == 0) {
                    return;
                }
            } while (E(B9));
        }

        public void O(int i9) {
            if (i9 >= 0) {
                int i10 = this.f21602i;
                int i11 = this.f21604k;
                if (i9 <= i10 - i11) {
                    this.f21604k = i11 + i9;
                    return;
                }
            }
            if (i9 >= 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            throw com.google.crypto.tink.shaded.protobuf.A.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public void a(int i9) {
            if (this.f21606m != i9) {
                throw com.google.crypto.tink.shaded.protobuf.A.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int d() {
            return this.f21604k - this.f21605l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean e() {
            return this.f21604k == this.f21602i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public void k(int i9) {
            this.f21608o = i9;
            M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int l(int i9) {
            if (i9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            int d9 = i9 + d();
            if (d9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.h();
            }
            int i10 = this.f21608o;
            if (d9 > i10) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            this.f21608o = d9;
            M();
            return i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean m() {
            return K() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public com.google.crypto.tink.shaded.protobuf.AbstractC1818h n() {
            int J9 = J();
            if (J9 > 0) {
                int i9 = this.f21602i;
                int i10 = this.f21604k;
                if (J9 <= i9 - i10) {
                    com.google.crypto.tink.shaded.protobuf.AbstractC1818h A9 = (this.f21601h && this.f21607n) ? com.google.crypto.tink.shaded.protobuf.AbstractC1818h.A(this.f21600g, i10, J9) : com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g(this.f21600g, i10, J9);
                    this.f21604k += J9;
                    return A9;
                }
            }
            return J9 == 0 ? com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b : com.google.crypto.tink.shaded.protobuf.AbstractC1818h.z(G(J9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public double o() {
            return java.lang.Double.longBitsToDouble(I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int p() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int q() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long r() {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public float s() {
            return java.lang.Float.intBitsToFloat(H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int t() {
            return J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long u() {
            return K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int v() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long w() {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int x() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1819i.b(J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long y() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1819i.c(K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public java.lang.String z() {
            int J9 = J();
            if (J9 > 0) {
                int i9 = this.f21602i;
                int i10 = this.f21604k;
                if (J9 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.f21600g, i10, J9, com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
                    this.f21604k += J9;
                    return str;
                }
            }
            if (J9 == 0) {
                return "";
            }
            if (J9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            throw com.google.crypto.tink.shaded.protobuf.A.m();
        }

        private b(byte[] bArr, int i9, int i10, boolean z9) {
            super();
            this.f21608o = com.google.protobuf.Reader.READ_DONE;
            this.f21600g = bArr;
            this.f21602i = i10 + i9;
            this.f21604k = i9;
            this.f21605l = i9;
            this.f21601h = z9;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    private static final class c extends com.google.crypto.tink.shaded.protobuf.AbstractC1819i {

        /* renamed from: g, reason: collision with root package name */
        private final java.io.InputStream f21609g;

        /* renamed from: h, reason: collision with root package name */
        private final byte[] f21610h;

        /* renamed from: i, reason: collision with root package name */
        private int f21611i;

        /* renamed from: j, reason: collision with root package name */
        private int f21612j;

        /* renamed from: k, reason: collision with root package name */
        private int f21613k;

        /* renamed from: l, reason: collision with root package name */
        private int f21614l;

        /* renamed from: m, reason: collision with root package name */
        private int f21615m;

        /* renamed from: n, reason: collision with root package name */
        private int f21616n;

        private static int F(java.io.InputStream inputStream) {
            try {
                return inputStream.available();
            } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
                e9.j();
                throw e9;
            }
        }

        private static int G(java.io.InputStream inputStream, byte[] bArr, int i9, int i10) {
            try {
                return inputStream.read(bArr, i9, i10);
            } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
                e9.j();
                throw e9;
            }
        }

        private com.google.crypto.tink.shaded.protobuf.AbstractC1818h H(int i9) {
            byte[] K9 = K(i9);
            if (K9 != null) {
                return com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f(K9);
            }
            int i10 = this.f21613k;
            int i11 = this.f21611i;
            int i12 = i11 - i10;
            this.f21615m += i11;
            this.f21613k = 0;
            this.f21611i = 0;
            java.util.List<byte[]> L9 = L(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f21610h, i10, bArr, 0, i12);
            for (byte[] bArr2 : L9) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return com.google.crypto.tink.shaded.protobuf.AbstractC1818h.z(bArr);
        }

        private byte[] J(int i9, boolean z9) {
            byte[] K9 = K(i9);
            if (K9 != null) {
                return z9 ? (byte[]) K9.clone() : K9;
            }
            int i10 = this.f21613k;
            int i11 = this.f21611i;
            int i12 = i11 - i10;
            this.f21615m += i11;
            this.f21613k = 0;
            this.f21611i = 0;
            java.util.List<byte[]> L9 = L(i9 - i12);
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f21610h, i10, bArr, 0, i12);
            for (byte[] bArr2 : L9) {
                java.lang.System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
                i12 += bArr2.length;
            }
            return bArr;
        }

        private byte[] K(int i9) {
            if (i9 == 0) {
                return com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21800d;
            }
            if (i9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            int i10 = this.f21615m;
            int i11 = this.f21613k;
            int i12 = i10 + i11 + i9;
            if (i12 - this.f21597c > 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.l();
            }
            int i13 = this.f21616n;
            if (i12 > i13) {
                V((i13 - i10) - i11);
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            int i14 = this.f21611i - i11;
            int i15 = i9 - i14;
            if (i15 >= 4096 && i15 > F(this.f21609g)) {
                return null;
            }
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(this.f21610h, this.f21613k, bArr, 0, i14);
            this.f21615m += this.f21611i;
            this.f21613k = 0;
            this.f21611i = 0;
            while (i14 < i9) {
                int G9 = G(this.f21609g, bArr, i14, i9 - i14);
                if (G9 == -1) {
                    throw com.google.crypto.tink.shaded.protobuf.A.m();
                }
                this.f21615m += G9;
                i14 += G9;
            }
            return bArr;
        }

        private java.util.List L(int i9) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (i9 > 0) {
                int min = java.lang.Math.min(i9, 4096);
                byte[] bArr = new byte[min];
                int i10 = 0;
                while (i10 < min) {
                    int read = this.f21609g.read(bArr, i10, min - i10);
                    if (read == -1) {
                        throw com.google.crypto.tink.shaded.protobuf.A.m();
                    }
                    this.f21615m += read;
                    i10 += read;
                }
                i9 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void R() {
            int i9 = this.f21611i + this.f21612j;
            this.f21611i = i9;
            int i10 = this.f21615m + i9;
            int i11 = this.f21616n;
            if (i10 <= i11) {
                this.f21612j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f21612j = i12;
            this.f21611i = i9 - i12;
        }

        private void S(int i9) {
            if (a0(i9)) {
                return;
            }
            if (i9 <= (this.f21597c - this.f21615m) - this.f21613k) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            throw com.google.crypto.tink.shaded.protobuf.A.l();
        }

        private static long T(java.io.InputStream inputStream, long j9) {
            try {
                return inputStream.skip(j9);
            } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
                e9.j();
                throw e9;
            }
        }

        private void W(int i9) {
            if (i9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            int i10 = this.f21615m;
            int i11 = this.f21613k;
            int i12 = i10 + i11 + i9;
            int i13 = this.f21616n;
            if (i12 > i13) {
                V((i13 - i10) - i11);
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            this.f21615m = i10 + i11;
            int i14 = this.f21611i - i11;
            this.f21611i = 0;
            this.f21613k = 0;
            while (i14 < i9) {
                try {
                    long j9 = i9 - i14;
                    long T8 = T(this.f21609g, j9);
                    if (T8 < 0 || T8 > j9) {
                        throw new java.lang.IllegalStateException(this.f21609g.getClass() + "#skip returned invalid result: " + T8 + "\nThe InputStream implementation is buggy.");
                    }
                    if (T8 == 0) {
                        break;
                    } else {
                        i14 += (int) T8;
                    }
                } finally {
                    this.f21615m += i14;
                    R();
                }
            }
            if (i14 >= i9) {
                return;
            }
            int i15 = this.f21611i;
            int i16 = i15 - this.f21613k;
            this.f21613k = i15;
            S(1);
            while (true) {
                int i17 = i9 - i16;
                int i18 = this.f21611i;
                if (i17 <= i18) {
                    this.f21613k = i17;
                    return;
                } else {
                    i16 += i18;
                    this.f21613k = i18;
                    S(1);
                }
            }
        }

        private void X() {
            if (this.f21611i - this.f21613k >= 10) {
                Y();
            } else {
                Z();
            }
        }

        private void Y() {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f21610h;
                int i10 = this.f21613k;
                this.f21613k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        private void Z() {
            for (int i9 = 0; i9 < 10; i9++) {
                if (I() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        private boolean a0(int i9) {
            int i10 = this.f21613k;
            int i11 = i10 + i9;
            int i12 = this.f21611i;
            if (i11 <= i12) {
                throw new java.lang.IllegalStateException("refillBuffer() called when " + i9 + " bytes were already available in buffer");
            }
            int i13 = this.f21597c;
            int i14 = this.f21615m;
            if (i9 > (i13 - i14) - i10 || i14 + i10 + i9 > this.f21616n) {
                return false;
            }
            if (i10 > 0) {
                if (i12 > i10) {
                    byte[] bArr = this.f21610h;
                    java.lang.System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f21615m += i10;
                this.f21611i -= i10;
                this.f21613k = 0;
            }
            java.io.InputStream inputStream = this.f21609g;
            byte[] bArr2 = this.f21610h;
            int i15 = this.f21611i;
            int G9 = G(inputStream, bArr2, i15, java.lang.Math.min(bArr2.length - i15, (this.f21597c - this.f21615m) - i15));
            if (G9 == 0 || G9 < -1 || G9 > this.f21610h.length) {
                throw new java.lang.IllegalStateException(this.f21609g.getClass() + "#read(byte[]) returned invalid result: " + G9 + "\nThe InputStream implementation is buggy.");
            }
            if (G9 <= 0) {
                return false;
            }
            this.f21611i += G9;
            R();
            if (this.f21611i >= i9) {
                return true;
            }
            return a0(i9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public java.lang.String A() {
            byte[] J9;
            int O9 = O();
            int i9 = this.f21613k;
            int i10 = this.f21611i;
            if (O9 <= i10 - i9 && O9 > 0) {
                J9 = this.f21610h;
                this.f21613k = i9 + O9;
            } else {
                if (O9 == 0) {
                    return "";
                }
                i9 = 0;
                if (O9 <= i10) {
                    S(O9);
                    J9 = this.f21610h;
                    this.f21613k = O9;
                } else {
                    J9 = J(O9, false);
                }
            }
            return com.google.crypto.tink.shaded.protobuf.p0.e(J9, i9, O9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int B() {
            if (e()) {
                this.f21614l = 0;
                return 0;
            }
            int O9 = O();
            this.f21614l = O9;
            if (com.google.crypto.tink.shaded.protobuf.q0.a(O9) != 0) {
                return this.f21614l;
            }
            throw com.google.crypto.tink.shaded.protobuf.A.c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int C() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long D() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean E(int i9) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(i9);
            if (b9 == 0) {
                X();
                return true;
            }
            if (b9 == 1) {
                V(8);
                return true;
            }
            if (b9 == 2) {
                V(O());
                return true;
            }
            if (b9 == 3) {
                U();
                a(com.google.crypto.tink.shaded.protobuf.q0.c(com.google.crypto.tink.shaded.protobuf.q0.a(i9), 4));
                return true;
            }
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            V(4);
            return true;
        }

        public byte I() {
            if (this.f21613k == this.f21611i) {
                S(1);
            }
            byte[] bArr = this.f21610h;
            int i9 = this.f21613k;
            this.f21613k = i9 + 1;
            return bArr[i9];
        }

        public int M() {
            int i9 = this.f21613k;
            if (this.f21611i - i9 < 4) {
                S(4);
                i9 = this.f21613k;
            }
            byte[] bArr = this.f21610h;
            this.f21613k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        public long N() {
            int i9 = this.f21613k;
            if (this.f21611i - i9 < 8) {
                S(8);
                i9 = this.f21613k;
            }
            byte[] bArr = this.f21610h;
            this.f21613k = i9 + 8;
            return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
        }

        public int O() {
            int i9;
            int i10 = this.f21613k;
            int i11 = this.f21611i;
            if (i11 != i10) {
                byte[] bArr = this.f21610h;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f21613k = i12;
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
                    this.f21613k = i13;
                    return i9;
                }
            }
            return (int) Q();
        }

        public long P() {
            long j9;
            long j10;
            long j11;
            long j12;
            int i9 = this.f21613k;
            int i10 = this.f21611i;
            if (i10 != i9) {
                byte[] bArr = this.f21610h;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f21613k = i11;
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
                    this.f21613k = i12;
                    return j9;
                }
            }
            return Q();
        }

        long Q() {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                j9 |= (r3 & Byte.MAX_VALUE) << i9;
                if ((I() & 128) == 0) {
                    return j9;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.A.f();
        }

        public void U() {
            int B9;
            do {
                B9 = B();
                if (B9 == 0) {
                    return;
                }
            } while (E(B9));
        }

        public void V(int i9) {
            int i10 = this.f21611i;
            int i11 = this.f21613k;
            if (i9 > i10 - i11 || i9 < 0) {
                W(i9);
            } else {
                this.f21613k = i11 + i9;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public void a(int i9) {
            if (this.f21614l != i9) {
                throw com.google.crypto.tink.shaded.protobuf.A.b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int d() {
            return this.f21615m + this.f21613k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean e() {
            return this.f21613k == this.f21611i && !a0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public void k(int i9) {
            this.f21616n = i9;
            R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int l(int i9) {
            if (i9 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.A.g();
            }
            int i10 = i9 + this.f21615m + this.f21613k;
            int i11 = this.f21616n;
            if (i10 > i11) {
                throw com.google.crypto.tink.shaded.protobuf.A.m();
            }
            this.f21616n = i10;
            R();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public boolean m() {
            return P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public com.google.crypto.tink.shaded.protobuf.AbstractC1818h n() {
            int O9 = O();
            int i9 = this.f21611i;
            int i10 = this.f21613k;
            if (O9 > i9 - i10 || O9 <= 0) {
                return O9 == 0 ? com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b : H(O9);
            }
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h g9 = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.g(this.f21610h, i10, O9);
            this.f21613k += O9;
            return g9;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public double o() {
            return java.lang.Double.longBitsToDouble(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int p() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int q() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long r() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public float s() {
            return java.lang.Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int t() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long u() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int v() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long w() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public int x() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1819i.b(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public long y() {
            return com.google.crypto.tink.shaded.protobuf.AbstractC1819i.c(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1819i
        public java.lang.String z() {
            int O9 = O();
            if (O9 > 0) {
                int i9 = this.f21611i;
                int i10 = this.f21613k;
                if (O9 <= i9 - i10) {
                    java.lang.String str = new java.lang.String(this.f21610h, i10, O9, com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
                    this.f21613k += O9;
                    return str;
                }
            }
            if (O9 == 0) {
                return "";
            }
            if (O9 > this.f21611i) {
                return new java.lang.String(J(O9, false), com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
            }
            S(O9);
            java.lang.String str2 = new java.lang.String(this.f21610h, this.f21613k, O9, com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21798b);
            this.f21613k += O9;
            return str2;
        }

        private c(java.io.InputStream inputStream, int i9) {
            super();
            this.f21616n = com.google.protobuf.Reader.READ_DONE;
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b(inputStream, "input");
            this.f21609g = inputStream;
            this.f21610h = new byte[i9];
            this.f21611i = 0;
            this.f21613k = 0;
            this.f21615m = 0;
        }
    }

    public static int b(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    public static long c(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1819i f(java.io.InputStream inputStream) {
        return g(inputStream, 4096);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1819i g(java.io.InputStream inputStream, int i9) {
        if (i9 > 0) {
            return inputStream == null ? h(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.f21800d) : new com.google.crypto.tink.shaded.protobuf.AbstractC1819i.c(inputStream, i9);
        }
        throw new java.lang.IllegalArgumentException("bufferSize must be > 0");
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1819i h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static com.google.crypto.tink.shaded.protobuf.AbstractC1819i i(byte[] bArr, int i9, int i10) {
        return j(bArr, i9, i10, false);
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1819i j(byte[] bArr, int i9, int i10, boolean z9) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1819i.b bVar = new com.google.crypto.tink.shaded.protobuf.AbstractC1819i.b(bArr, i9, i10, z9);
        try {
            bVar.l(i10);
            return bVar;
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public abstract java.lang.String A();

    public abstract int B();

    public abstract int C();

    public abstract long D();

    public abstract boolean E(int i9);

    public abstract void a(int i9);

    public abstract int d();

    public abstract boolean e();

    public abstract void k(int i9);

    public abstract int l(int i9);

    public abstract boolean m();

    public abstract com.google.crypto.tink.shaded.protobuf.AbstractC1818h n();

    public abstract double o();

    public abstract int p();

    public abstract int q();

    public abstract long r();

    public abstract float s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract java.lang.String z();

    private AbstractC1819i() {
        this.f21596b = f21594f;
        this.f21597c = com.google.protobuf.Reader.READ_DONE;
        this.f21599e = false;
    }
}
