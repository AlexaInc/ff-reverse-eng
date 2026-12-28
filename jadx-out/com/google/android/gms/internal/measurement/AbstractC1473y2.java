package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1473y2 {
    public static double a(double d9) {
        if (java.lang.Double.isNaN(d9)) {
            return 0.0d;
        }
        if (java.lang.Double.isInfinite(d9) || d9 == 0.0d || d9 == 0.0d) {
            return d9;
        }
        return (d9 > 0.0d ? 1 : -1) * java.lang.Math.floor(java.lang.Math.abs(d9));
    }

    public static int b(double d9) {
        if (java.lang.Double.isNaN(d9) || java.lang.Double.isInfinite(d9) || d9 == 0.0d) {
            return 0;
        }
        return (int) (((d9 > 0.0d ? 1 : -1) * java.lang.Math.floor(java.lang.Math.abs(d9))) % 4.294967296E9d);
    }

    public static int c(com.google.android.gms.internal.measurement.X1 x12) {
        int b9 = b(x12.d("runtime.counter").d().doubleValue() + 1.0d);
        if (b9 > 1000000) {
            throw new java.lang.IllegalStateException("Instructions allowed exceeded");
        }
        x12.g("runtime.counter", new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(b9)));
        return b9;
    }

    public static long d(double d9) {
        return b(d9) & 4294967295L;
    }

    public static com.google.android.gms.internal.measurement.N e(java.lang.String str) {
        com.google.android.gms.internal.measurement.N n9 = null;
        if (str != null && !str.isEmpty()) {
            n9 = com.google.android.gms.internal.measurement.N.a(java.lang.Integer.parseInt(str));
        }
        if (n9 != null) {
            return n9;
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Unsupported commandId %s", str));
    }

    public static java.lang.Object f(com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (com.google.android.gms.internal.measurement.InterfaceC1407q.f17936s.equals(interfaceC1407q)) {
            return null;
        }
        if (com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r.equals(interfaceC1407q)) {
            return "";
        }
        if (interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1382n) {
            return g((com.google.android.gms.internal.measurement.C1382n) interfaceC1407q);
        }
        if (!(interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1310f)) {
            return !interfaceC1407q.d().isNaN() ? interfaceC1407q.d() : interfaceC1407q.g();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = ((com.google.android.gms.internal.measurement.C1310f) interfaceC1407q).iterator();
        while (it.hasNext()) {
            java.lang.Object f9 = f((com.google.android.gms.internal.measurement.InterfaceC1407q) it.next());
            if (f9 != null) {
                arrayList.add(f9);
            }
        }
        return arrayList;
    }

    public static java.util.Map g(com.google.android.gms.internal.measurement.C1382n c1382n) {
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.lang.String str : c1382n.a()) {
            java.lang.Object f9 = f(c1382n.j(str));
            if (f9 != null) {
                hashMap.put(str, f9);
            }
        }
        return hashMap;
    }

    public static void h(java.lang.String str, int i9, java.util.List list) {
        if (list.size() != i9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("%s operation requires %s parameters found %s", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(list.size())));
        }
    }

    public static void i(java.lang.String str, int i9, java.util.List list) {
        if (list.size() < i9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("%s operation requires at least %s parameters found %s", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(list.size())));
        }
    }

    public static void j(java.lang.String str, int i9, java.util.List list) {
        if (list.size() > i9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("%s operation requires at most %s parameters found %s", str, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(list.size())));
        }
    }

    public static boolean k(com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (interfaceC1407q == null) {
            return false;
        }
        java.lang.Double d9 = interfaceC1407q.d();
        return !d9.isNaN() && d9.doubleValue() >= 0.0d && d9.equals(java.lang.Double.valueOf(java.lang.Math.floor(d9.doubleValue())));
    }

    public static boolean l(com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q2) {
        if (!interfaceC1407q.getClass().equals(interfaceC1407q2.getClass())) {
            return false;
        }
        if ((interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1446v) || (interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1391o)) {
            return true;
        }
        if (!(interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1337i)) {
            return interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1438u ? interfaceC1407q.g().equals(interfaceC1407q2.g()) : interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1319g ? interfaceC1407q.e().equals(interfaceC1407q2.e()) : interfaceC1407q == interfaceC1407q2;
        }
        if (java.lang.Double.isNaN(interfaceC1407q.d().doubleValue()) || java.lang.Double.isNaN(interfaceC1407q2.d().doubleValue())) {
            return false;
        }
        return interfaceC1407q.d().equals(interfaceC1407q2.d());
    }
}
