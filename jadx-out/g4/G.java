package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class G extends g4.H {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24122a;

    G(java.lang.String str) {
        this.f24122a = str;
    }

    @Override // g4.H
    protected final int a() {
        return 3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        g4.H h9 = (g4.H) obj;
        h9.a();
        java.lang.String str = this.f24122a;
        int length = str.length();
        java.lang.String str2 = ((g4.G) h9).f24122a;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g4.G.class == obj.getClass()) {
            return this.f24122a.equals(((g4.G) obj).f24122a);
        }
        return false;
    }

    public final int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{3, this.f24122a});
    }

    public final java.lang.String toString() {
        return "\"" + this.f24122a + "\"";
    }
}
