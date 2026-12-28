package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1045p5 implements J5 {

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC1092v5 f14846b = new C1028n5();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1092v5 f14847a;

    public C1045p5() {
        V4 c5 = V4.c();
        int i5 = F5.f14267d;
        C1037o5 c1037o5 = new C1037o5(c5, f14846b);
        byte[] bArr = AbstractC0965g5.f14634b;
        this.f14847a = c1037o5;
    }

    @Override // com.google.android.gms.internal.measurement.J5
    public final I5 a(Class cls) {
        int i5 = K5.f14312b;
        if (!Z4.class.isAssignableFrom(cls)) {
            int i6 = F5.f14267d;
        }
        InterfaceC1084u5 a5 = this.f14847a.a(cls);
        if (a5.zzb()) {
            int i7 = F5.f14267d;
            return B5.j(K5.r(), S4.a(), a5.zza());
        }
        int i8 = F5.f14267d;
        return A5.A(cls, a5, D5.a(), AbstractC1010l5.a(), K5.r(), a5.a() + (-1) != 1 ? S4.a() : null, AbstractC1076t5.a());
    }
}
