package U0;

import P0.AbstractC0284e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2666a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2667b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2668c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f2669d;

    public e(boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f2666a = z5;
        this.f2667b = z6;
        this.f2668c = z7;
        this.f2669d = z8;
    }

    public final boolean a() {
        return this.f2666a;
    }

    public final boolean b() {
        return this.f2668c;
    }

    public final boolean c() {
        return this.f2669d;
    }

    public final boolean d() {
        return this.f2667b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2666a == eVar.f2666a && this.f2667b == eVar.f2667b && this.f2668c == eVar.f2668c && this.f2669d == eVar.f2669d;
    }

    public int hashCode() {
        return (((((AbstractC0284e.a(this.f2666a) * 31) + AbstractC0284e.a(this.f2667b)) * 31) + AbstractC0284e.a(this.f2668c)) * 31) + AbstractC0284e.a(this.f2669d);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f2666a + ", isValidated=" + this.f2667b + ", isMetered=" + this.f2668c + ", isNotRoaming=" + this.f2669d + ')';
    }
}
