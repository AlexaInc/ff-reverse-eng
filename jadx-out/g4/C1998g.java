package g4;

/* renamed from: g4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1998g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24156a;

    /* renamed from: b, reason: collision with root package name */
    private final g4.C1996e f24157b;

    /* renamed from: c, reason: collision with root package name */
    private g4.C1996e f24158c;

    /* synthetic */ C1998g(java.lang.String str, g4.AbstractC1997f abstractC1997f) {
        g4.C1996e c1996e = new g4.C1996e(null);
        this.f24157b = c1996e;
        this.f24158c = c1996e;
        str.getClass();
        this.f24156a = str;
    }

    public final g4.C1998g a(java.lang.String str, int i9) {
        java.lang.String valueOf = java.lang.String.valueOf(i9);
        g4.C1994c c1994c = new g4.C1994c(null);
        this.f24158c.f24155c = c1994c;
        this.f24158c = c1994c;
        c1994c.f24154b = valueOf;
        c1994c.f24153a = "errorCode";
        return this;
    }

    public final g4.C1998g b(java.lang.String str, java.lang.Object obj) {
        g4.C1996e c1996e = new g4.C1996e(null);
        this.f24158c.f24155c = c1996e;
        this.f24158c = c1996e;
        c1996e.f24154b = obj;
        c1996e.f24153a = str;
        return this;
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
        sb.append(this.f24156a);
        sb.append('{');
        g4.C1996e c1996e = this.f24157b.f24155c;
        java.lang.String str = "";
        while (c1996e != null) {
            java.lang.Object obj = c1996e.f24154b;
            boolean z9 = c1996e instanceof g4.C1994c;
            sb.append(str);
            java.lang.String str2 = c1996e.f24153a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((java.lang.CharSequence) java.util.Arrays.deepToString(new java.lang.Object[]{obj}), 1, r3.length() - 1);
            }
            c1996e = c1996e.f24155c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
