package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N7 {

    /* renamed from: a, reason: collision with root package name */
    final TreeMap f14401a = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    final TreeMap f14402b = new TreeMap();

    private static final int c(X1 x12, C1039p c1039p, InterfaceC1047q interfaceC1047q) {
        InterfaceC1047q a5 = c1039p.a(x12, Collections.singletonList(interfaceC1047q));
        if (a5 instanceof C0977i) {
            return AbstractC1113y2.b(a5.d().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i5, C1039p c1039p, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f14402b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f14401a;
        }
        if (treeMap.containsKey(Integer.valueOf(i5))) {
            i5 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i5), c1039p);
    }

    public final void b(X1 x12, C0923c c0923c) {
        A4 a42 = new A4(c0923c);
        TreeMap treeMap = this.f14401a;
        for (Integer num : treeMap.keySet()) {
            C0914b clone = c0923c.b().clone();
            int c5 = c(x12, (C1039p) treeMap.get(num), a42);
            if (c5 == 2 || c5 == -1) {
                c0923c.f(clone);
            }
        }
        TreeMap treeMap2 = this.f14402b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            c(x12, (C1039p) treeMap2.get((Integer) it.next()), a42);
        }
    }
}
