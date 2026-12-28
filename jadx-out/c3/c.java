package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c extends c3.h {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f12360a;

    /* renamed from: b, reason: collision with root package name */
    private final l3.InterfaceC2712a f12361b;

    /* renamed from: c, reason: collision with root package name */
    private final l3.InterfaceC2712a f12362c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f12363d;

    c(android.content.Context context, l3.InterfaceC2712a interfaceC2712a, l3.InterfaceC2712a interfaceC2712a2, java.lang.String str) {
        if (context == null) {
            throw new java.lang.NullPointerException("Null applicationContext");
        }
        this.f12360a = context;
        if (interfaceC2712a == null) {
            throw new java.lang.NullPointerException("Null wallClock");
        }
        this.f12361b = interfaceC2712a;
        if (interfaceC2712a2 == null) {
            throw new java.lang.NullPointerException("Null monotonicClock");
        }
        this.f12362c = interfaceC2712a2;
        if (str == null) {
            throw new java.lang.NullPointerException("Null backendName");
        }
        this.f12363d = str;
    }

    @Override // c3.h
    public android.content.Context b() {
        return this.f12360a;
    }

    @Override // c3.h
    public java.lang.String c() {
        return this.f12363d;
    }

    @Override // c3.h
    public l3.InterfaceC2712a d() {
        return this.f12362c;
    }

    @Override // c3.h
    public l3.InterfaceC2712a e() {
        return this.f12361b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c3.h) {
            c3.h hVar = (c3.h) obj;
            if (this.f12360a.equals(hVar.b()) && this.f12361b.equals(hVar.e()) && this.f12362c.equals(hVar.d()) && this.f12363d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f12360a.hashCode() ^ 1000003) * 1000003) ^ this.f12361b.hashCode()) * 1000003) ^ this.f12362c.hashCode()) * 1000003) ^ this.f12363d.hashCode();
    }

    public java.lang.String toString() {
        return "CreationContext{applicationContext=" + this.f12360a + ", wallClock=" + this.f12361b + ", monotonicClock=" + this.f12362c + ", backendName=" + this.f12363d + "}";
    }
}
