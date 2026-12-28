package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.n7, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1030n7 implements InterfaceC1021m7 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14825a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14825a = a5.f("measurement.backfill_session_ids.service", false);
        a5.d("measurement.id.backfill_session_ids.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1021m7
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1021m7
    public final boolean zzb() {
        return ((Boolean) f14825a.b()).booleanValue();
    }
}
