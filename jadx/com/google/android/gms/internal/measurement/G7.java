package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G7 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    final boolean f14280c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f14281d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ H7 f14282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G7(H7 h7, boolean z5, boolean z6) {
        super("log");
        this.f14282e = h7;
        this.f14280c = z5;
        this.f14281d = z6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        InterfaceC1003k7 interfaceC1003k7;
        InterfaceC1003k7 interfaceC1003k72;
        InterfaceC1003k7 interfaceC1003k73;
        AbstractC1113y2.i("log", 1, list);
        if (list.size() == 1) {
            interfaceC1003k73 = this.f14282e.f14289c;
            interfaceC1003k73.a(3, x12.b((InterfaceC1047q) list.get(0)).g(), Collections.EMPTY_LIST, this.f14280c, this.f14281d);
            return InterfaceC1047q.f14852r;
        }
        int b5 = AbstractC1113y2.b(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue());
        int i5 = b5 != 2 ? b5 != 3 ? b5 != 5 ? b5 != 6 ? 3 : 2 : 5 : 1 : 4;
        String g5 = x12.b((InterfaceC1047q) list.get(1)).g();
        if (list.size() == 2) {
            H7 h7 = this.f14282e;
            boolean z5 = this.f14280c;
            boolean z6 = this.f14281d;
            interfaceC1003k72 = h7.f14289c;
            interfaceC1003k72.a(i5, g5, Collections.EMPTY_LIST, z5, z6);
            return InterfaceC1047q.f14852r;
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 2; i6 < Math.min(list.size(), 5); i6++) {
            arrayList.add(x12.b((InterfaceC1047q) list.get(i6)).g());
        }
        H7 h72 = this.f14282e;
        boolean z7 = this.f14280c;
        boolean z8 = this.f14281d;
        interfaceC1003k7 = h72.f14289c;
        interfaceC1003k7.a(i5, g5, arrayList, z7, z8);
        return InterfaceC1047q.f14852r;
    }
}
