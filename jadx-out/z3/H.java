package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f33049a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f33050b;

    /* renamed from: c, reason: collision with root package name */
    private final android.content.ComponentName f33051c;

    /* renamed from: d, reason: collision with root package name */
    private final int f33052d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f33053e;

    public H(java.lang.String str, java.lang.String str2, int i9, boolean z9) {
        z3.AbstractC3519k.f(str);
        this.f33049a = str;
        z3.AbstractC3519k.f(str2);
        this.f33050b = str2;
        this.f33051c = null;
        this.f33052d = 4225;
        this.f33053e = z9;
    }

    public final java.lang.String a() {
        return this.f33049a;
    }

    public final java.lang.String b() {
        return this.f33050b;
    }

    public final android.content.ComponentName c() {
        return this.f33051c;
    }

    public final boolean d() {
        return this.f33053e;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3.H)) {
            return false;
        }
        z3.H h9 = (z3.H) obj;
        return z3.AbstractC3517i.a(this.f33049a, h9.f33049a) && z3.AbstractC3517i.a(this.f33050b, h9.f33050b) && z3.AbstractC3517i.a(this.f33051c, h9.f33051c) && this.f33053e == h9.f33053e;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f33049a, this.f33050b, this.f33051c, 4225, java.lang.Boolean.valueOf(this.f33053e));
    }

    public final java.lang.String toString() {
        java.lang.String str = this.f33049a;
        if (str != null) {
            return str;
        }
        android.content.ComponentName componentName = this.f33051c;
        z3.AbstractC3519k.l(componentName);
        return componentName.flattenToString();
    }
}
