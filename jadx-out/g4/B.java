package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
class B extends g4.C {

    /* renamed from: f, reason: collision with root package name */
    final g4.y f24114f;

    /* renamed from: g, reason: collision with root package name */
    final java.lang.Character f24115g;

    B(g4.y yVar, java.lang.Character ch) {
        this.f24114f = yVar;
        if (ch != null && yVar.b('=')) {
            throw new java.lang.IllegalArgumentException(g4.k.a("Padding character %s was already in alphabet", ch));
        }
        this.f24115g = ch;
    }

    @Override // g4.C
    void a(java.lang.Appendable appendable, byte[] bArr, int i9, int i10) {
        int i11 = 0;
        g4.j.e(0, i10, bArr.length);
        while (i11 < i10) {
            e(appendable, bArr, i11, java.lang.Math.min(this.f24114f.f24187f, i10 - i11));
            i11 += this.f24114f.f24187f;
        }
    }

    @Override // g4.C
    final int b(int i9) {
        g4.y yVar = this.f24114f;
        return yVar.f24186e * g4.E.a(i9, yVar.f24187f, java.math.RoundingMode.CEILING);
    }

    final void e(java.lang.Appendable appendable, byte[] bArr, int i9, int i10) {
        g4.j.e(i9, i9 + i10, bArr.length);
        int i11 = 0;
        g4.j.c(i10 <= this.f24114f.f24187f);
        long j9 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            j9 = (j9 | (bArr[i9 + i12] & 255)) << 8;
        }
        int i13 = ((i10 + 1) * 8) - this.f24114f.f24185d;
        while (i11 < i10 * 8) {
            g4.y yVar = this.f24114f;
            appendable.append(yVar.a(yVar.f24184c & ((int) (j9 >>> (i13 - i11)))));
            i11 += this.f24114f.f24185d;
        }
        if (this.f24115g != null) {
            while (i11 < this.f24114f.f24187f * 8) {
                this.f24115g.getClass();
                appendable.append('=');
                i11 += this.f24114f.f24185d;
            }
        }
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof g4.B) {
            g4.B b9 = (g4.B) obj;
            if (this.f24114f.equals(b9.f24114f)) {
                java.lang.Character ch = this.f24115g;
                java.lang.Character ch2 = b9.f24115g;
                if (ch == ch2) {
                    return true;
                }
                if (ch != null && ch.equals(ch2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f24114f.hashCode();
        java.lang.Character ch = this.f24115g;
        return hashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("BaseEncoding.");
        sb.append(this.f24114f);
        if (8 % this.f24114f.f24185d != 0) {
            if (this.f24115g == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.f24115g);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    B(java.lang.String str, java.lang.String str2, java.lang.Character ch) {
        this(new g4.y(str, str2.toCharArray()), ch);
    }
}
