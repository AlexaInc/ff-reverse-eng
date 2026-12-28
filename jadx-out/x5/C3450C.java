package x5;

/* renamed from: x5.C, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3450C extends x5.G.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32291a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32292b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32293c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f32294d;

    /* renamed from: e, reason: collision with root package name */
    private final int f32295e;

    /* renamed from: f, reason: collision with root package name */
    private final s5.e f32296f;

    C3450C(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i9, s5.e eVar) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null appIdentifier");
        }
        this.f32291a = str;
        if (str2 == null) {
            throw new java.lang.NullPointerException("Null versionCode");
        }
        this.f32292b = str2;
        if (str3 == null) {
            throw new java.lang.NullPointerException("Null versionName");
        }
        this.f32293c = str3;
        if (str4 == null) {
            throw new java.lang.NullPointerException("Null installUuid");
        }
        this.f32294d = str4;
        this.f32295e = i9;
        if (eVar == null) {
            throw new java.lang.NullPointerException("Null developmentPlatformProvider");
        }
        this.f32296f = eVar;
    }

    @Override // x5.G.a
    public java.lang.String a() {
        return this.f32291a;
    }

    @Override // x5.G.a
    public int c() {
        return this.f32295e;
    }

    @Override // x5.G.a
    public s5.e d() {
        return this.f32296f;
    }

    @Override // x5.G.a
    public java.lang.String e() {
        return this.f32294d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.G.a) {
            x5.G.a aVar = (x5.G.a) obj;
            if (this.f32291a.equals(aVar.a()) && this.f32292b.equals(aVar.f()) && this.f32293c.equals(aVar.g()) && this.f32294d.equals(aVar.e()) && this.f32295e == aVar.c() && this.f32296f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.G.a
    public java.lang.String f() {
        return this.f32292b;
    }

    @Override // x5.G.a
    public java.lang.String g() {
        return this.f32293c;
    }

    public int hashCode() {
        return ((((((((((this.f32291a.hashCode() ^ 1000003) * 1000003) ^ this.f32292b.hashCode()) * 1000003) ^ this.f32293c.hashCode()) * 1000003) ^ this.f32294d.hashCode()) * 1000003) ^ this.f32295e) * 1000003) ^ this.f32296f.hashCode();
    }

    public java.lang.String toString() {
        return "AppData{appIdentifier=" + this.f32291a + ", versionCode=" + this.f32292b + ", versionName=" + this.f32293c + ", installUuid=" + this.f32294d + ", deliveryMechanism=" + this.f32295e + ", developmentPlatformProvider=" + this.f32296f + "}";
    }
}
