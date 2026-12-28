package x3;

import com.google.android.gms.common.Feature;
import z3.AbstractC2544i;

/* renamed from: x3.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2458E {

    /* renamed from: a, reason: collision with root package name */
    private final C2475b f23888a;

    /* renamed from: b, reason: collision with root package name */
    private final Feature f23889b;

    /* synthetic */ C2458E(C2475b c2475b, Feature feature, AbstractC2461H abstractC2461H) {
        this.f23888a = c2475b;
        this.f23889b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2458E)) {
            C2458E c2458e = (C2458E) obj;
            if (AbstractC2544i.a(this.f23888a, c2458e.f23888a) && AbstractC2544i.a(this.f23889b, c2458e.f23889b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f23888a, this.f23889b);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("key", this.f23888a).a("feature", this.f23889b).toString();
    }
}
