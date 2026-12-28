package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1113y2 {
    public static double a(double d5) {
        if (Double.isNaN(d5)) {
            return 0.0d;
        }
        if (Double.isInfinite(d5) || d5 == 0.0d || d5 == 0.0d) {
            return d5;
        }
        return (d5 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d5));
    }

    public static int b(double d5) {
        if (Double.isNaN(d5) || Double.isInfinite(d5) || d5 == 0.0d) {
            return 0;
        }
        return (int) (((d5 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d5))) % 4.294967296E9d);
    }

    public static int c(X1 x12) {
        int b5 = b(x12.d("runtime.counter").d().doubleValue() + 1.0d);
        if (b5 > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        x12.g("runtime.counter", new C0977i(Double.valueOf(b5)));
        return b5;
    }

    public static long d(double d5) {
        return b(d5) & 4294967295L;
    }

    public static N e(String str) {
        N n5 = null;
        if (str != null && !str.isEmpty()) {
            n5 = N.a(Integer.parseInt(str));
        }
        if (n5 != null) {
            return n5;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object f(InterfaceC1047q interfaceC1047q) {
        if (InterfaceC1047q.f14853s.equals(interfaceC1047q)) {
            return null;
        }
        if (InterfaceC1047q.f14852r.equals(interfaceC1047q)) {
            return "";
        }
        if (interfaceC1047q instanceof C1022n) {
            return g((C1022n) interfaceC1047q);
        }
        if (!(interfaceC1047q instanceof C0950f)) {
            return !interfaceC1047q.d().isNaN() ? interfaceC1047q.d() : interfaceC1047q.g();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C0950f) interfaceC1047q).iterator();
        while (it.hasNext()) {
            Object f5 = f((InterfaceC1047q) it.next());
            if (f5 != null) {
                arrayList.add(f5);
            }
        }
        return arrayList;
    }

    public static Map g(C1022n c1022n) {
        HashMap hashMap = new HashMap();
        for (String str : c1022n.a()) {
            Object f5 = f(c1022n.j(str));
            if (f5 != null) {
                hashMap.put(str, f5);
            }
        }
        return hashMap;
    }

    public static void h(String str, int i5, List list) {
        if (list.size() != i5) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i5), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i5, List list) {
        if (list.size() < i5) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i5), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i5, List list) {
        if (list.size() > i5) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i5), Integer.valueOf(list.size())));
        }
    }

    public static boolean k(InterfaceC1047q interfaceC1047q) {
        if (interfaceC1047q == null) {
            return false;
        }
        Double d5 = interfaceC1047q.d();
        return !d5.isNaN() && d5.doubleValue() >= 0.0d && d5.equals(Double.valueOf(Math.floor(d5.doubleValue())));
    }

    public static boolean l(InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        if (!interfaceC1047q.getClass().equals(interfaceC1047q2.getClass())) {
            return false;
        }
        if ((interfaceC1047q instanceof C1086v) || (interfaceC1047q instanceof C1031o)) {
            return true;
        }
        if (!(interfaceC1047q instanceof C0977i)) {
            return interfaceC1047q instanceof C1078u ? interfaceC1047q.g().equals(interfaceC1047q2.g()) : interfaceC1047q instanceof C0959g ? interfaceC1047q.e().equals(interfaceC1047q2.e()) : interfaceC1047q == interfaceC1047q2;
        }
        if (Double.isNaN(interfaceC1047q.d().doubleValue()) || Double.isNaN(interfaceC1047q2.d().doubleValue())) {
            return false;
        }
        return interfaceC1047q.d().equals(interfaceC1047q2.d());
    }
}
