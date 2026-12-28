package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K7 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    private final A3 f14313c;

    /* renamed from: d, reason: collision with root package name */
    final Map f14314d;

    public K7(A3 a32) {
        super("require");
        this.f14314d = new HashMap();
        this.f14313c = a32;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        InterfaceC1047q interfaceC1047q;
        AbstractC1113y2.h("require", 1, list);
        String g5 = x12.b((InterfaceC1047q) list.get(0)).g();
        Map map = this.f14314d;
        if (map.containsKey(g5)) {
            return (InterfaceC1047q) map.get(g5);
        }
        Map map2 = this.f14313c.f14215a;
        if (map2.containsKey(g5)) {
            try {
                interfaceC1047q = (InterfaceC1047q) ((Callable) map2.get(g5)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(g5)));
            }
        } else {
            interfaceC1047q = InterfaceC1047q.f14852r;
        }
        if (interfaceC1047q instanceof AbstractC0986j) {
            this.f14314d.put(g5, (AbstractC0986j) interfaceC1047q);
        }
        return interfaceC1047q;
    }
}
