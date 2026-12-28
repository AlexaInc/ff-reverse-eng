package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class W extends o8.C3068h {

    /* renamed from: f, reason: collision with root package name */
    private final transient byte[][] f29927f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int[] f29928g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(byte[][] segments, int[] directory) {
        super(o8.C3068h.f29969e.f());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(segments, "segments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(directory, "directory");
        this.f29927f = segments;
        this.f29928g = directory;
    }

    private final o8.C3068h N() {
        return new o8.C3068h(M());
    }

    private final java.lang.Object writeReplace() {
        o8.C3068h N9 = N();
        kotlin.jvm.internal.Intrinsics.d(N9, "null cannot be cast to non-null type java.lang.Object");
        return N9;
    }

    @Override // o8.C3068h
    public o8.C3068h F(int i9, int i10) {
        int d9 = o8.AbstractC3062b.d(this, i10);
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("beginIndex=" + i9 + " < 0").toString());
        }
        if (d9 > D()) {
            throw new java.lang.IllegalArgumentException(("endIndex=" + d9 + " > length(" + D() + ')').toString());
        }
        int i11 = d9 - i9;
        if (i11 < 0) {
            throw new java.lang.IllegalArgumentException(("endIndex=" + d9 + " < beginIndex=" + i9).toString());
        }
        if (i9 == 0 && d9 == D()) {
            return this;
        }
        if (i9 == d9) {
            return o8.C3068h.f29969e;
        }
        int b9 = p8.e.b(this, i9);
        int b10 = p8.e.b(this, d9 - 1);
        byte[][] bArr = (byte[][]) kotlin.collections.AbstractC2701j.n(L(), b9, b10 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (b9 <= b10) {
            int i12 = b9;
            int i13 = 0;
            while (true) {
                iArr[i13] = java.lang.Math.min(K()[i12] - i9, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = K()[L().length + i12];
                if (i12 == b10) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = b9 != 0 ? K()[b9 - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i9 - i15);
        return new o8.W(bArr, iArr);
    }

    @Override // o8.C3068h
    public o8.C3068h H() {
        return N().H();
    }

    @Override // o8.C3068h
    public void J(o8.C3065e buffer, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i11 = i9 + i10;
        int b9 = p8.e.b(this, i9);
        while (i9 < i11) {
            int i12 = b9 == 0 ? 0 : K()[b9 - 1];
            int i13 = K()[b9] - i12;
            int i14 = K()[L().length + b9];
            int min = java.lang.Math.min(i11, i13 + i12) - i9;
            int i15 = i14 + (i9 - i12);
            o8.U u9 = new o8.U(L()[b9], i15, i15 + min, true, false);
            o8.U u10 = buffer.f29958a;
            if (u10 == null) {
                u9.f29921g = u9;
                u9.f29920f = u9;
                buffer.f29958a = u9;
            } else {
                kotlin.jvm.internal.Intrinsics.c(u10);
                o8.U u11 = u10.f29921g;
                kotlin.jvm.internal.Intrinsics.c(u11);
                u11.c(u9);
            }
            i9 += min;
            b9++;
        }
        buffer.M(buffer.O() + i10);
    }

    public final int[] K() {
        return this.f29928g;
    }

    public final byte[][] L() {
        return this.f29927f;
    }

    public byte[] M() {
        byte[] bArr = new byte[D()];
        int length = L().length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            int i12 = K()[length + i9];
            int i13 = K()[i9];
            int i14 = i13 - i10;
            kotlin.collections.AbstractC2701j.f(L()[i9], bArr, i11, i12, i12 + i14);
            i11 += i14;
            i9++;
            i10 = i13;
        }
        return bArr;
    }

    @Override // o8.C3068h
    public java.lang.String a() {
        return N().a();
    }

    @Override // o8.C3068h
    public o8.C3068h c(java.lang.String algorithm) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(algorithm);
        int length = L().length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int i11 = K()[length + i9];
            int i12 = K()[i9];
            messageDigest.update(L()[i9], i11, i12 - i10);
            i9++;
            i10 = i12;
        }
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.Intrinsics.c(digest);
        return new o8.C3068h(digest);
    }

    @Override // o8.C3068h
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o8.C3068h) {
            o8.C3068h c3068h = (o8.C3068h) obj;
            if (c3068h.D() == D() && y(0, c3068h, 0, D())) {
                return true;
            }
        }
        return false;
    }

    @Override // o8.C3068h
    public int h() {
        return K()[L().length - 1];
    }

    @Override // o8.C3068h
    public int hashCode() {
        int g9 = g();
        if (g9 != 0) {
            return g9;
        }
        int length = L().length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < length) {
            int i12 = K()[length + i9];
            int i13 = K()[i9];
            byte[] bArr = L()[i9];
            int i14 = (i13 - i10) + i12;
            while (i12 < i14) {
                i11 = (i11 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i10 = i13;
        }
        A(i11);
        return i11;
    }

    @Override // o8.C3068h
    public java.lang.String k() {
        return N().k();
    }

    @Override // o8.C3068h
    public int m(byte[] other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return N().m(other, i9);
    }

    @Override // o8.C3068h
    public byte[] r() {
        return M();
    }

    @Override // o8.C3068h
    public byte s(int i9) {
        o8.AbstractC3062b.b(K()[L().length - 1], i9, 1L);
        int b9 = p8.e.b(this, i9);
        return L()[b9][(i9 - (b9 == 0 ? 0 : K()[b9 - 1])) + K()[L().length + b9]];
    }

    @Override // o8.C3068h
    public java.lang.String toString() {
        return N().toString();
    }

    @Override // o8.C3068h
    public int u(byte[] other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return N().u(other, i9);
    }

    @Override // o8.C3068h
    public boolean y(int i9, o8.C3068h other, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        if (i9 < 0 || i9 > D() - i11) {
            return false;
        }
        int i12 = i11 + i9;
        int b9 = p8.e.b(this, i9);
        while (i9 < i12) {
            int i13 = b9 == 0 ? 0 : K()[b9 - 1];
            int i14 = K()[b9] - i13;
            int i15 = K()[L().length + b9];
            int min = java.lang.Math.min(i12, i14 + i13) - i9;
            if (!other.z(i10, L()[b9], i15 + (i9 - i13), min)) {
                return false;
            }
            i10 += min;
            i9 += min;
            b9++;
        }
        return true;
    }

    @Override // o8.C3068h
    public boolean z(int i9, byte[] other, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        if (i9 < 0 || i9 > D() - i11 || i10 < 0 || i10 > other.length - i11) {
            return false;
        }
        int i12 = i11 + i9;
        int b9 = p8.e.b(this, i9);
        while (i9 < i12) {
            int i13 = b9 == 0 ? 0 : K()[b9 - 1];
            int i14 = K()[b9] - i13;
            int i15 = K()[L().length + b9];
            int min = java.lang.Math.min(i12, i14 + i13) - i9;
            if (!o8.AbstractC3062b.a(L()[b9], i15 + (i9 - i13), other, i10, min)) {
                return false;
            }
            i10 += min;
            i9 += min;
            b9++;
        }
        return true;
    }
}
