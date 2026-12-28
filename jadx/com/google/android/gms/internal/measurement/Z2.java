package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Z2 {
    public static InterfaceC1047q a(C1122z3 c1122z3) {
        if (c1122z3 == null) {
            return InterfaceC1047q.f14852r;
        }
        int O5 = c1122z3.O() - 1;
        if (O5 == 1) {
            return c1122z3.N() ? new C1078u(c1122z3.I()) : InterfaceC1047q.f14851C;
        }
        if (O5 == 2) {
            return c1122z3.M() ? new C0977i(Double.valueOf(c1122z3.F())) : new C0977i(null);
        }
        if (O5 == 3) {
            return c1122z3.L() ? new C0959g(Boolean.valueOf(c1122z3.K())) : new C0959g(null);
        }
        if (O5 != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List J5 = c1122z3.J();
        ArrayList arrayList = new ArrayList();
        Iterator it = J5.iterator();
        while (it.hasNext()) {
            arrayList.add(a((C1122z3) it.next()));
        }
        return new r(c1122z3.H(), arrayList);
    }

    public static InterfaceC1047q b(Object obj) {
        if (obj == null) {
            return InterfaceC1047q.f14853s;
        }
        if (obj instanceof String) {
            return new C1078u((String) obj);
        }
        if (obj instanceof Double) {
            return new C0977i((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0977i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0977i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0959g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0950f c0950f = new C0950f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0950f.v(c0950f.m(), b(it.next()));
            }
            return c0950f;
        }
        C1022n c1022n = new C1022n();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            InterfaceC1047q b5 = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                c1022n.f((String) obj2, b5);
            }
        }
        return c1022n;
    }
}
