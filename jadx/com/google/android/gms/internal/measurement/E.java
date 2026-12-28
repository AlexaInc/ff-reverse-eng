package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E extends AbstractC1102x {
    protected E() {
        this.f14929a.add(N.AND);
        this.f14929a.add(N.NOT);
        this.f14929a.add(N.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        N n5 = N.ADD;
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal == 1) {
            AbstractC1113y2.h(N.AND.name(), 2, list);
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
            return !b5.e().booleanValue() ? b5 : x12.b((InterfaceC1047q) list.get(1));
        }
        if (ordinal == 47) {
            AbstractC1113y2.h(N.NOT.name(), 1, list);
            return new C0959g(Boolean.valueOf(!x12.b((InterfaceC1047q) list.get(0)).e().booleanValue()));
        }
        if (ordinal != 50) {
            return super.b(str);
        }
        AbstractC1113y2.h(N.OR.name(), 2, list);
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(0));
        return b6.e().booleanValue() ? b6 : x12.b((InterfaceC1047q) list.get(1));
    }
}
