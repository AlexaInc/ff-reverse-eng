package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1529i2 {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.C1529i2 f18578c = new com.google.android.gms.internal.play_billing.C1529i2();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f18579d = 0;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentMap f18581b = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.InterfaceC1549m2 f18580a = new com.google.android.gms.internal.play_billing.U1();

    private C1529i2() {
    }

    public static com.google.android.gms.internal.play_billing.C1529i2 a() {
        return f18578c;
    }

    public final com.google.android.gms.internal.play_billing.InterfaceC1544l2 b(java.lang.Class cls) {
        com.google.android.gms.internal.play_billing.L1.c(cls, "messageType");
        java.util.concurrent.ConcurrentMap concurrentMap = this.f18581b;
        com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2 = (com.google.android.gms.internal.play_billing.InterfaceC1544l2) concurrentMap.get(cls);
        if (interfaceC1544l2 == null) {
            interfaceC1544l2 = this.f18580a.a(cls);
            com.google.android.gms.internal.play_billing.L1.c(cls, "messageType");
            com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l22 = (com.google.android.gms.internal.play_billing.InterfaceC1544l2) concurrentMap.putIfAbsent(cls, interfaceC1544l2);
            if (interfaceC1544l22 != null) {
                return interfaceC1544l22;
            }
        }
        return interfaceC1544l2;
    }
}
