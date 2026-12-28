package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1317f6 implements com.google.android.gms.internal.measurement.InterfaceC1308e6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17708a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f17709b;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        f17708a = a9.f("measurement.admob_plus_removal.client.dev", false);
        f17709b = a9.f("measurement.admob_plus_removal.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1308e6
    public final boolean zza() {
        return ((java.lang.Boolean) f17708a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1308e6
    public final boolean zzb() {
        return ((java.lang.Boolean) f17709b.b()).booleanValue();
    }
}
