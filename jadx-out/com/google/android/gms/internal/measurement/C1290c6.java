package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1290c6 implements com.google.android.gms.internal.measurement.InterfaceC1281b6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17679a;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f17679a = a9.f("measurement.service.ad_impression.convert_value_to_double", true);
        a9.f("measurement.service.separate_public_internal_event_blacklisting", true);
        a9.f("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1281b6
    public final boolean zza() {
        return ((java.lang.Boolean) f17679a.b()).booleanValue();
    }
}
