package com.google.android.gms.internal.drive;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A1 {

    /* renamed from: c, reason: collision with root package name */
    private static final A1 f13721c = new A1();

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f13723b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final D1 f13722a = new C0848g1();

    private A1() {
    }

    public static A1 a() {
        return f13721c;
    }

    public final C1 b(Class cls) {
        U0.d(cls, "messageType");
        C1 c12 = (C1) this.f13723b.get(cls);
        if (c12 == null) {
            c12 = this.f13722a.a(cls);
            U0.d(cls, "messageType");
            U0.d(c12, "schema");
            C1 c13 = (C1) this.f13723b.putIfAbsent(cls, c12);
            if (c13 != null) {
                return c13;
            }
        }
        return c12;
    }

    public final C1 c(Object obj) {
        return b(obj.getClass());
    }
}
