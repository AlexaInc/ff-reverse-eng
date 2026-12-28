package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;

/* renamed from: com.google.android.gms.internal.drive.g1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0848g1 implements D1 {

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC0875p1 f13983b = new C0851h1();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0875p1 f13984a;

    public C0848g1() {
        this(new C0854i1(S0.c(), c()));
    }

    private static boolean b(InterfaceC0872o1 interfaceC0872o1) {
        return interfaceC0872o1.a() == T0.c.f13905i;
    }

    private static InterfaceC0875p1 c() {
        try {
            return (InterfaceC0875p1) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f13983b;
        }
    }

    @Override // com.google.android.gms.internal.drive.D1
    public final C1 a(Class cls) {
        E1.H(cls);
        InterfaceC0872o1 b5 = this.f13984a.b(cls);
        return b5.b() ? T0.class.isAssignableFrom(cls) ? C0892v1.f(E1.z(), L0.b(), b5.c()) : C0892v1.f(E1.x(), L0.c(), b5.c()) : T0.class.isAssignableFrom(cls) ? b(b5) ? C0889u1.g(cls, b5, AbstractC0901y1.b(), AbstractC0836c1.d(), E1.z(), L0.b(), AbstractC0869n1.b()) : C0889u1.g(cls, b5, AbstractC0901y1.b(), AbstractC0836c1.d(), E1.z(), null, AbstractC0869n1.b()) : b(b5) ? C0889u1.g(cls, b5, AbstractC0901y1.a(), AbstractC0836c1.c(), E1.x(), L0.c(), AbstractC0869n1.a()) : C0889u1.g(cls, b5, AbstractC0901y1.a(), AbstractC0836c1.c(), E1.y(), null, AbstractC0869n1.a());
    }

    private C0848g1(InterfaceC0875p1 interfaceC0875p1) {
        this.f13984a = (InterfaceC0875p1) U0.d(interfaceC0875p1, "messageInfoFactory");
    }
}
