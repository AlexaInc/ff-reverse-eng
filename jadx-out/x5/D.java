package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class D extends x5.G.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f32297a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32298b;

    /* renamed from: c, reason: collision with root package name */
    private final int f32299c;

    /* renamed from: d, reason: collision with root package name */
    private final long f32300d;

    /* renamed from: e, reason: collision with root package name */
    private final long f32301e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f32302f;

    /* renamed from: g, reason: collision with root package name */
    private final int f32303g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f32304h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f32305i;

    D(int i9, java.lang.String str, int i10, long j9, long j10, boolean z9, int i11, java.lang.String str2, java.lang.String str3) {
        this.f32297a = i9;
        if (str == null) {
            throw new java.lang.NullPointerException("Null model");
        }
        this.f32298b = str;
        this.f32299c = i10;
        this.f32300d = j9;
        this.f32301e = j10;
        this.f32302f = z9;
        this.f32303g = i11;
        if (str2 == null) {
            throw new java.lang.NullPointerException("Null manufacturer");
        }
        this.f32304h = str2;
        if (str3 == null) {
            throw new java.lang.NullPointerException("Null modelClass");
        }
        this.f32305i = str3;
    }

    @Override // x5.G.b
    public int a() {
        return this.f32297a;
    }

    @Override // x5.G.b
    public int b() {
        return this.f32299c;
    }

    @Override // x5.G.b
    public long d() {
        return this.f32301e;
    }

    @Override // x5.G.b
    public boolean e() {
        return this.f32302f;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.G.b) {
            x5.G.b bVar = (x5.G.b) obj;
            if (this.f32297a == bVar.a() && this.f32298b.equals(bVar.g()) && this.f32299c == bVar.b() && this.f32300d == bVar.j() && this.f32301e == bVar.d() && this.f32302f == bVar.e() && this.f32303g == bVar.i() && this.f32304h.equals(bVar.f()) && this.f32305i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.G.b
    public java.lang.String f() {
        return this.f32304h;
    }

    @Override // x5.G.b
    public java.lang.String g() {
        return this.f32298b;
    }

    @Override // x5.G.b
    public java.lang.String h() {
        return this.f32305i;
    }

    public int hashCode() {
        int hashCode = (((((this.f32297a ^ 1000003) * 1000003) ^ this.f32298b.hashCode()) * 1000003) ^ this.f32299c) * 1000003;
        long j9 = this.f32300d;
        int i9 = (hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f32301e;
        return ((((((((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (this.f32302f ? 1231 : 1237)) * 1000003) ^ this.f32303g) * 1000003) ^ this.f32304h.hashCode()) * 1000003) ^ this.f32305i.hashCode();
    }

    @Override // x5.G.b
    public int i() {
        return this.f32303g;
    }

    @Override // x5.G.b
    public long j() {
        return this.f32300d;
    }

    public java.lang.String toString() {
        return "DeviceData{arch=" + this.f32297a + ", model=" + this.f32298b + ", availableProcessors=" + this.f32299c + ", totalRam=" + this.f32300d + ", diskSpace=" + this.f32301e + ", isEmulator=" + this.f32302f + ", state=" + this.f32303g + ", manufacturer=" + this.f32304h + ", modelClass=" + this.f32305i + "}";
    }
}
