package o8;

/* renamed from: o8.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3065e implements o8.InterfaceC3067g, o8.InterfaceC3066f, java.lang.Cloneable, java.nio.channels.ByteChannel, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public o8.U f29958a;

    /* renamed from: b, reason: collision with root package name */
    private long f29959b;

    /* renamed from: o8.e$a */
    public static final class a implements java.io.Closeable, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        public o8.C3065e f29960a;

        /* renamed from: b, reason: collision with root package name */
        private o8.U f29961b;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f29963d;

        /* renamed from: c, reason: collision with root package name */
        public long f29962c = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f29964e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f29965f = -1;

        public final void a(o8.U u9) {
            this.f29961b = u9;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29960a == null) {
                throw new java.lang.IllegalStateException("not attached to a buffer");
            }
            this.f29960a = null;
            a(null);
            this.f29962c = -1L;
            this.f29963d = null;
            this.f29964e = -1;
            this.f29965f = -1;
        }
    }

    /* renamed from: o8.e$c */
    public static final class c extends java.io.OutputStream implements java.lang.AutoCloseable {
        c() {
        }

        public java.lang.String toString() {
            return o8.C3065e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i9) {
            o8.C3065e.this.n0(i9);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            o8.C3065e.this.a1(data, i9, i10);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public void A(byte[] sink) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        int i9 = 0;
        while (i9 < sink.length) {
            int read = read(sink, i9, sink.length - i9);
            if (read == -1) {
                throw new java.io.EOFException();
            }
            i9 += read;
        }
    }

    @Override // o8.InterfaceC3067g
    public java.lang.String B1() {
        return C0(Long.MAX_VALUE);
    }

    @Override // o8.InterfaceC3067g
    public java.lang.String C0(long j9) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException(("limit < 0: " + j9).toString());
        }
        long j10 = j9 != Long.MAX_VALUE ? j9 + 1 : Long.MAX_VALUE;
        long j11 = j((byte) 10, 0L, j10);
        if (j11 != -1) {
            return p8.a.b(this, j11);
        }
        if (j10 < O() && h(j10 - 1) == 13 && h(j10) == 10) {
            return p8.a.b(this, j10);
        }
        o8.C3065e c3065e = new o8.C3065e();
        f(c3065e, 0L, java.lang.Math.min(32, O()));
        throw new java.io.EOFException("\\n not found: limit=" + java.lang.Math.min(O(), j9) + " content=" + c3065e.x().k() + (char) 8230);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[EDGE_INSN: B:40:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:4:0x000d->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    @Override // o8.InterfaceC3067g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long C2() {
        /*
            r15 = this;
            long r0 = r15.O()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lb1
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            o8.U r6 = r15.f29958a
            kotlin.jvm.internal.Intrinsics.c(r6)
            byte[] r7 = r6.f29915a
            int r8 = r6.f29916b
            int r9 = r6.f29917c
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            o8.e r0 = new o8.e
            r0.<init>()
            o8.e r0 = r0.i1(r4)
            o8.e r0 = r0.n0(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.L1()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = o8.AbstractC3062b.i(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            o8.U r7 = r6.b()
            r15.f29958a = r7
            o8.V.b(r6)
            goto La1
        L9f:
            r6.f29916b = r8
        La1:
            if (r1 != 0) goto La7
            o8.U r6 = r15.f29958a
            if (r6 != 0) goto Ld
        La7:
            long r1 = r15.O()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.M(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.C3065e.C2():long");
    }

    @Override // o8.InterfaceC3067g
    public int D1() {
        return o8.AbstractC3062b.f(readInt());
    }

    @Override // o8.InterfaceC3067g
    public java.io.InputStream F2() {
        return new o8.C3065e.b();
    }

    public long G() {
        if (O() < 8) {
            throw new java.io.EOFException();
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        int i9 = u9.f29916b;
        int i10 = u9.f29917c;
        if (i10 - i9 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = u9.f29915a;
        int i11 = i9 + 7;
        long j9 = ((bArr[i9 + 3] & 255) << 32) | ((bArr[i9] & 255) << 56) | ((bArr[i9 + 1] & 255) << 48) | ((bArr[i9 + 2] & 255) << 40) | ((bArr[i9 + 4] & 255) << 24) | ((bArr[i9 + 5] & 255) << 16) | ((bArr[i9 + 6] & 255) << 8);
        int i12 = i9 + 8;
        long j10 = j9 | (bArr[i11] & 255);
        M(O() - 8);
        if (i12 != i10) {
            u9.f29916b = i12;
            return j10;
        }
        this.f29958a = u9.b();
        o8.V.b(u9);
        return j10;
    }

    public java.lang.String H(long j9, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        if (j9 < 0 || j9 > 2147483647L) {
            throw new java.lang.IllegalArgumentException(("byteCount: " + j9).toString());
        }
        if (this.f29959b < j9) {
            throw new java.io.EOFException();
        }
        if (j9 == 0) {
            return "";
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        int i9 = u9.f29916b;
        if (i9 + j9 > u9.f29917c) {
            return new java.lang.String(H1(j9), charset);
        }
        int i10 = (int) j9;
        java.lang.String str = new java.lang.String(u9.f29915a, i9, i10, charset);
        int i11 = u9.f29916b + i10;
        u9.f29916b = i11;
        this.f29959b -= j9;
        if (i11 == u9.f29917c) {
            this.f29958a = u9.b();
            o8.V.b(u9);
        }
        return str;
    }

    @Override // o8.InterfaceC3067g
    public byte[] H1(long j9) {
        if (j9 < 0 || j9 > 2147483647L) {
            throw new java.lang.IllegalArgumentException(("byteCount: " + j9).toString());
        }
        if (O() < j9) {
            throw new java.io.EOFException();
        }
        byte[] bArr = new byte[(int) j9];
        A(bArr);
        return bArr;
    }

    @Override // o8.InterfaceC3067g
    public o8.C3068h I(long j9) {
        if (j9 < 0 || j9 > 2147483647L) {
            throw new java.lang.IllegalArgumentException(("byteCount: " + j9).toString());
        }
        if (O() < j9) {
            throw new java.io.EOFException();
        }
        if (j9 < 4096) {
            return new o8.C3068h(H1(j9));
        }
        o8.C3068h Q8 = Q((int) j9);
        skip(j9);
        return Q8;
    }

    public int L() {
        int i9;
        int i10;
        int i11;
        if (O() == 0) {
            throw new java.io.EOFException();
        }
        byte h9 = h(0L);
        if ((h9 & 128) == 0) {
            i9 = h9 & Byte.MAX_VALUE;
            i10 = 1;
            i11 = 0;
        } else if ((h9 & 224) == 192) {
            i9 = h9 & 31;
            i10 = 2;
            i11 = 128;
        } else if ((h9 & 240) == 224) {
            i9 = h9 & 15;
            i10 = 3;
            i11 = 2048;
        } else {
            if ((h9 & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i9 = h9 & 7;
            i10 = 4;
            i11 = 65536;
        }
        long j9 = i10;
        if (O() < j9) {
            throw new java.io.EOFException("size < " + i10 + ": " + O() + " (to read code point prefixed 0x" + o8.AbstractC3062b.i(h9) + ')');
        }
        for (int i12 = 1; i12 < i10; i12++) {
            long j10 = i12;
            byte h10 = h(j10);
            if ((h10 & 192) != 128) {
                skip(j10);
                return 65533;
            }
            i9 = (i9 << 6) | (h10 & 63);
        }
        skip(j9);
        if (i9 > 1114111) {
            return 65533;
        }
        if ((55296 > i9 || i9 >= 57344) && i9 >= i11) {
            return i9;
        }
        return 65533;
    }

    @Override // o8.InterfaceC3067g
    public java.lang.String L1() {
        return H(this.f29959b, kotlin.text.Charsets.UTF_8);
    }

    public final void M(long j9) {
        this.f29959b = j9;
    }

    public final long O() {
        return this.f29959b;
    }

    public final o8.C3068h P() {
        if (O() <= 2147483647L) {
            return Q((int) O());
        }
        throw new java.lang.IllegalStateException(("size > Int.MAX_VALUE: " + O()).toString());
    }

    public final o8.C3068h Q(int i9) {
        if (i9 == 0) {
            return o8.C3068h.f29969e;
        }
        o8.AbstractC3062b.b(O(), 0L, i9);
        o8.U u9 = this.f29958a;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            kotlin.jvm.internal.Intrinsics.c(u9);
            int i13 = u9.f29917c;
            int i14 = u9.f29916b;
            if (i13 == i14) {
                throw new java.lang.AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            u9 = u9.f29920f;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        o8.U u10 = this.f29958a;
        int i15 = 0;
        while (i10 < i9) {
            kotlin.jvm.internal.Intrinsics.c(u10);
            bArr[i15] = u10.f29915a;
            i10 += u10.f29917c - u10.f29916b;
            iArr[i15] = java.lang.Math.min(i10, i9);
            iArr[i15 + i12] = u10.f29916b;
            u10.f29918d = true;
            i15++;
            u10 = u10.f29920f;
        }
        return new o8.W(bArr, iArr);
    }

    public final o8.U S(int i9) {
        if (i9 < 1 || i9 > 8192) {
            throw new java.lang.IllegalArgumentException("unexpected capacity");
        }
        o8.U u9 = this.f29958a;
        if (u9 != null) {
            kotlin.jvm.internal.Intrinsics.c(u9);
            o8.U u10 = u9.f29921g;
            kotlin.jvm.internal.Intrinsics.c(u10);
            return (u10.f29917c + i9 > 8192 || !u10.f29919e) ? u10.c(o8.V.c()) : u10;
        }
        o8.U c9 = o8.V.c();
        this.f29958a = c9;
        c9.f29921g = c9;
        c9.f29920f = c9;
        return c9;
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public o8.C3065e u1(o8.C3068h byteString) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.J(this, 0, byteString.D());
        return this;
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public o8.C3065e R1(byte[] source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        return a1(source, 0, source.length);
    }

    @Override // o8.InterfaceC3067g
    public short X1() {
        return o8.AbstractC3062b.h(readShort());
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public o8.C3065e a1(byte[] source, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        long j9 = i10;
        o8.AbstractC3062b.b(source.length, i9, j9);
        int i11 = i10 + i9;
        while (i9 < i11) {
            o8.U S8 = S(1);
            int min = java.lang.Math.min(i11 - i9, 8192 - S8.f29917c);
            int i12 = i9 + min;
            kotlin.collections.AbstractC2701j.f(source, S8.f29915a, S8.f29917c, i9, i12);
            S8.f29917c += min;
            i9 = i12;
        }
        M(O() + j9);
        return this;
    }

    @Override // o8.InterfaceC3067g
    public java.lang.String Y0(java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        return H(this.f29959b, charset);
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public o8.C3065e n0(int i9) {
        o8.U S8 = S(1);
        byte[] bArr = S8.f29915a;
        int i10 = S8.f29917c;
        S8.f29917c = i10 + 1;
        bArr[i10] = (byte) i9;
        M(O() + 1);
        return this;
    }

    public final void a() {
        skip(O());
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e t2(long j9) {
        boolean z9;
        if (j9 == 0) {
            return n0(48);
        }
        int i9 = 1;
        if (j9 < 0) {
            j9 = -j9;
            if (j9 < 0) {
                return O0("-9223372036854775808");
            }
            z9 = true;
        } else {
            z9 = false;
        }
        if (j9 >= 100000000) {
            i9 = j9 < 1000000000000L ? j9 < 10000000000L ? j9 < 1000000000 ? 9 : 10 : j9 < 100000000000L ? 11 : 12 : j9 < 1000000000000000L ? j9 < 10000000000000L ? 13 : j9 < 100000000000000L ? 14 : 15 : j9 < 100000000000000000L ? j9 < 10000000000000000L ? 16 : 17 : j9 < 1000000000000000000L ? 18 : 19;
        } else if (j9 >= 10000) {
            i9 = j9 < 1000000 ? j9 < 100000 ? 5 : 6 : j9 < 10000000 ? 7 : 8;
        } else if (j9 >= 100) {
            i9 = j9 < 1000 ? 3 : 4;
        } else if (j9 >= 10) {
            i9 = 2;
        }
        if (z9) {
            i9++;
        }
        o8.U S8 = S(i9);
        byte[] bArr = S8.f29915a;
        int i10 = S8.f29917c + i9;
        while (j9 != 0) {
            long j10 = 10;
            i10--;
            bArr[i10] = p8.a.a()[(int) (j9 % j10)];
            j9 /= j10;
        }
        if (z9) {
            bArr[i10 - 1] = 45;
        }
        S8.f29917c += i9;
        M(O() + i9);
        return this;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o8.C3065e clone() {
        return d();
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e i1(long j9) {
        if (j9 == 0) {
            return n0(48);
        }
        long j10 = (j9 >>> 1) | j9;
        long j11 = j10 | (j10 >>> 2);
        long j12 = j11 | (j11 >>> 4);
        long j13 = j12 | (j12 >>> 8);
        long j14 = j13 | (j13 >>> 16);
        long j15 = j14 | (j14 >>> 32);
        long j16 = j15 - ((j15 >>> 1) & 6148914691236517205L);
        long j17 = ((j16 >>> 2) & 3689348814741910323L) + (j16 & 3689348814741910323L);
        long j18 = ((j17 >>> 4) + j17) & 1085102592571150095L;
        long j19 = j18 + (j18 >>> 8);
        long j20 = j19 + (j19 >>> 16);
        int i9 = (int) ((((j20 & 63) + ((j20 >>> 32) & 63)) + 3) / 4);
        o8.U S8 = S(i9);
        byte[] bArr = S8.f29915a;
        int i10 = S8.f29917c;
        for (int i11 = (i10 + i9) - 1; i11 >= i10; i11--) {
            bArr[i11] = p8.a.a()[(int) (15 & j9)];
            j9 >>>= 4;
        }
        S8.f29917c += i9;
        M(O() + i9);
        return this;
    }

    @Override // o8.InterfaceC3067g
    public long b2() {
        return o8.AbstractC3062b.g(G());
    }

    public final long c() {
        long O9 = O();
        if (O9 == 0) {
            return 0L;
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        o8.U u10 = u9.f29921g;
        kotlin.jvm.internal.Intrinsics.c(u10);
        return (u10.f29917c >= 8192 || !u10.f29919e) ? O9 : O9 - (r3 - u10.f29916b);
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e U(int i9) {
        o8.U S8 = S(4);
        byte[] bArr = S8.f29915a;
        int i10 = S8.f29917c;
        bArr[i10] = (byte) ((i9 >>> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        bArr[i10 + 1] = (byte) ((i9 >>> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        bArr[i10 + 2] = (byte) ((i9 >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        bArr[i10 + 3] = (byte) (i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        S8.f29917c = i10 + 4;
        M(O() + 4);
        return this;
    }

    public final o8.C3065e d() {
        o8.C3065e c3065e = new o8.C3065e();
        if (O() == 0) {
            return c3065e;
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        o8.U d9 = u9.d();
        c3065e.f29958a = d9;
        d9.f29921g = d9;
        d9.f29920f = d9;
        for (o8.U u10 = u9.f29920f; u10 != u9; u10 = u10.f29920f) {
            o8.U u11 = d9.f29921g;
            kotlin.jvm.internal.Intrinsics.c(u11);
            kotlin.jvm.internal.Intrinsics.c(u10);
            u11.c(u10.d());
        }
        c3065e.M(O());
        return c3065e;
    }

    @Override // o8.Z
    public long d2(o8.C3065e sink, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException(("byteCount < 0: " + j9).toString());
        }
        if (O() == 0) {
            return -1L;
        }
        if (j9 > O()) {
            j9 = O();
        }
        sink.q0(this, j9);
        return j9;
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e l0(int i9) {
        return U(o8.AbstractC3062b.f(i9));
    }

    @Override // o8.InterfaceC3067g
    public int e1(o8.N options) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(options, "options");
        int d9 = p8.a.d(this, options, false, 2, null);
        if (d9 == -1) {
            return -1;
        }
        skip(options.g()[d9].D());
        return d9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o8.C3065e)) {
            return false;
        }
        o8.C3065e c3065e = (o8.C3065e) obj;
        if (O() != c3065e.O()) {
            return false;
        }
        if (O() == 0) {
            return true;
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        o8.U u10 = c3065e.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u10);
        int i9 = u9.f29916b;
        int i10 = u10.f29916b;
        long j9 = 0;
        while (j9 < O()) {
            long min = java.lang.Math.min(u9.f29917c - i9, u10.f29917c - i10);
            long j10 = 0;
            while (j10 < min) {
                int i11 = i9 + 1;
                int i12 = i10 + 1;
                if (u9.f29915a[i9] != u10.f29915a[i10]) {
                    return false;
                }
                j10++;
                i9 = i11;
                i10 = i12;
            }
            if (i9 == u9.f29917c) {
                u9 = u9.f29920f;
                kotlin.jvm.internal.Intrinsics.c(u9);
                i9 = u9.f29916b;
            }
            if (i10 == u10.f29917c) {
                u10 = u10.f29920f;
                kotlin.jvm.internal.Intrinsics.c(u10);
                i10 = u10.f29916b;
            }
            j9 += min;
        }
        return true;
    }

    public final o8.C3065e f(o8.C3065e out, long j9, long j10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        long j11 = j9;
        o8.AbstractC3062b.b(O(), j11, j10);
        if (j10 != 0) {
            out.M(out.O() + j10);
            o8.U u9 = this.f29958a;
            while (true) {
                kotlin.jvm.internal.Intrinsics.c(u9);
                int i9 = u9.f29917c;
                int i10 = u9.f29916b;
                if (j11 < i9 - i10) {
                    break;
                }
                j11 -= i9 - i10;
                u9 = u9.f29920f;
            }
            o8.U u10 = u9;
            long j12 = j10;
            while (j12 > 0) {
                kotlin.jvm.internal.Intrinsics.c(u10);
                o8.U d9 = u10.d();
                int i11 = d9.f29916b + ((int) j11);
                d9.f29916b = i11;
                d9.f29917c = java.lang.Math.min(i11 + ((int) j12), d9.f29917c);
                o8.U u11 = out.f29958a;
                if (u11 == null) {
                    d9.f29921g = d9;
                    d9.f29920f = d9;
                    out.f29958a = d9;
                } else {
                    kotlin.jvm.internal.Intrinsics.c(u11);
                    o8.U u12 = u11.f29921g;
                    kotlin.jvm.internal.Intrinsics.c(u12);
                    u12.c(d9);
                }
                j12 -= d9.f29917c - d9.f29916b;
                u10 = u10.f29920f;
                j11 = 0;
            }
        }
        return this;
    }

    public o8.C3065e f0(long j9) {
        o8.U S8 = S(8);
        byte[] bArr = S8.f29915a;
        int i9 = S8.f29917c;
        bArr[i9] = (byte) ((j9 >>> 56) & 255);
        bArr[i9 + 1] = (byte) ((j9 >>> 48) & 255);
        bArr[i9 + 2] = (byte) ((j9 >>> 40) & 255);
        bArr[i9 + 3] = (byte) ((j9 >>> 32) & 255);
        bArr[i9 + 4] = (byte) ((j9 >>> 24) & 255);
        bArr[i9 + 5] = (byte) ((j9 >>> 16) & 255);
        bArr[i9 + 6] = (byte) ((j9 >>> 8) & 255);
        bArr[i9 + 7] = (byte) (j9 & 255);
        S8.f29917c = i9 + 8;
        M(O() + 8);
        return this;
    }

    public final byte h(long j9) {
        o8.AbstractC3062b.b(O(), j9, 1L);
        o8.U u9 = this.f29958a;
        if (u9 == null) {
            kotlin.jvm.internal.Intrinsics.c(null);
            throw null;
        }
        if (O() - j9 < j9) {
            long O9 = O();
            while (O9 > j9) {
                u9 = u9.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u9);
                O9 -= u9.f29917c - u9.f29916b;
            }
            kotlin.jvm.internal.Intrinsics.c(u9);
            return u9.f29915a[(int) ((u9.f29916b + j9) - O9)];
        }
        long j10 = 0;
        while (true) {
            long j11 = (u9.f29917c - u9.f29916b) + j10;
            if (j11 > j9) {
                kotlin.jvm.internal.Intrinsics.c(u9);
                return u9.f29915a[(int) ((u9.f29916b + j9) - j10)];
            }
            u9 = u9.f29920f;
            kotlin.jvm.internal.Intrinsics.c(u9);
            j10 = j11;
        }
    }

    @Override // o8.InterfaceC3067g
    public byte[] h0() {
        return H1(O());
    }

    public int hashCode() {
        o8.U u9 = this.f29958a;
        if (u9 == null) {
            return 0;
        }
        int i9 = 1;
        do {
            int i10 = u9.f29917c;
            for (int i11 = u9.f29916b; i11 < i10; i11++) {
                i9 = (i9 * 31) + u9.f29915a[i11];
            }
            u9 = u9.f29920f;
            kotlin.jvm.internal.Intrinsics.c(u9);
        } while (u9 != this.f29958a);
        return i9;
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e W(long j9) {
        return f0(o8.AbstractC3062b.g(j9));
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public long j(byte b9, long j9, long j10) {
        o8.U u9;
        int i9;
        long j11 = 0;
        if (0 > j9 || j9 > j10) {
            throw new java.lang.IllegalArgumentException(("size=" + O() + " fromIndex=" + j9 + " toIndex=" + j10).toString());
        }
        if (j10 > O()) {
            j10 = O();
        }
        if (j9 == j10 || (u9 = this.f29958a) == null) {
            return -1L;
        }
        if (O() - j9 < j9) {
            j11 = O();
            while (j11 > j9) {
                u9 = u9.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u9);
                j11 -= u9.f29917c - u9.f29916b;
            }
            while (j11 < j10) {
                byte[] bArr = u9.f29915a;
                int min = (int) java.lang.Math.min(u9.f29917c, (u9.f29916b + j10) - j11);
                i9 = (int) ((u9.f29916b + j9) - j11);
                while (i9 < min) {
                    if (bArr[i9] != b9) {
                        i9++;
                    }
                }
                j11 += u9.f29917c - u9.f29916b;
                u9 = u9.f29920f;
                kotlin.jvm.internal.Intrinsics.c(u9);
                j9 = j11;
            }
            return -1L;
        }
        while (true) {
            long j12 = (u9.f29917c - u9.f29916b) + j11;
            if (j12 > j9) {
                break;
            }
            u9 = u9.f29920f;
            kotlin.jvm.internal.Intrinsics.c(u9);
            j11 = j12;
        }
        while (j11 < j10) {
            byte[] bArr2 = u9.f29915a;
            int min2 = (int) java.lang.Math.min(u9.f29917c, (u9.f29916b + j10) - j11);
            i9 = (int) ((u9.f29916b + j9) - j11);
            while (i9 < min2) {
                if (bArr2[i9] != b9) {
                    i9++;
                }
            }
            j11 += u9.f29917c - u9.f29916b;
            u9 = u9.f29920f;
            kotlin.jvm.internal.Intrinsics.c(u9);
            j9 = j11;
        }
        return -1L;
        return (i9 - u9.f29916b) + j11;
    }

    @Override // o8.InterfaceC3066f
    public long j2(o8.Z source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        long j9 = 0;
        while (true) {
            long d22 = source.d2(this, 8192L);
            if (d22 == -1) {
                return j9;
            }
            j9 += d22;
        }
    }

    public long k(o8.C3068h targetBytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return s(targetBytes, 0L);
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e N(int i9) {
        o8.U S8 = S(2);
        byte[] bArr = S8.f29915a;
        int i10 = S8.f29917c;
        bArr[i10] = (byte) ((i9 >>> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        bArr[i10 + 1] = (byte) (i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
        S8.f29917c = i10 + 2;
        M(O() + 2);
        return this;
    }

    @Override // o8.InterfaceC3067g
    public boolean m0() {
        return this.f29959b == 0;
    }

    public o8.C3065e o0(java.lang.String string, int i9, int i10, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("beginIndex < 0: " + i9).toString());
        }
        if (i10 < i9) {
            throw new java.lang.IllegalArgumentException(("endIndex < beginIndex: " + i10 + " < " + i9).toString());
        }
        if (i10 > string.length()) {
            throw new java.lang.IllegalArgumentException(("endIndex > string.length: " + i10 + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.Intrinsics.a(charset, kotlin.text.Charsets.UTF_8)) {
            return s0(string, i9, i10);
        }
        java.lang.String substring = string.substring(i9, i10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = substring.getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return a1(bytes, 0, bytes.length);
    }

    @Override // o8.Z
    public o8.a0 q() {
        return o8.a0.f29933e;
    }

    @Override // o8.X
    public void q0(o8.C3065e source, long j9) {
        o8.U u9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new java.lang.IllegalArgumentException("source == this");
        }
        o8.AbstractC3062b.b(source.O(), 0L, j9);
        while (j9 > 0) {
            o8.U u10 = source.f29958a;
            kotlin.jvm.internal.Intrinsics.c(u10);
            int i9 = u10.f29917c;
            kotlin.jvm.internal.Intrinsics.c(source.f29958a);
            if (j9 < i9 - r1.f29916b) {
                o8.U u11 = this.f29958a;
                if (u11 != null) {
                    kotlin.jvm.internal.Intrinsics.c(u11);
                    u9 = u11.f29921g;
                } else {
                    u9 = null;
                }
                if (u9 != null && u9.f29919e) {
                    if ((u9.f29917c + j9) - (u9.f29918d ? 0 : u9.f29916b) <= 8192) {
                        o8.U u12 = source.f29958a;
                        kotlin.jvm.internal.Intrinsics.c(u12);
                        u12.f(u9, (int) j9);
                        source.M(source.O() - j9);
                        M(O() + j9);
                        return;
                    }
                }
                o8.U u13 = source.f29958a;
                kotlin.jvm.internal.Intrinsics.c(u13);
                source.f29958a = u13.e((int) j9);
            }
            o8.U u14 = source.f29958a;
            kotlin.jvm.internal.Intrinsics.c(u14);
            long j10 = u14.f29917c - u14.f29916b;
            source.f29958a = u14.b();
            o8.U u15 = this.f29958a;
            if (u15 == null) {
                this.f29958a = u14;
                u14.f29921g = u14;
                u14.f29920f = u14;
            } else {
                kotlin.jvm.internal.Intrinsics.c(u15);
                o8.U u16 = u15.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u16);
                u16.c(u14).a();
            }
            source.M(source.O() - j10);
            M(O() + j10);
            j9 -= j10;
        }
    }

    @Override // o8.InterfaceC3067g
    public long q1(o8.X sink) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        long O9 = O();
        if (O9 > 0) {
            sink.q0(this, O9);
        }
        return O9;
    }

    @Override // o8.InterfaceC3067g
    public void q2(long j9) {
        if (this.f29959b < j9) {
            throw new java.io.EOFException();
        }
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public o8.C3065e O0(java.lang.String string) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        return s0(string, 0, string.length());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(java.nio.ByteBuffer sink) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        o8.U u9 = this.f29958a;
        if (u9 == null) {
            return -1;
        }
        int min = java.lang.Math.min(sink.remaining(), u9.f29917c - u9.f29916b);
        sink.put(u9.f29915a, u9.f29916b, min);
        int i9 = u9.f29916b + min;
        u9.f29916b = i9;
        this.f29959b -= min;
        if (i9 == u9.f29917c) {
            this.f29958a = u9.b();
            o8.V.b(u9);
        }
        return min;
    }

    @Override // o8.InterfaceC3067g
    public byte readByte() {
        if (O() == 0) {
            throw new java.io.EOFException();
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        int i9 = u9.f29916b;
        int i10 = u9.f29917c;
        int i11 = i9 + 1;
        byte b9 = u9.f29915a[i9];
        M(O() - 1);
        if (i11 != i10) {
            u9.f29916b = i11;
            return b9;
        }
        this.f29958a = u9.b();
        o8.V.b(u9);
        return b9;
    }

    @Override // o8.InterfaceC3067g
    public int readInt() {
        if (O() < 4) {
            throw new java.io.EOFException();
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        int i9 = u9.f29916b;
        int i10 = u9.f29917c;
        if (i10 - i9 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = u9.f29915a;
        int i11 = i9 + 3;
        int i12 = ((bArr[i9 + 1] & 255) << 16) | ((bArr[i9] & 255) << 24) | ((bArr[i9 + 2] & 255) << 8);
        int i13 = i9 + 4;
        int i14 = (bArr[i11] & 255) | i12;
        M(O() - 4);
        if (i13 != i10) {
            u9.f29916b = i13;
            return i14;
        }
        this.f29958a = u9.b();
        o8.V.b(u9);
        return i14;
    }

    @Override // o8.InterfaceC3067g
    public short readShort() {
        if (O() < 2) {
            throw new java.io.EOFException();
        }
        o8.U u9 = this.f29958a;
        kotlin.jvm.internal.Intrinsics.c(u9);
        int i9 = u9.f29916b;
        int i10 = u9.f29917c;
        if (i10 - i9 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = u9.f29915a;
        int i11 = i9 + 1;
        int i12 = (bArr[i9] & 255) << 8;
        int i13 = i9 + 2;
        int i14 = (bArr[i11] & 255) | i12;
        M(O() - 2);
        if (i13 == i10) {
            this.f29958a = u9.b();
            o8.V.b(u9);
        } else {
            u9.f29916b = i13;
        }
        return (short) i14;
    }

    public long s(o8.C3068h targetBytes, long j9) {
        int i9;
        int i10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long j10 = 0;
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException(("fromIndex < 0: " + j9).toString());
        }
        o8.U u9 = this.f29958a;
        if (u9 == null) {
            return -1L;
        }
        if (O() - j9 < j9) {
            j10 = O();
            while (j10 > j9) {
                u9 = u9.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u9);
                j10 -= u9.f29917c - u9.f29916b;
            }
            if (targetBytes.D() == 2) {
                byte e9 = targetBytes.e(0);
                byte e10 = targetBytes.e(1);
                while (j10 < O()) {
                    byte[] bArr = u9.f29915a;
                    i9 = (int) ((u9.f29916b + j9) - j10);
                    int i11 = u9.f29917c;
                    while (i9 < i11) {
                        byte b9 = bArr[i9];
                        if (b9 != e9 && b9 != e10) {
                            i9++;
                        }
                        i10 = u9.f29916b;
                    }
                    j10 += u9.f29917c - u9.f29916b;
                    u9 = u9.f29920f;
                    kotlin.jvm.internal.Intrinsics.c(u9);
                    j9 = j10;
                }
            } else {
                byte[] r9 = targetBytes.r();
                while (j10 < O()) {
                    byte[] bArr2 = u9.f29915a;
                    i9 = (int) ((u9.f29916b + j9) - j10);
                    int i12 = u9.f29917c;
                    while (i9 < i12) {
                        byte b10 = bArr2[i9];
                        for (byte b11 : r9) {
                            if (b10 == b11) {
                                i10 = u9.f29916b;
                            }
                        }
                        i9++;
                    }
                    j10 += u9.f29917c - u9.f29916b;
                    u9 = u9.f29920f;
                    kotlin.jvm.internal.Intrinsics.c(u9);
                    j9 = j10;
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = (u9.f29917c - u9.f29916b) + j10;
            if (j11 > j9) {
                break;
            }
            u9 = u9.f29920f;
            kotlin.jvm.internal.Intrinsics.c(u9);
            j10 = j11;
        }
        if (targetBytes.D() == 2) {
            byte e11 = targetBytes.e(0);
            byte e12 = targetBytes.e(1);
            while (j10 < O()) {
                byte[] bArr3 = u9.f29915a;
                i9 = (int) ((u9.f29916b + j9) - j10);
                int i13 = u9.f29917c;
                while (i9 < i13) {
                    byte b12 = bArr3[i9];
                    if (b12 != e11 && b12 != e12) {
                        i9++;
                    }
                    i10 = u9.f29916b;
                }
                j10 += u9.f29917c - u9.f29916b;
                u9 = u9.f29920f;
                kotlin.jvm.internal.Intrinsics.c(u9);
                j9 = j10;
            }
        } else {
            byte[] r10 = targetBytes.r();
            while (j10 < O()) {
                byte[] bArr4 = u9.f29915a;
                i9 = (int) ((u9.f29916b + j9) - j10);
                int i14 = u9.f29917c;
                while (i9 < i14) {
                    byte b13 = bArr4[i9];
                    for (byte b14 : r10) {
                        if (b13 == b14) {
                            i10 = u9.f29916b;
                        }
                    }
                    i9++;
                }
                j10 += u9.f29917c - u9.f29916b;
                u9 = u9.f29920f;
                kotlin.jvm.internal.Intrinsics.c(u9);
                j9 = j10;
            }
        }
        return -1L;
        return (i9 - i10) + j10;
    }

    public o8.C3065e s0(java.lang.String string, int i9, int i10) {
        char charAt;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("beginIndex < 0: " + i9).toString());
        }
        if (i10 < i9) {
            throw new java.lang.IllegalArgumentException(("endIndex < beginIndex: " + i10 + " < " + i9).toString());
        }
        if (i10 > string.length()) {
            throw new java.lang.IllegalArgumentException(("endIndex > string.length: " + i10 + " > " + string.length()).toString());
        }
        while (i9 < i10) {
            char charAt2 = string.charAt(i9);
            if (charAt2 < 128) {
                o8.U S8 = S(1);
                byte[] bArr = S8.f29915a;
                int i11 = S8.f29917c - i9;
                int min = java.lang.Math.min(i10, 8192 - i11);
                int i12 = i9 + 1;
                bArr[i9 + i11] = (byte) charAt2;
                while (true) {
                    i9 = i12;
                    if (i9 >= min || (charAt = string.charAt(i9)) >= 128) {
                        break;
                    }
                    i12 = i9 + 1;
                    bArr[i9 + i11] = (byte) charAt;
                }
                int i13 = S8.f29917c;
                int i14 = (i11 + i9) - i13;
                S8.f29917c = i13 + i14;
                M(O() + i14);
            } else {
                if (charAt2 < 2048) {
                    o8.U S9 = S(2);
                    byte[] bArr2 = S9.f29915a;
                    int i15 = S9.f29917c;
                    bArr2[i15] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i15 + 1] = (byte) ((charAt2 & '?') | 128);
                    S9.f29917c = i15 + 2;
                    M(O() + 2);
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    o8.U S10 = S(3);
                    byte[] bArr3 = S10.f29915a;
                    int i16 = S10.f29917c;
                    bArr3[i16] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i16 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i16 + 2] = (byte) ((charAt2 & '?') | 128);
                    S10.f29917c = i16 + 3;
                    M(O() + 3);
                } else {
                    int i17 = i9 + 1;
                    char charAt3 = i17 < i10 ? string.charAt(i17) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        n0(63);
                        i9 = i17;
                    } else {
                        int i18 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        o8.U S11 = S(4);
                        byte[] bArr4 = S11.f29915a;
                        int i19 = S11.f29917c;
                        bArr4[i19] = (byte) ((i18 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i18 & 63) | 128);
                        S11.f29917c = i19 + 4;
                        M(O() + 4);
                        i9 += 2;
                    }
                }
                i9++;
            }
        }
        return this;
    }

    @Override // o8.InterfaceC3067g
    public boolean s1(long j9) {
        return this.f29959b >= j9;
    }

    @Override // o8.InterfaceC3067g
    public void skip(long j9) {
        while (j9 > 0) {
            o8.U u9 = this.f29958a;
            if (u9 == null) {
                throw new java.io.EOFException();
            }
            int min = (int) java.lang.Math.min(j9, u9.f29917c - u9.f29916b);
            long j10 = min;
            M(O() - j10);
            j9 -= j10;
            int i9 = u9.f29916b + min;
            u9.f29916b = i9;
            if (i9 == u9.f29917c) {
                this.f29958a = u9.b();
                o8.V.b(u9);
            }
        }
    }

    public boolean t(long j9, o8.C3068h bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        return u(j9, bytes, 0, bytes.D());
    }

    public o8.C3065e t0(int i9) {
        if (i9 < 128) {
            n0(i9);
            return this;
        }
        if (i9 < 2048) {
            o8.U S8 = S(2);
            byte[] bArr = S8.f29915a;
            int i10 = S8.f29917c;
            bArr[i10] = (byte) ((i9 >> 6) | 192);
            bArr[i10 + 1] = (byte) ((i9 & 63) | 128);
            S8.f29917c = i10 + 2;
            M(O() + 2);
            return this;
        }
        if (55296 <= i9 && i9 < 57344) {
            n0(63);
            return this;
        }
        if (i9 < 65536) {
            o8.U S9 = S(3);
            byte[] bArr2 = S9.f29915a;
            int i11 = S9.f29917c;
            bArr2[i11] = (byte) ((i9 >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((i9 >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((i9 & 63) | 128);
            S9.f29917c = i11 + 3;
            M(O() + 3);
            return this;
        }
        if (i9 > 1114111) {
            throw new java.lang.IllegalArgumentException("Unexpected code point: 0x" + o8.AbstractC3062b.j(i9));
        }
        o8.U S10 = S(4);
        byte[] bArr3 = S10.f29915a;
        int i12 = S10.f29917c;
        bArr3[i12] = (byte) ((i9 >> 18) | 240);
        bArr3[i12 + 1] = (byte) (((i9 >> 12) & 63) | 128);
        bArr3[i12 + 2] = (byte) (((i9 >> 6) & 63) | 128);
        bArr3[i12 + 3] = (byte) ((i9 & 63) | 128);
        S10.f29917c = i12 + 4;
        M(O() + 4);
        return this;
    }

    public java.lang.String toString() {
        return P().toString();
    }

    public boolean u(long j9, o8.C3068h bytes, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j9 < 0 || i9 < 0 || i10 < 0 || O() - j9 < i10 || bytes.D() - i9 < i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (h(i11 + j9) != bytes.e(i9 + i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        int remaining = source.remaining();
        int i9 = remaining;
        while (i9 > 0) {
            o8.U S8 = S(1);
            int min = java.lang.Math.min(i9, 8192 - S8.f29917c);
            source.get(S8.f29915a, S8.f29917c, min);
            i9 -= min;
            S8.f29917c += min;
        }
        this.f29959b += remaining;
        return remaining;
    }

    public o8.C3068h x() {
        return I(O());
    }

    @Override // o8.InterfaceC3067g
    public java.lang.String y(long j9) {
        return H(j9, kotlin.text.Charsets.UTF_8);
    }

    @Override // o8.InterfaceC3066f
    public java.io.OutputStream y2() {
        return new o8.C3065e.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        M(O() - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
    
        if (r2 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b3, code lost:
    
        if (r1 >= r14) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bb, code lost:
    
        if (O() == r17) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
    
        if (r2 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bf, code lost:
    
        r1 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
    
        throw new java.lang.NumberFormatException(r1 + " but was 0x" + o8.AbstractC3062b.i(h(r17)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c2, code lost:
    
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ed, code lost:
    
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ee, code lost:
    
        if (r2 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b2, code lost:
    
        r14 = 1;
     */
    @Override // o8.InterfaceC3067g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long z0() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.C3065e.z0():long");
    }

    /* renamed from: o8.e$b */
    public static final class b extends java.io.InputStream implements java.lang.AutoCloseable {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) java.lang.Math.min(o8.C3065e.this.O(), com.google.protobuf.Reader.READ_DONE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (o8.C3065e.this.O() > 0) {
                return o8.C3065e.this.readByte() & 255;
            }
            return -1;
        }

        public java.lang.String toString() {
            return o8.C3065e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
            return o8.C3065e.this.read(sink, i9, i10);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public int read(byte[] sink, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        o8.AbstractC3062b.b(sink.length, i9, i10);
        o8.U u9 = this.f29958a;
        if (u9 == null) {
            return -1;
        }
        int min = java.lang.Math.min(i10, u9.f29917c - u9.f29916b);
        byte[] bArr = u9.f29915a;
        int i11 = u9.f29916b;
        kotlin.collections.AbstractC2701j.f(bArr, sink, i9, i11, i11 + min);
        u9.f29916b += min;
        M(O() - min);
        if (u9.f29916b == u9.f29917c) {
            this.f29958a = u9.b();
            o8.V.b(u9);
        }
        return min;
    }

    @Override // o8.InterfaceC3067g
    public o8.C3065e F() {
        return this;
    }

    @Override // o8.Z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // o8.InterfaceC3066f, o8.X, java.io.Flushable
    public void flush() {
    }

    @Override // o8.InterfaceC3066f
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public o8.C3065e w0() {
        return this;
    }

    @Override // o8.InterfaceC3067g
    public o8.C3065e p() {
        return this;
    }
}
