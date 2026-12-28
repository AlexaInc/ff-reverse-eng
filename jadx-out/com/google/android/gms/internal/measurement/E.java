package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class E extends com.google.android.gms.internal.measurement.AbstractC1462x {
    protected E() {
        this.f18012a.add(com.google.android.gms.internal.measurement.N.AND);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.NOT);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1462x
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.N n9 = com.google.android.gms.internal.measurement.N.ADD;
        int ordinal = com.google.android.gms.internal.measurement.AbstractC1473y2.e(str).ordinal();
        if (ordinal == 1) {
            com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.AND.name(), 2, list);
            com.google.android.gms.internal.measurement.InterfaceC1407q b9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0));
            return !b9.e().booleanValue() ? b9 : x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1));
        }
        if (ordinal == 47) {
            com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.NOT.name(), 1, list);
            return new com.google.android.gms.internal.measurement.C1319g(java.lang.Boolean.valueOf(!x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).e().booleanValue()));
        }
        if (ordinal != 50) {
            return super.b(str);
        }
        com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.OR.name(), 2, list);
        com.google.android.gms.internal.measurement.InterfaceC1407q b10 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0));
        return b10.e().booleanValue() ? b10 : x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1));
    }
}
