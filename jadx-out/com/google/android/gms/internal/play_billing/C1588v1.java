package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1588v1 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.gms.internal.play_billing.C1588v1 f18666b;

    /* renamed from: c, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.C1588v1 f18667c = new com.google.android.gms.internal.play_billing.C1588v1(true);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f18668a = java.util.Collections.EMPTY_MAP;

    C1588v1(boolean z9) {
    }

    public static com.google.android.gms.internal.play_billing.C1588v1 a() {
        com.google.android.gms.internal.play_billing.C1588v1 c1588v1 = f18666b;
        if (c1588v1 != null) {
            return c1588v1;
        }
        synchronized (com.google.android.gms.internal.play_billing.C1588v1.class) {
            try {
                com.google.android.gms.internal.play_billing.C1588v1 c1588v12 = f18666b;
                if (c1588v12 != null) {
                    return c1588v12;
                }
                int i9 = com.google.android.gms.internal.play_billing.C1529i2.f18579d;
                com.google.android.gms.internal.play_billing.C1588v1 a9 = com.google.android.gms.internal.play_billing.B1.a(com.google.android.gms.internal.play_billing.C1588v1.class);
                f18666b = a9;
                return a9;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.gms.internal.play_billing.E1 b(com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, int i9) {
        android.support.v4.media.session.b.a(this.f18668a.get(new com.google.android.gms.internal.play_billing.C1584u1(interfaceC1494b2, i9)));
        return null;
    }
}
