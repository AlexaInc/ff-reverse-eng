package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.c1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0836c1 {

    /* renamed from: a, reason: collision with root package name */
    private static final AbstractC0836c1 f13979a;

    /* renamed from: b, reason: collision with root package name */
    private static final AbstractC0836c1 f13980b;

    static {
        AbstractC0839d1 abstractC0839d1 = null;
        f13979a = new C0842e1();
        f13980b = new C0845f1();
    }

    private AbstractC0836c1() {
    }

    static AbstractC0836c1 c() {
        return f13979a;
    }

    static AbstractC0836c1 d() {
        return f13980b;
    }

    abstract void a(Object obj, long j5);

    abstract void b(Object obj, Object obj2, long j5);
}
