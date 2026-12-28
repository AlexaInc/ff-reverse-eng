package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1037o5 implements InterfaceC1092v5 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1092v5[] f14837a;

    C1037o5(InterfaceC1092v5... interfaceC1092v5Arr) {
        this.f14837a = interfaceC1092v5Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1092v5
    public final InterfaceC1084u5 a(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            InterfaceC1092v5 interfaceC1092v5 = this.f14837a[i5];
            if (interfaceC1092v5.b(cls)) {
                return interfaceC1092v5.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1092v5
    public final boolean b(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            if (this.f14837a[i5].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
