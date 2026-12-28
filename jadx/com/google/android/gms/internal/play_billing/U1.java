package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U1 implements InterfaceC1189m2 {

    /* renamed from: b, reason: collision with root package name */
    private static final Z1 f15415b = new S1();

    /* renamed from: a, reason: collision with root package name */
    private final Z1 f15416a;

    public U1() {
        C1 c5 = C1.c();
        int i5 = C1169i2.f15496d;
        T1 t12 = new T1(c5, f15415b);
        byte[] bArr = L1.f15241b;
        this.f15416a = t12;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1189m2
    public final InterfaceC1184l2 a(Class cls) {
        int i5 = AbstractC1194n2.f15536b;
        if (!F1.class.isAssignableFrom(cls)) {
            int i6 = C1169i2.f15496d;
        }
        Y1 a5 = this.f15416a.a(cls);
        if (a5.zzb()) {
            int i7 = C1169i2.f15496d;
            return C1154f2.j(AbstractC1194n2.r(), AbstractC1240y1.a(), a5.zza());
        }
        int i8 = C1169i2.f15496d;
        return C1149e2.A(cls, a5, AbstractC1164h2.a(), Q1.a(), AbstractC1194n2.r(), a5.a() + (-1) != 1 ? AbstractC1240y1.a() : null, X1.a());
    }
}
