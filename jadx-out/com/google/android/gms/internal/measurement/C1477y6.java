package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1477y6 implements com.google.android.gms.internal.measurement.InterfaceC1469x6 {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18025a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.AbstractC1360k4 f18026b;

    static {
        com.google.android.gms.internal.measurement.C1333h4 a9 = new com.google.android.gms.internal.measurement.C1333h4(com.google.android.gms.internal.measurement.Y3.a("com.google.android.gms.measurement")).b().a();
        a9.f("measurement.collection.event_safelist", true);
        f18025a = a9.f("measurement.service.store_null_safelist", true);
        f18026b = a9.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1469x6
    public final boolean a() {
        return ((java.lang.Boolean) f18026b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1469x6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1469x6
    public final boolean zzb() {
        return ((java.lang.Boolean) f18025a.b()).booleanValue();
    }
}
