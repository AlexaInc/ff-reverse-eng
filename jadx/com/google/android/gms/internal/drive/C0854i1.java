package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.i1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0854i1 implements InterfaceC0875p1 {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0875p1[] f13989a;

    C0854i1(InterfaceC0875p1... interfaceC0875p1Arr) {
        this.f13989a = interfaceC0875p1Arr;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0875p1
    public final boolean a(Class cls) {
        for (InterfaceC0875p1 interfaceC0875p1 : this.f13989a) {
            if (interfaceC0875p1.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0875p1
    public final InterfaceC0872o1 b(Class cls) {
        for (InterfaceC0875p1 interfaceC0875p1 : this.f13989a) {
            if (interfaceC0875p1.a(cls)) {
                return interfaceC0875p1.b(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
