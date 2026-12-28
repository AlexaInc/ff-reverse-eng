package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1117y6 implements InterfaceC1109x6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14942a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14943b;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        a5.f("measurement.collection.event_safelist", true);
        f14942a = a5.f("measurement.service.store_null_safelist", true);
        f14943b = a5.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1109x6
    public final boolean a() {
        return ((Boolean) f14943b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1109x6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1109x6
    public final boolean zzb() {
        return ((Boolean) f14942a.b()).booleanValue();
    }
}
