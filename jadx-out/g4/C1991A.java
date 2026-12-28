package g4;

/* renamed from: g4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1991A extends g4.B {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    C1991A(java.lang.String r2, java.lang.String r3, java.lang.Character r4) {
        /*
            r1 = this;
            g4.y r0 = new g4.y
            char[] r3 = r3.toCharArray()
            r0.<init>(r2, r3)
            r1.<init>(r0, r4)
            char[] r2 = g4.y.c(r0)
            int r2 = r2.length
            r3 = 64
            if (r2 != r3) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            g4.j.c(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.C1991A.<init>(java.lang.String, java.lang.String, java.lang.Character):void");
    }

    @Override // g4.B, g4.C
    final void a(java.lang.Appendable appendable, byte[] bArr, int i9, int i10) {
        int i11 = 0;
        g4.j.e(0, i10, bArr.length);
        for (int i12 = i10; i12 >= 3; i12 -= 3) {
            int i13 = bArr[i11] & 255;
            int i14 = ((bArr[i11 + 1] & 255) << 8) | (i13 << 16) | (bArr[i11 + 2] & 255);
            appendable.append(this.f24114f.a(i14 >>> 18));
            appendable.append(this.f24114f.a((i14 >>> 12) & 63));
            appendable.append(this.f24114f.a((i14 >>> 6) & 63));
            appendable.append(this.f24114f.a(i14 & 63));
            i11 += 3;
        }
        if (i11 < i10) {
            e(appendable, bArr, i11, i10 - i11);
        }
    }
}
