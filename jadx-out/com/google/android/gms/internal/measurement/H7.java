package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class H7 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.InterfaceC1363k7 f17372c;

    public H7(com.google.android.gms.internal.measurement.InterfaceC1363k7 interfaceC1363k7) {
        super("internal.logger");
        this.f17372c = interfaceC1363k7;
        this.f17759b.put("log", new com.google.android.gms.internal.measurement.G7(this, false, true));
        this.f17759b.put("silent", new com.google.android.gms.internal.measurement.C1344i6(this, "silent"));
        ((com.google.android.gms.internal.measurement.AbstractC1346j) this.f17759b.get("silent")).f("log", new com.google.android.gms.internal.measurement.G7(this, true, true));
        this.f17759b.put("unmonitored", new com.google.android.gms.internal.measurement.J6(this, "unmonitored"));
        ((com.google.android.gms.internal.measurement.AbstractC1346j) this.f17759b.get("unmonitored")).f("log", new com.google.android.gms.internal.measurement.G7(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }
}
