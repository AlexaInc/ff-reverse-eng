package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1046p6 implements InterfaceC1038o6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14848a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.client.3p_consent_state_v1", true);
        a5.f("measurement.service.consent_state_v1_W36", true);
        f14848a = a5.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1038o6
    public final long zza() {
        return ((Long) f14848a.b()).longValue();
    }
}
