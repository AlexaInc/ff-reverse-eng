package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.c1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1196c1 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.AbstractC1196c1 f17062a;

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.AbstractC1196c1 f17063b;

    static {
        com.google.android.gms.internal.drive.AbstractC1199d1 abstractC1199d1 = null;
        f17062a = new com.google.android.gms.internal.drive.C1202e1();
        f17063b = new com.google.android.gms.internal.drive.C1205f1();
    }

    private AbstractC1196c1() {
    }

    static com.google.android.gms.internal.drive.AbstractC1196c1 c() {
        return f17062a;
    }

    static com.google.android.gms.internal.drive.AbstractC1196c1 d() {
        return f17063b;
    }

    abstract void a(java.lang.Object obj, long j9);

    abstract void b(java.lang.Object obj, java.lang.Object obj2, long j9);
}
