package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H7 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1003k7 f14289c;

    public H7(InterfaceC1003k7 interfaceC1003k7) {
        super("internal.logger");
        this.f14289c = interfaceC1003k7;
        this.f14676b.put("log", new G7(this, false, true));
        this.f14676b.put("silent", new C0984i6(this, "silent"));
        ((AbstractC0986j) this.f14676b.get("silent")).f("log", new G7(this, true, true));
        this.f14676b.put("unmonitored", new J6(this, "unmonitored"));
        ((AbstractC0986j) this.f14676b.get("unmonitored")).f("log", new G7(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        return InterfaceC1047q.f14852r;
    }
}
