package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0919b4 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    private final C0923c f14589c;

    public C0919b4(C0923c c0923c) {
        super("internal.eventLogger");
        this.f14589c = c0923c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        AbstractC1113y2.h(this.f14675a, 3, list);
        String g5 = x12.b((InterfaceC1047q) list.get(0)).g();
        long a5 = (long) AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue());
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(2));
        this.f14589c.e(g5, a5, b5 instanceof C1022n ? AbstractC1113y2.g((C1022n) b5) : new HashMap());
        return InterfaceC1047q.f14852r;
    }
}
