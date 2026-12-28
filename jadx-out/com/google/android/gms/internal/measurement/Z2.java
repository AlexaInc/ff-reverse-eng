package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Z2 {
    public static com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.C1482z3 c1482z3) {
        if (c1482z3 == null) {
            return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        }
        int O9 = c1482z3.O() - 1;
        if (O9 == 1) {
            return c1482z3.N() ? new com.google.android.gms.internal.measurement.C1438u(c1482z3.I()) : com.google.android.gms.internal.measurement.InterfaceC1407q.f17934C;
        }
        if (O9 == 2) {
            return c1482z3.M() ? new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(c1482z3.F())) : new com.google.android.gms.internal.measurement.C1337i(null);
        }
        if (O9 == 3) {
            return c1482z3.L() ? new com.google.android.gms.internal.measurement.C1319g(java.lang.Boolean.valueOf(c1482z3.K())) : new com.google.android.gms.internal.measurement.C1319g(null);
        }
        if (O9 != 4) {
            throw new java.lang.IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        java.util.List J9 = c1482z3.J();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = J9.iterator();
        while (it.hasNext()) {
            arrayList.add(a((com.google.android.gms.internal.measurement.C1482z3) it.next()));
        }
        return new com.google.android.gms.internal.measurement.r(c1482z3.H(), arrayList);
    }

    public static com.google.android.gms.internal.measurement.InterfaceC1407q b(java.lang.Object obj) {
        if (obj == null) {
            return com.google.android.gms.internal.measurement.InterfaceC1407q.f17936s;
        }
        if (obj instanceof java.lang.String) {
            return new com.google.android.gms.internal.measurement.C1438u((java.lang.String) obj);
        }
        if (obj instanceof java.lang.Double) {
            return new com.google.android.gms.internal.measurement.C1337i((java.lang.Double) obj);
        }
        if (obj instanceof java.lang.Long) {
            return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(((java.lang.Long) obj).doubleValue()));
        }
        if (obj instanceof java.lang.Integer) {
            return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(((java.lang.Integer) obj).doubleValue()));
        }
        if (obj instanceof java.lang.Boolean) {
            return new com.google.android.gms.internal.measurement.C1319g((java.lang.Boolean) obj);
        }
        if (!(obj instanceof java.util.Map)) {
            if (!(obj instanceof java.util.List)) {
                throw new java.lang.IllegalArgumentException("Invalid value type");
            }
            com.google.android.gms.internal.measurement.C1310f c1310f = new com.google.android.gms.internal.measurement.C1310f();
            java.util.Iterator it = ((java.util.List) obj).iterator();
            while (it.hasNext()) {
                c1310f.v(c1310f.m(), b(it.next()));
            }
            return c1310f;
        }
        com.google.android.gms.internal.measurement.C1382n c1382n = new com.google.android.gms.internal.measurement.C1382n();
        java.util.Map map = (java.util.Map) obj;
        for (java.lang.Object obj2 : map.keySet()) {
            com.google.android.gms.internal.measurement.InterfaceC1407q b9 = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof java.lang.String)) {
                    obj2 = obj2.toString();
                }
                c1382n.f((java.lang.String) obj2, b9);
            }
        }
        return c1382n;
    }
}
