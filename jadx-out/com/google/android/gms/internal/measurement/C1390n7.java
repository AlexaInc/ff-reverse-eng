package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.n7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1390n7 implements com.google.android.gms.internal.measurement.InterfaceC1381m7 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17908a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f17908a = a9.f("measurement.backfill_session_ids.service", false);
        a9.d("measurement.id.backfill_session_ids.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1381m7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1381m7
    public final boolean zzb() {
        return ((java.lang.Boolean) f17908a.b()).booleanValue();
    }
}
