package Z2;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a extends Z2.d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f5952a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f5953b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.f f5954c;

    /* renamed from: d, reason: collision with root package name */
    private final Z2.g f5955d;

    a(java.lang.Integer num, java.lang.Object obj, Z2.f fVar, Z2.g gVar, Z2.e eVar) {
        this.f5952a = num;
        if (obj == null) {
            throw new java.lang.NullPointerException("Null payload");
        }
        this.f5953b = obj;
        if (fVar == null) {
            throw new java.lang.NullPointerException("Null priority");
        }
        this.f5954c = fVar;
        this.f5955d = gVar;
    }

    @Override // Z2.d
    public java.lang.Integer a() {
        return this.f5952a;
    }

    @Override // Z2.d
    public Z2.e b() {
        return null;
    }

    @Override // Z2.d
    public java.lang.Object c() {
        return this.f5953b;
    }

    @Override // Z2.d
    public Z2.f d() {
        return this.f5954c;
    }

    @Override // Z2.d
    public Z2.g e() {
        return this.f5955d;
    }

    public boolean equals(java.lang.Object obj) {
        Z2.g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z2.d) {
            Z2.d dVar = (Z2.d) obj;
            java.lang.Integer num = this.f5952a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f5953b.equals(dVar.c()) && this.f5954c.equals(dVar.d()) && ((gVar = this.f5955d) != null ? gVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        java.lang.Integer num = this.f5952a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f5953b.hashCode()) * 1000003) ^ this.f5954c.hashCode()) * 1000003;
        Z2.g gVar = this.f5955d;
        return (hashCode ^ (gVar != null ? gVar.hashCode() : 0)) * 1000003;
    }

    public java.lang.String toString() {
        return "Event{code=" + this.f5952a + ", payload=" + this.f5953b + ", priority=" + this.f5954c + ", productData=" + this.f5955d + ", eventContext=" + ((java.lang.Object) null) + "}";
    }
}
