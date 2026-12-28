package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1397o5 implements com.google.android.gms.internal.measurement.InterfaceC1452v5 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.InterfaceC1452v5[] f17920a;

    C1397o5(com.google.android.gms.internal.measurement.InterfaceC1452v5... interfaceC1452v5Arr) {
        this.f17920a = interfaceC1452v5Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1452v5
    public final com.google.android.gms.internal.measurement.InterfaceC1444u5 a(java.lang.Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            com.google.android.gms.internal.measurement.InterfaceC1452v5 interfaceC1452v5 = this.f17920a[i9];
            if (interfaceC1452v5.b(cls)) {
                return interfaceC1452v5.a(cls);
            }
        }
        throw new java.lang.UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1452v5
    public final boolean b(java.lang.Class cls) {
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.f17920a[i9].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
