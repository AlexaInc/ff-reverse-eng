package k4;

import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class I implements InterfaceC1898t0 {

    /* renamed from: a, reason: collision with root package name */
    private transient Set f19825a;

    /* renamed from: b, reason: collision with root package name */
    private transient Map f19826b;

    I() {
    }

    abstract Map c();

    abstract Set d();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC1898t0) {
            return k().equals(((InterfaceC1898t0) obj).k());
        }
        return false;
    }

    public final int hashCode() {
        return k().hashCode();
    }

    @Override // k4.InterfaceC1898t0
    public final Set i() {
        Set set = this.f19825a;
        if (set != null) {
            return set;
        }
        Set d5 = d();
        this.f19825a = d5;
        return d5;
    }

    @Override // k4.InterfaceC1898t0
    public final Map k() {
        Map map = this.f19826b;
        if (map != null) {
            return map;
        }
        Map c5 = c();
        this.f19826b = c5;
        return c5;
    }

    public final String toString() {
        return k().toString();
    }
}
