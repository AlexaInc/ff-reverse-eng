package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P4 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.gms.internal.measurement.P4 f17507b;

    /* renamed from: c, reason: collision with root package name */
    static final com.google.android.gms.internal.measurement.P4 f17508c = new com.google.android.gms.internal.measurement.P4(true);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f17509a = java.util.Collections.EMPTY_MAP;

    P4(boolean z9) {
    }

    public static com.google.android.gms.internal.measurement.P4 a() {
        com.google.android.gms.internal.measurement.P4 p42 = f17507b;
        if (p42 != null) {
            return p42;
        }
        synchronized (com.google.android.gms.internal.measurement.P4.class) {
            try {
                com.google.android.gms.internal.measurement.P4 p43 = f17507b;
                if (p43 != null) {
                    return p43;
                }
                int i9 = com.google.android.gms.internal.measurement.F5.f17350d;
                com.google.android.gms.internal.measurement.P4 a9 = com.google.android.gms.internal.measurement.U4.a(com.google.android.gms.internal.measurement.P4.class);
                f17507b = a9;
                return a9;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.gms.internal.measurement.Y4 b(com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, int i9) {
        android.support.v4.media.session.b.a(this.f17509a.get(new com.google.android.gms.internal.measurement.O4(interfaceC1468x5, i9)));
        return null;
    }
}
