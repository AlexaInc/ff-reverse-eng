package a3;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d extends n {

    /* renamed from: a, reason: collision with root package name */
    private final List f3864a;

    d(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f3864a = list;
    }

    @Override // a3.n
    public List c() {
        return this.f3864a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return this.f3864a.equals(((n) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f3864a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f3864a + "}";
    }
}
