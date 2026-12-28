package k4;

import z3.AbstractC2544i;

/* renamed from: k4.c1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1713c1 {

    /* renamed from: a, reason: collision with root package name */
    private final L6 f20358a;

    /* renamed from: b, reason: collision with root package name */
    private final Boolean f20359b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f20360c;

    /* renamed from: d, reason: collision with root package name */
    private final C1915u6 f20361d;

    /* renamed from: e, reason: collision with root package name */
    private final C1765g9 f20362e;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC1767h0 f20363f;

    /* renamed from: g, reason: collision with root package name */
    private final AbstractC1767h0 f20364g;

    /* synthetic */ C1713c1(C1691a1 c1691a1, AbstractC1702b1 abstractC1702b1) {
        L6 l6;
        Boolean bool;
        C1765g9 c1765g9;
        AbstractC1767h0 abstractC1767h0;
        AbstractC1767h0 abstractC1767h02;
        l6 = c1691a1.f20339a;
        this.f20358a = l6;
        this.f20359b = null;
        bool = c1691a1.f20340b;
        this.f20360c = bool;
        this.f20361d = null;
        c1765g9 = c1691a1.f20341c;
        this.f20362e = c1765g9;
        abstractC1767h0 = c1691a1.f20342d;
        this.f20363f = abstractC1767h0;
        abstractC1767h02 = c1691a1.f20343e;
        this.f20364g = abstractC1767h02;
    }

    public final AbstractC1767h0 a() {
        return this.f20363f;
    }

    public final AbstractC1767h0 b() {
        return this.f20364g;
    }

    public final L6 c() {
        return this.f20358a;
    }

    public final C1765g9 d() {
        return this.f20362e;
    }

    public final Boolean e() {
        return this.f20360c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1713c1)) {
            return false;
        }
        C1713c1 c1713c1 = (C1713c1) obj;
        return AbstractC2544i.a(this.f20358a, c1713c1.f20358a) && AbstractC2544i.a(null, null) && AbstractC2544i.a(this.f20360c, c1713c1.f20360c) && AbstractC2544i.a(null, null) && AbstractC2544i.a(this.f20362e, c1713c1.f20362e) && AbstractC2544i.a(this.f20363f, c1713c1.f20363f) && AbstractC2544i.a(this.f20364g, c1713c1.f20364g);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f20358a, null, this.f20360c, null, this.f20362e, this.f20363f, this.f20364g);
    }
}
