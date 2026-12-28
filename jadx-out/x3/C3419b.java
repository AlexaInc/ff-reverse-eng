package x3;

/* renamed from: x3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3419b {

    /* renamed from: a, reason: collision with root package name */
    private final int f32199a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f32200b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.d f32201c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f32202d;

    private C3419b(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, java.lang.String str) {
        this.f32200b = aVar;
        this.f32201c = dVar;
        this.f32202d = str;
        this.f32199a = z3.AbstractC3517i.b(aVar, dVar, str);
    }

    public static x3.C3419b a(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, java.lang.String str) {
        return new x3.C3419b(aVar, dVar, str);
    }

    public final java.lang.String b() {
        return this.f32200b.c();
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x3.C3419b)) {
            return false;
        }
        x3.C3419b c3419b = (x3.C3419b) obj;
        return z3.AbstractC3517i.a(this.f32200b, c3419b.f32200b) && z3.AbstractC3517i.a(this.f32201c, c3419b.f32201c) && z3.AbstractC3517i.a(this.f32202d, c3419b.f32202d);
    }

    public final int hashCode() {
        return this.f32199a;
    }
}
