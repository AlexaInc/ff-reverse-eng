package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.v6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1453v6 implements com.google.android.gms.internal.measurement.InterfaceC1445u6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17995a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17996b;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f17995a = a9.f("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        f17996b = a9.f("measurement.set_default_event_parameters_propagate_clear.service", false);
        a9.d("measurement.id.set_default_event_parameters_propagate_clear.experiment_id", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1445u6
    public final boolean zza() {
        return ((java.lang.Boolean) f17995a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1445u6
    public final boolean zzb() {
        return ((java.lang.Boolean) f17996b.b()).booleanValue();
    }
}
