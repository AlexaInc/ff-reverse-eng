package g4;

import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class y {

    /* renamed from: a, reason: collision with root package name */
    private final String f18982a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f18983b;

    /* renamed from: c, reason: collision with root package name */
    final int f18984c;

    /* renamed from: d, reason: collision with root package name */
    final int f18985d;

    /* renamed from: e, reason: collision with root package name */
    final int f18986e;

    /* renamed from: f, reason: collision with root package name */
    final int f18987f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f18988g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f18989h;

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

    final char a(int i5) {
        return this.f18983b[i5];
    }

    public final boolean b(char c5) {
        return this.f18988g[61] != -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            boolean z5 = yVar.f18989h;
            if (Arrays.equals(this.f18983b, yVar.f18983b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18983b) + 1237;
    }

    public final String toString() {
        return this.f18982a;
    }

    private y(String str, char[] cArr, byte[] bArr, boolean z5) {
        this.f18982a = str;
        cArr.getClass();
        this.f18983b = cArr;
        try {
            int length = cArr.length;
            int b5 = E.b(length, RoundingMode.UNNECESSARY);
            this.f18985d = b5;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(b5);
            int i5 = 1 << (3 - numberOfTrailingZeros);
            this.f18986e = i5;
            this.f18987f = b5 >> numberOfTrailingZeros;
            this.f18984c = length - 1;
            this.f18988g = bArr;
            boolean[] zArr = new boolean[i5];
            for (int i6 = 0; i6 < this.f18987f; i6++) {
                zArr[E.a(i6 * 8, this.f18985d, RoundingMode.CEILING)] = true;
            }
            this.f18989h = false;
        } catch (ArithmeticException e5) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e5);
        }
    }
}
