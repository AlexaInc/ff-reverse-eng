package g4;

import java.math.RoundingMode;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class B extends C {

    /* renamed from: f, reason: collision with root package name */
    final y f18914f;

    /* renamed from: g, reason: collision with root package name */
    final Character f18915g;

    B(y yVar, Character ch) {
        this.f18914f = yVar;
        if (ch != null && yVar.b('=')) {
            throw new IllegalArgumentException(k.a("Padding character %s was already in alphabet", ch));
        }
        this.f18915g = ch;
    }

    @Override // g4.C
    void a(Appendable appendable, byte[] bArr, int i5, int i6) {
        int i7 = 0;
        j.e(0, i6, bArr.length);
        while (i7 < i6) {
            e(appendable, bArr, i7, Math.min(this.f18914f.f18987f, i6 - i7));
            i7 += this.f18914f.f18987f;
        }
    }

    @Override // g4.C
    final int b(int i5) {
        y yVar = this.f18914f;
        return yVar.f18986e * E.a(i5, yVar.f18987f, RoundingMode.CEILING);
    }

    final void e(Appendable appendable, byte[] bArr, int i5, int i6) {
        j.e(i5, i5 + i6, bArr.length);
        int i7 = 0;
        j.c(i6 <= this.f18914f.f18987f);
        long j5 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            j5 = (j5 | (bArr[i5 + i8] & 255)) << 8;
        }
        int i9 = ((i6 + 1) * 8) - this.f18914f.f18985d;
        while (i7 < i6 * 8) {
            y yVar = this.f18914f;
            appendable.append(yVar.a(yVar.f18984c & ((int) (j5 >>> (i9 - i7)))));
            i7 += this.f18914f.f18985d;
        }
        if (this.f18915g != null) {
            while (i7 < this.f18914f.f18987f * 8) {
                this.f18915g.getClass();
                appendable.append('=');
                i7 += this.f18914f.f18985d;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            B b5 = (B) obj;
            if (this.f18914f.equals(b5.f18914f)) {
                Character ch = this.f18915g;
                Character ch2 = b5.f18915g;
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
        int hashCode = this.f18914f.hashCode();
        Character ch = this.f18915g;
        return hashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.f18914f);
        if (8 % this.f18914f.f18985d != 0) {
            if (this.f18915g == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.f18915g);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    B(String str, String str2, Character ch) {
        this(new y(str, str2.toCharArray()), ch);
    }
}
