package x3;

/* renamed from: x3.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3402E {

    /* renamed from: a, reason: collision with root package name */
    private final x3.C3419b f32153a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.Feature f32154b;

    /* synthetic */ C3402E(x3.C3419b c3419b, com.google.android.gms.common.Feature feature, x3.AbstractC3405H abstractC3405H) {
        this.f32153a = c3419b;
        this.f32154b = feature;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj != null && (obj instanceof x3.C3402E)) {
            x3.C3402E c3402e = (x3.C3402E) obj;
            if (z3.AbstractC3517i.a(this.f32153a, c3402e.f32153a) && z3.AbstractC3517i.a(this.f32154b, c3402e.f32154b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f32153a, this.f32154b);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("key", this.f32153a).a("feature", this.f32154b).toString();
    }
}
