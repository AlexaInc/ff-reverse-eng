package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K7 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.A3 f17396c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.Map f17397d;

    public K7(com.google.android.gms.internal.measurement.A3 a32) {
        super("require");
        this.f17397d = new java.util.HashMap();
        this.f17396c = a32;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q;
        com.google.android.gms.internal.measurement.AbstractC1473y2.h("require", 1, list);
        java.lang.String g9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g();
        java.util.Map map = this.f17397d;
        if (map.containsKey(g9)) {
            return (com.google.android.gms.internal.measurement.InterfaceC1407q) map.get(g9);
        }
        java.util.Map map2 = this.f17396c.f17298a;
        if (map2.containsKey(g9)) {
            try {
                interfaceC1407q = (com.google.android.gms.internal.measurement.InterfaceC1407q) ((java.util.concurrent.Callable) map2.get(g9)).call();
            } catch (java.lang.Exception unused) {
                throw new java.lang.IllegalStateException("Failed to create API implementation: ".concat(java.lang.String.valueOf(g9)));
            }
        } else {
            interfaceC1407q = com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        }
        if (interfaceC1407q instanceof com.google.android.gms.internal.measurement.AbstractC1346j) {
            this.f17397d.put(g9, (com.google.android.gms.internal.measurement.AbstractC1346j) interfaceC1407q);
        }
        return interfaceC1407q;
    }
}
