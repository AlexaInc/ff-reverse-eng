package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X4 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ L5 f14551c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    X4(C1053q5 c1053q5, String str, L5 l5) {
        super("getValue");
        this.f14551c = l5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        AbstractC1113y2.h("getValue", 2, list);
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(1));
        String a5 = this.f14551c.a(b5.g());
        return a5 != null ? new C1078u(a5) : b6;
    }
}
