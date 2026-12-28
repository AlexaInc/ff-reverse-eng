package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1279b4 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.C1283c f17672c;

    public C1279b4(com.google.android.gms.internal.measurement.C1283c c1283c) {
        super("internal.eventLogger");
        this.f17672c = c1283c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.AbstractC1473y2.h(this.f17758a, 3, list);
        java.lang.String g9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g();
        long a9 = (long) com.google.android.gms.internal.measurement.AbstractC1473y2.a(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue());
        com.google.android.gms.internal.measurement.InterfaceC1407q b9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(2));
        this.f17672c.e(g9, a9, b9 instanceof com.google.android.gms.internal.measurement.C1382n ? com.google.android.gms.internal.measurement.AbstractC1473y2.g((com.google.android.gms.internal.measurement.C1382n) b9) : new java.util.HashMap());
        return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }
}
