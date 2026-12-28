package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class z extends g4.B {

    /* renamed from: h, reason: collision with root package name */
    final char[] f24190h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    z(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            g4.y r4 = new g4.y
            java.lang.String r5 = "base16()"
            java.lang.String r0 = "0123456789ABCDEF"
            char[] r0 = r0.toCharArray()
            r4.<init>(r5, r0)
            r5 = 0
            r3.<init>(r4, r5)
            r5 = 512(0x200, float:7.17E-43)
            char[] r5 = new char[r5]
            r3.f24190h = r5
            char[] r5 = g4.y.c(r4)
            int r5 = r5.length
            r0 = 16
            r1 = 0
            if (r5 != r0) goto L23
            r5 = 1
            goto L24
        L23:
            r5 = 0
        L24:
            g4.j.c(r5)
        L27:
            r5 = 256(0x100, float:3.59E-43)
            if (r1 >= r5) goto L44
            char[] r5 = r3.f24190h
            int r0 = r1 >>> 4
            char r0 = r4.a(r0)
            r5[r1] = r0
            char[] r5 = r3.f24190h
            r0 = r1 | 256(0x100, float:3.59E-43)
            r2 = r1 & 15
            char r2 = r4.a(r2)
            r5[r0] = r2
            int r1 = r1 + 1
            goto L27
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.z.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // g4.B, g4.C
    final void a(java.lang.Appendable appendable, byte[] bArr, int i9, int i10) {
        g4.j.e(0, i10, bArr.length);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = bArr[i11] & 255;
            appendable.append(this.f24190h[i12]);
            appendable.append(this.f24190h[i12 | 256]);
        }
    }
}
