package k4;

import z3.AbstractC2544i;

/* renamed from: k4.g9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1765g9 {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC1767h0 f20415a;

    /* synthetic */ C1765g9(C1743e9 c1743e9, AbstractC1754f9 abstractC1754f9) {
        AbstractC1767h0 abstractC1767h0;
        abstractC1767h0 = c1743e9.f20402a;
        this.f20415a = abstractC1767h0;
    }

    public final AbstractC1767h0 a() {
        return this.f20415a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1765g9) {
            return AbstractC2544i.a(this.f20415a, ((C1765g9) obj).f20415a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f20415a);
    }
}
