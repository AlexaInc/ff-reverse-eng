package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class k implements j$.time.format.InterfaceC2132e {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.format.InterfaceC2132e f25105a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25106b;

    /* renamed from: c, reason: collision with root package name */
    public final char f25107c;

    @Override // j$.time.format.InterfaceC2132e
    public final int o(j$.time.format.v vVar, java.lang.CharSequence charSequence, int i9) {
        boolean z9 = vVar.f25147c;
        if (i9 > charSequence.length()) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (i9 == charSequence.length()) {
            return ~i9;
        }
        int i10 = this.f25106b + i9;
        if (i10 > charSequence.length()) {
            if (z9) {
                return ~i9;
            }
            i10 = charSequence.length();
        }
        int i11 = i9;
        while (i11 < i10 && vVar.a(charSequence.charAt(i11), this.f25107c)) {
            i11++;
        }
        int o9 = this.f25105a.o(vVar, charSequence.subSequence(0, i10), i11);
        return (o9 == i10 || !z9) ? o9 : ~(i9 + i11);
    }

    public k(j$.time.format.InterfaceC2132e interfaceC2132e, int i9, char c9) {
        this.f25105a = interfaceC2132e;
        this.f25106b = i9;
        this.f25107c = c9;
    }

    @Override // j$.time.format.InterfaceC2132e
    public final boolean m(j$.time.format.y yVar, java.lang.StringBuilder sb) {
        int length = sb.length();
        if (!this.f25105a.m(yVar, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i9 = this.f25106b;
        if (length2 <= i9) {
            for (int i10 = 0; i10 < i9 - length2; i10++) {
                sb.insert(length, this.f25107c);
            }
            return true;
        }
        throw new j$.time.b("Cannot print as output of " + length2 + " characters exceeds pad width of " + i9);
    }

    public final java.lang.String toString() {
        java.lang.String str;
        char c9 = this.f25107c;
        if (c9 == ' ') {
            str = ")";
        } else {
            str = ",'" + c9 + "')";
        }
        return "Pad(" + this.f25105a + "," + this.f25106b + str;
    }
}
