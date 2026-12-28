package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X1 {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.X1 f17628a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.internal.measurement.C1470y f17629b;

    /* renamed from: c, reason: collision with root package name */
    final java.util.Map f17630c = new java.util.HashMap();

    /* renamed from: d, reason: collision with root package name */
    final java.util.Map f17631d = new java.util.HashMap();

    public X1(com.google.android.gms.internal.measurement.X1 x12, com.google.android.gms.internal.measurement.C1470y c1470y) {
        this.f17628a = x12;
        this.f17629b = c1470y;
    }

    public final com.google.android.gms.internal.measurement.X1 a() {
        return new com.google.android.gms.internal.measurement.X1(this, this.f17629b);
    }

    public final com.google.android.gms.internal.measurement.InterfaceC1407q b(com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        return this.f17629b.a(this, interfaceC1407q);
    }

    public final com.google.android.gms.internal.measurement.InterfaceC1407q c(com.google.android.gms.internal.measurement.C1310f c1310f) {
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q = com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        java.util.Iterator q9 = c1310f.q();
        while (q9.hasNext()) {
            interfaceC1407q = this.f17629b.a(this, c1310f.n(((java.lang.Integer) q9.next()).intValue()));
            if (interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1328h) {
                break;
            }
        }
        return interfaceC1407q;
    }

    public final com.google.android.gms.internal.measurement.InterfaceC1407q d(java.lang.String str) {
        java.util.Map map = this.f17630c;
        if (map.containsKey(str)) {
            return (com.google.android.gms.internal.measurement.InterfaceC1407q) map.get(str);
        }
        com.google.android.gms.internal.measurement.X1 x12 = this.f17628a;
        if (x12 != null) {
            return x12.d(str);
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("%s is not defined", str));
    }

    public final void e(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        if (this.f17631d.containsKey(str)) {
            return;
        }
        if (interfaceC1407q == null) {
            this.f17630c.remove(str);
        } else {
            this.f17630c.put(str, interfaceC1407q);
        }
    }

    public final void f(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        e(str, interfaceC1407q);
        this.f17631d.put(str, java.lang.Boolean.TRUE);
    }

    public final void g(java.lang.String str, com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q) {
        com.google.android.gms.internal.measurement.X1 x12;
        java.util.Map map = this.f17630c;
        if (!map.containsKey(str) && (x12 = this.f17628a) != null && x12.h(str)) {
            x12.g(str, interfaceC1407q);
        } else {
            if (this.f17631d.containsKey(str)) {
                return;
            }
            if (interfaceC1407q == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC1407q);
            }
        }
    }

    public final boolean h(java.lang.String str) {
        if (this.f17630c.containsKey(str)) {
            return true;
        }
        com.google.android.gms.internal.measurement.X1 x12 = this.f17628a;
        if (x12 != null) {
            return x12.h(str);
        }
        return false;
    }
}
