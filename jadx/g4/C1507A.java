package g4;

/* renamed from: g4.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1507A extends B {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    C1507A(java.lang.String r2, java.lang.String r3, java.lang.Character r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: g4.C1507A.<init>(java.lang.String, java.lang.String, java.lang.Character):void");
    }

    @Override // g4.B, g4.C
    final void a(Appendable appendable, byte[] bArr, int i5, int i6) {
        int i7 = 0;
        j.e(0, i6, bArr.length);
        for (int i8 = i6; i8 >= 3; i8 -= 3) {
            int i9 = bArr[i7] & 255;
            int i10 = ((bArr[i7 + 1] & 255) << 8) | (i9 << 16) | (bArr[i7 + 2] & 255);
            appendable.append(this.f18914f.a(i10 >>> 18));
            appendable.append(this.f18914f.a((i10 >>> 12) & 63));
            appendable.append(this.f18914f.a((i10 >>> 6) & 63));
            appendable.append(this.f18914f.a(i10 & 63));
            i7 += 3;
        }
        if (i7 < i6) {
            e(appendable, bArr, i7, i6 - i7);
        }
    }
}
