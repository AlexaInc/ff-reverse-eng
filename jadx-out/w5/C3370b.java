package w5;

/* renamed from: w5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3370b extends w5.j {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f31896b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f31897c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f31898d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f31899e;

    /* renamed from: f, reason: collision with root package name */
    private final long f31900f;

    C3370b(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null rolloutId");
        }
        this.f31896b = str;
        if (str2 == null) {
            throw new java.lang.NullPointerException("Null parameterKey");
        }
        this.f31897c = str2;
        if (str3 == null) {
            throw new java.lang.NullPointerException("Null parameterValue");
        }
        this.f31898d = str3;
        if (str4 == null) {
            throw new java.lang.NullPointerException("Null variantId");
        }
        this.f31899e = str4;
        this.f31900f = j9;
    }

    @Override // w5.j
    public java.lang.String c() {
        return this.f31897c;
    }

    @Override // w5.j
    public java.lang.String d() {
        return this.f31898d;
    }

    @Override // w5.j
    public java.lang.String e() {
        return this.f31896b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w5.j) {
            w5.j jVar = (w5.j) obj;
            if (this.f31896b.equals(jVar.e()) && this.f31897c.equals(jVar.c()) && this.f31898d.equals(jVar.d()) && this.f31899e.equals(jVar.g()) && this.f31900f == jVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // w5.j
    public long f() {
        return this.f31900f;
    }

    @Override // w5.j
    public java.lang.String g() {
        return this.f31899e;
    }

    public int hashCode() {
        int hashCode = (((((((this.f31896b.hashCode() ^ 1000003) * 1000003) ^ this.f31897c.hashCode()) * 1000003) ^ this.f31898d.hashCode()) * 1000003) ^ this.f31899e.hashCode()) * 1000003;
        long j9 = this.f31900f;
        return hashCode ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "RolloutAssignment{rolloutId=" + this.f31896b + ", parameterKey=" + this.f31897c + ", parameterValue=" + this.f31898d + ", variantId=" + this.f31899e + ", templateVersion=" + this.f31900f + "}";
    }
}
