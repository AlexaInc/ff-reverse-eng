package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.v6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1093v6 implements InterfaceC1085u6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14912a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14913b;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14912a = a5.f("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        f14913b = a5.f("measurement.set_default_event_parameters_propagate_clear.service", false);
        a5.d("measurement.id.set_default_event_parameters_propagate_clear.experiment_id", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1085u6
    public final boolean zza() {
        return ((Boolean) f14912a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1085u6
    public final boolean zzb() {
        return ((Boolean) f14913b.b()).booleanValue();
    }
}
