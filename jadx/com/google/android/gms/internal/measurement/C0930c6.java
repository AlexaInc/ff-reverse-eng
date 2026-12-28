package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0930c6 implements InterfaceC0921b6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14596a;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14596a = a5.f("measurement.service.ad_impression.convert_value_to_double", true);
        a5.f("measurement.service.separate_public_internal_event_blacklisting", true);
        a5.f("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0921b6
    public final boolean zza() {
        return ((Boolean) f14596a.b()).booleanValue();
    }
}
