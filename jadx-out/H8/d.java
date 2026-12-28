package H8;

/* loaded from: /home/user/ff_apk/classes3.dex */
class d implements H8.f {

    /* renamed from: a, reason: collision with root package name */
    protected final H8.a f1546a;

    /* renamed from: b, reason: collision with root package name */
    protected final H8.e f1547b;

    d(H8.a aVar, H8.e eVar) {
        this.f1546a = aVar;
        this.f1547b = eVar;
    }

    @Override // H8.f
    public H8.e a() {
        return this.f1547b;
    }

    @Override // H8.a
    public int b() {
        return this.f1546a.b() * this.f1547b.b();
    }

    @Override // H8.a
    public java.math.BigInteger c() {
        return this.f1546a.c();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8.d)) {
            return false;
        }
        H8.d dVar = (H8.d) obj;
        return this.f1546a.equals(dVar.f1546a) && this.f1547b.equals(dVar.f1547b);
    }

    public int hashCode() {
        return this.f1546a.hashCode() ^ J8.c.a(this.f1547b.hashCode(), 16);
    }
}
