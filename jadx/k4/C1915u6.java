package k4;

import z3.AbstractC2544i;

/* renamed from: k4.u6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1915u6 {

    /* renamed from: a, reason: collision with root package name */
    private final EnumC1893s6 f20557a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f20558b;

    /* renamed from: c, reason: collision with root package name */
    private final Integer f20559c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f20560d;

    /* synthetic */ C1915u6(C1882r6 c1882r6, AbstractC1904t6 abstractC1904t6) {
        EnumC1893s6 enumC1893s6;
        Integer num;
        enumC1893s6 = c1882r6.f20511a;
        this.f20557a = enumC1893s6;
        num = c1882r6.f20512b;
        this.f20558b = num;
        this.f20559c = null;
        this.f20560d = null;
    }

    public final EnumC1893s6 a() {
        return this.f20557a;
    }

    public final Integer b() {
        return this.f20558b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1915u6)) {
            return false;
        }
        C1915u6 c1915u6 = (C1915u6) obj;
        return AbstractC2544i.a(this.f20557a, c1915u6.f20557a) && AbstractC2544i.a(this.f20558b, c1915u6.f20558b) && AbstractC2544i.a(null, null) && AbstractC2544i.a(null, null);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f20557a, this.f20558b, null, null);
    }
}
