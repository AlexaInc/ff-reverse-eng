package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1094w extends AbstractC1102x {
    public C1094w() {
        this.f14929a.add(N.BITWISE_AND);
        this.f14929a.add(N.BITWISE_LEFT_SHIFT);
        this.f14929a.add(N.BITWISE_NOT);
        this.f14929a.add(N.BITWISE_OR);
        this.f14929a.add(N.BITWISE_RIGHT_SHIFT);
        this.f14929a.add(N.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f14929a.add(N.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        N n5 = N.ADD;
        switch (AbstractC1113y2.e(str).ordinal()) {
            case 4:
                AbstractC1113y2.h(N.BITWISE_AND.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) & AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue())));
            case 5:
                AbstractC1113y2.h(N.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) << ((int) (AbstractC1113y2.d(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()) & 31))));
            case 6:
                AbstractC1113y2.h(N.BITWISE_NOT.name(), 1, list);
                return new C0977i(Double.valueOf(~AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue())));
            case 7:
                AbstractC1113y2.h(N.BITWISE_OR.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) | AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue())));
            case 8:
                AbstractC1113y2.h(N.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) >> ((int) (AbstractC1113y2.d(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()) & 31))));
            case 9:
                AbstractC1113y2.h(N.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.d(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) >>> ((int) (AbstractC1113y2.d(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()) & 31))));
            case 10:
                AbstractC1113y2.h(N.BITWISE_XOR.name(), 2, list);
                return new C0977i(Double.valueOf(AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) ^ AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
