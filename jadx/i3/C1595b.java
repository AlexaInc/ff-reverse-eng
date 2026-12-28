package i3;

import java.util.Map;
import l3.InterfaceC1979a;

/* renamed from: i3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1595b extends f {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1979a f19290a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f19291b;

    C1595b(InterfaceC1979a interfaceC1979a, Map map) {
        if (interfaceC1979a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f19290a = interfaceC1979a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f19291b = map;
    }

    @Override // i3.f
    InterfaceC1979a e() {
        return this.f19290a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f19290a.equals(fVar.e()) && this.f19291b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // i3.f
    Map h() {
        return this.f19291b;
    }

    public int hashCode() {
        return ((this.f19290a.hashCode() ^ 1000003) * 1000003) ^ this.f19291b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f19290a + ", values=" + this.f19291b + "}";
    }
}
