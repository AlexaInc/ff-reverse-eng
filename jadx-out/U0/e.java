package U0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4727a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4728b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4729c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f4730d;

    public e(boolean z9, boolean z10, boolean z11, boolean z12) {
        this.f4727a = z9;
        this.f4728b = z10;
        this.f4729c = z11;
        this.f4730d = z12;
    }

    public final boolean a() {
        return this.f4727a;
    }

    public final boolean b() {
        return this.f4729c;
    }

    public final boolean c() {
        return this.f4730d;
    }

    public final boolean d() {
        return this.f4728b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0.e)) {
            return false;
        }
        U0.e eVar = (U0.e) obj;
        return this.f4727a == eVar.f4727a && this.f4728b == eVar.f4728b && this.f4729c == eVar.f4729c && this.f4730d == eVar.f4730d;
    }

    public int hashCode() {
        return (((((P0.AbstractC0566e.a(this.f4727a) * 31) + P0.AbstractC0566e.a(this.f4728b)) * 31) + P0.AbstractC0566e.a(this.f4729c)) * 31) + P0.AbstractC0566e.a(this.f4730d);
    }

    public java.lang.String toString() {
        return "NetworkState(isConnected=" + this.f4727a + ", isValidated=" + this.f4728b + ", isMetered=" + this.f4729c + ", isNotRoaming=" + this.f4730d + ')';
    }
}
