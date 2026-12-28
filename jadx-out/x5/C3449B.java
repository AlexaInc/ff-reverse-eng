package x5;

/* renamed from: x5.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3449B extends x5.G {

    /* renamed from: a, reason: collision with root package name */
    private final x5.G.a f32288a;

    /* renamed from: b, reason: collision with root package name */
    private final x5.G.c f32289b;

    /* renamed from: c, reason: collision with root package name */
    private final x5.G.b f32290c;

    C3449B(x5.G.a aVar, x5.G.c cVar, x5.G.b bVar) {
        if (aVar == null) {
            throw new java.lang.NullPointerException("Null appData");
        }
        this.f32288a = aVar;
        if (cVar == null) {
            throw new java.lang.NullPointerException("Null osData");
        }
        this.f32289b = cVar;
        if (bVar == null) {
            throw new java.lang.NullPointerException("Null deviceData");
        }
        this.f32290c = bVar;
    }

    @Override // x5.G
    public x5.G.a a() {
        return this.f32288a;
    }

    @Override // x5.G
    public x5.G.b c() {
        return this.f32290c;
    }

    @Override // x5.G
    public x5.G.c d() {
        return this.f32289b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.G) {
            x5.G g9 = (x5.G) obj;
            if (this.f32288a.equals(g9.a()) && this.f32289b.equals(g9.d()) && this.f32290c.equals(g9.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f32288a.hashCode() ^ 1000003) * 1000003) ^ this.f32289b.hashCode()) * 1000003) ^ this.f32290c.hashCode();
    }

    public java.lang.String toString() {
        return "StaticSessionData{appData=" + this.f32288a + ", osData=" + this.f32289b + ", deviceData=" + this.f32290c + "}";
    }
}
