package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f3986a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3987b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f3988c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f3989d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3990e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f3991f;

    public j(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List list) {
        this.f3986a = (java.lang.String) V.g.g(str);
        this.f3987b = (java.lang.String) V.g.g(str2);
        this.f3988c = (java.lang.String) V.g.g(str3);
        this.f3989d = (java.util.List) V.g.g(list);
        this.f3991f = a(str, str2, str3);
    }

    private java.lang.String a(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public java.util.List b() {
        return this.f3989d;
    }

    public int c() {
        return this.f3990e;
    }

    java.lang.String d() {
        return this.f3991f;
    }

    public java.lang.String e() {
        return this.f3986a;
    }

    public java.lang.String f() {
        return this.f3987b;
    }

    public java.lang.String g() {
        return this.f3988c;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3986a + ", mProviderPackage: " + this.f3987b + ", mQuery: " + this.f3988c + ", mCertificates:");
        for (int i9 = 0; i9 < this.f3989d.size(); i9++) {
            sb.append(" [");
            java.util.List list = (java.util.List) this.f3989d.get(i9);
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb.append(" \"");
                sb.append(android.util.Base64.encodeToString((byte[]) list.get(i10), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f3990e);
        return sb.toString();
    }
}
