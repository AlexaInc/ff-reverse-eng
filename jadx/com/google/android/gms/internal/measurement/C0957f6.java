package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0957f6 implements InterfaceC0948e6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC1000k4 f14625a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1000k4 f14626b;

    static {
        C0973h4 a5 = new C0973h4(Y3.a("com.google.android.gms.measurement")).b().a();
        f14625a = a5.f("measurement.admob_plus_removal.client.dev", false);
        f14626b = a5.f("measurement.admob_plus_removal.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0948e6
    public final boolean zza() {
        return ((Boolean) f14625a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0948e6
    public final boolean zzb() {
        return ((Boolean) f14626b.b()).booleanValue();
    }
}
