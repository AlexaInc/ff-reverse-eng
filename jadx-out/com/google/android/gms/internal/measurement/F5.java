package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class F5 {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.internal.measurement.F5 f17349c = new com.google.android.gms.internal.measurement.F5();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f17350d = 0;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentMap f17352b = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.J5 f17351a = new com.google.android.gms.internal.measurement.C1405p5();

    private F5() {
    }

    public static com.google.android.gms.internal.measurement.F5 a() {
        return f17349c;
    }

    public final com.google.android.gms.internal.measurement.I5 b(java.lang.Class cls) {
        com.google.android.gms.internal.measurement.AbstractC1325g5.c(cls, "messageType");
        java.util.concurrent.ConcurrentMap concurrentMap = this.f17352b;
        com.google.android.gms.internal.measurement.I5 i52 = (com.google.android.gms.internal.measurement.I5) concurrentMap.get(cls);
        if (i52 == null) {
            i52 = this.f17351a.a(cls);
            com.google.android.gms.internal.measurement.AbstractC1325g5.c(cls, "messageType");
            com.google.android.gms.internal.measurement.I5 i53 = (com.google.android.gms.internal.measurement.I5) concurrentMap.putIfAbsent(cls, i52);
            if (i53 != null) {
                return i53;
            }
        }
        return i52;
    }
}
