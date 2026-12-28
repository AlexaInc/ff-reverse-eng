package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S0 implements InterfaceC0875p1 {

    /* renamed from: a, reason: collision with root package name */
    private static final S0 f13891a = new S0();

    private S0() {
    }

    public static S0 c() {
        return f13891a;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0875p1
    public final boolean a(Class cls) {
        return T0.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0875p1
    public final InterfaceC0872o1 b(Class cls) {
        if (!T0.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (InterfaceC0872o1) T0.r(cls.asSubclass(T0.class)).i(T0.c.f13899c, null, null);
        } catch (Exception e5) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e5);
        }
    }
}
