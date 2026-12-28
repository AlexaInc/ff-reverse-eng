package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class AbstractC0995k {
    public static InterfaceC1047q a(InterfaceC1013m interfaceC1013m, InterfaceC1047q interfaceC1047q, X1 x12, List list) {
        if (interfaceC1013m.b(interfaceC1047q.g())) {
            InterfaceC1047q j5 = interfaceC1013m.j(interfaceC1047q.g());
            if (j5 instanceof AbstractC0986j) {
                return ((AbstractC0986j) j5).a(x12, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC1047q.g()));
        }
        if (!"hasOwnProperty".equals(interfaceC1047q.g())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC1047q.g()));
        }
        AbstractC1113y2.h("hasOwnProperty", 1, list);
        return interfaceC1013m.b(x12.b((InterfaceC1047q) list.get(0)).g()) ? InterfaceC1047q.f14849A : InterfaceC1047q.f14850B;
    }

    public static Iterator b(Map map) {
        return new C1004l(map.keySet().iterator());
    }
}
