package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class AbstractC1355k {
    public static com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.InterfaceC1373m interfaceC1373m, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        if (interfaceC1373m.b(interfaceC1407q.g())) {
            com.google.android.gms.internal.measurement.InterfaceC1407q j9 = interfaceC1373m.j(interfaceC1407q.g());
            if (j9 instanceof com.google.android.gms.internal.measurement.AbstractC1346j) {
                return ((com.google.android.gms.internal.measurement.AbstractC1346j) j9).a(x12, list);
            }
            throw new java.lang.IllegalArgumentException(java.lang.String.format("%s is not a function", interfaceC1407q.g()));
        }
        if (!"hasOwnProperty".equals(interfaceC1407q.g())) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Object has no function %s", interfaceC1407q.g()));
        }
        com.google.android.gms.internal.measurement.AbstractC1473y2.h("hasOwnProperty", 1, list);
        return interfaceC1373m.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g()) ? com.google.android.gms.internal.measurement.InterfaceC1407q.f17932A : com.google.android.gms.internal.measurement.InterfaceC1407q.f17933B;
    }

    public static java.util.Iterator b(java.util.Map map) {
        return new com.google.android.gms.internal.measurement.C1364l(map.keySet().iterator());
    }
}
