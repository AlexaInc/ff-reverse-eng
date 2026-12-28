package j$.time.format;

/* renamed from: j$.time.format.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2130c implements j$.time.format.InterfaceC2132e {

    /* renamed from: a, reason: collision with root package name */
    public final char f25087a;

    public C2130c(char c9) {
        this.f25087a = c9;
    }

    @Override // j$.time.format.InterfaceC2132e
    public final boolean m(j$.time.format.y yVar, java.lang.StringBuilder sb) {
        sb.append(this.f25087a);
        return true;
    }

    @Override // j$.time.format.InterfaceC2132e
    public final int o(j$.time.format.v vVar, java.lang.CharSequence charSequence, int i9) {
        if (i9 == charSequence.length()) {
            return ~i9;
        }
        char charAt = charSequence.charAt(i9);
        char c9 = this.f25087a;
        return (charAt == c9 || (!vVar.f25146b && (java.lang.Character.toUpperCase(charAt) == java.lang.Character.toUpperCase(c9) || java.lang.Character.toLowerCase(charAt) == java.lang.Character.toLowerCase(c9)))) ? i9 + 1 : ~i9;
    }

    public final java.lang.String toString() {
        char c9 = this.f25087a;
        if (c9 == '\'') {
            return "''";
        }
        return "'" + c9 + "'";
    }
}
