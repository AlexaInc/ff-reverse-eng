package k;

import k.AbstractC1674a;
import l.C1974a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f extends AbstractC1674a.e {

    /* renamed from: a, reason: collision with root package name */
    private final C1974a f19562a;

    /* renamed from: b, reason: collision with root package name */
    private final long f19563b;

    f(C1974a c1974a, long j5) {
        if (c1974a == null) {
            throw new NullPointerException("Null connectionClient");
        }
        this.f19562a = c1974a;
        this.f19563b = j5;
    }

    @Override // k.AbstractC1674a.e
    C1974a a() {
        return this.f19562a;
    }

    @Override // k.AbstractC1674a.e
    long b() {
        return this.f19563b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1674a.e) {
            AbstractC1674a.e eVar = (AbstractC1674a.e) obj;
            if (this.f19562a.equals(eVar.a()) && this.f19563b == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f19562a.hashCode() ^ 1000003) * 1000003;
        long j5 = this.f19563b;
        return hashCode ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public String toString() {
        return "ConnectionPair{connectionClient=" + this.f19562a + ", connectionId=" + this.f19563b + "}";
    }
}
