package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1214i1 implements com.google.android.gms.internal.drive.InterfaceC1235p1 {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.internal.drive.InterfaceC1235p1[] f17072a;

    C1214i1(com.google.android.gms.internal.drive.InterfaceC1235p1... interfaceC1235p1Arr) {
        this.f17072a = interfaceC1235p1Arr;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1235p1
    public final boolean a(java.lang.Class cls) {
        for (com.google.android.gms.internal.drive.InterfaceC1235p1 interfaceC1235p1 : this.f17072a) {
            if (interfaceC1235p1.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1235p1
    public final com.google.android.gms.internal.drive.InterfaceC1232o1 b(java.lang.Class cls) {
        for (com.google.android.gms.internal.drive.InterfaceC1235p1 interfaceC1235p1 : this.f17072a) {
            if (interfaceC1235p1.a(cls)) {
                return interfaceC1235p1.b(cls);
            }
        }
        java.lang.String name = cls.getName();
        throw new java.lang.UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new java.lang.String("No factory is available for message type: "));
    }
}
