package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class y {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24182a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f24183b;

    /* renamed from: c, reason: collision with root package name */
    final int f24184c;

    /* renamed from: d, reason: collision with root package name */
    final int f24185d;

    /* renamed from: e, reason: collision with root package name */
    final int f24186e;

    /* renamed from: f, reason: collision with root package name */
    final int f24187f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f24188g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f24189h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    y(java.lang.String r10, char[] r11) {
        /*
            r9 = this;
            r0 = 128(0x80, float:1.8E-43)
            byte[] r1 = new byte[r0]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r3 = 0
            r4 = 0
        La:
            int r5 = r11.length
            if (r4 >= r5) goto L2b
            char r5 = r11[r4]
            r6 = 1
            if (r5 >= r0) goto L14
            r7 = 1
            goto L15
        L14:
            r7 = 0
        L15:
            java.lang.String r8 = "Non-ASCII character: %s"
            g4.j.d(r7, r8, r5)
            r7 = r1[r5]
            if (r7 != r2) goto L1f
            goto L20
        L1f:
            r6 = 0
        L20:
            java.lang.String r7 = "Duplicate character: %s"
            g4.j.d(r6, r7, r5)
            byte r6 = (byte) r4
            r1[r5] = r6
            int r4 = r4 + 1
            goto La
        L2b:
            r9.<init>(r10, r11, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.y.<init>(java.lang.String, char[]):void");
    }

    final char a(int i9) {
        return this.f24183b[i9];
    }

    public final boolean b(char c9) {
        return this.f24188g[61] != -1;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof g4.y) {
            g4.y yVar = (g4.y) obj;
            boolean z9 = yVar.f24189h;
            if (java.util.Arrays.equals(this.f24183b, yVar.f24183b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return java.util.Arrays.hashCode(this.f24183b) + 1237;
    }

    public final java.lang.String toString() {
        return this.f24182a;
    }

    private y(java.lang.String str, char[] cArr, byte[] bArr, boolean z9) {
        this.f24182a = str;
        cArr.getClass();
        this.f24183b = cArr;
        try {
            int length = cArr.length;
            int b9 = g4.E.b(length, java.math.RoundingMode.UNNECESSARY);
            this.f24185d = b9;
            int numberOfTrailingZeros = java.lang.Integer.numberOfTrailingZeros(b9);
            int i9 = 1 << (3 - numberOfTrailingZeros);
            this.f24186e = i9;
            this.f24187f = b9 >> numberOfTrailingZeros;
            this.f24184c = length - 1;
            this.f24188g = bArr;
            boolean[] zArr = new boolean[i9];
            for (int i10 = 0; i10 < this.f24187f; i10++) {
                zArr[g4.E.a(i10 * 8, this.f24185d, java.math.RoundingMode.CEILING)] = true;
            }
            this.f24189h = false;
        } catch (java.lang.ArithmeticException e9) {
            throw new java.lang.IllegalArgumentException("Illegal alphabet length " + cArr.length, e9);
        }
    }
}
