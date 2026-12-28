package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class E extends x5.G.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32306a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32307b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f32308c;

    E(java.lang.String str, java.lang.String str2, boolean z9) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null osRelease");
        }
        this.f32306a = str;
        if (str2 == null) {
            throw new java.lang.NullPointerException("Null osCodeName");
        }
        this.f32307b = str2;
        this.f32308c = z9;
    }

    @Override // x5.G.c
    public boolean b() {
        return this.f32308c;
    }

    @Override // x5.G.c
    public java.lang.String c() {
        return this.f32307b;
    }

    @Override // x5.G.c
    public java.lang.String d() {
        return this.f32306a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.G.c) {
            x5.G.c cVar = (x5.G.c) obj;
            if (this.f32306a.equals(cVar.d()) && this.f32307b.equals(cVar.c()) && this.f32308c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f32306a.hashCode() ^ 1000003) * 1000003) ^ this.f32307b.hashCode()) * 1000003) ^ (this.f32308c ? 1231 : 1237);
    }

    public java.lang.String toString() {
        return "OsData{osRelease=" + this.f32306a + ", osCodeName=" + this.f32307b + ", isRooted=" + this.f32308c + "}";
    }
}
