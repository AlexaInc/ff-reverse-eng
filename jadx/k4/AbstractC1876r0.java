package k4;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* renamed from: k4.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1876r0 extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    private transient Set f20505a;

    /* renamed from: b, reason: collision with root package name */
    private transient Collection f20506b;

    AbstractC1876r0() {
    }

    abstract Set c();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f20505a;
        if (set != null) {
            return set;
        }
        Set c5 = c();
        this.f20505a = c5;
        return c5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f20506b;
        if (collection != null) {
            return collection;
        }
        C1866q0 c1866q0 = new C1866q0(this);
        this.f20506b = c1866q0;
        return c1866q0;
    }
}
