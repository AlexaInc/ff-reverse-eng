package com.google.android.gms.internal.measurement;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class F5 {

    /* renamed from: c, reason: collision with root package name */
    private static final F5 f14266c = new F5();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f14267d = 0;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f14269b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final J5 f14268a = new C1045p5();

    private F5() {
    }

    public static F5 a() {
        return f14266c;
    }

    public final I5 b(Class cls) {
        AbstractC0965g5.c(cls, "messageType");
        ConcurrentMap concurrentMap = this.f14269b;
        I5 i5 = (I5) concurrentMap.get(cls);
        if (i5 == null) {
            i5 = this.f14268a.a(cls);
            AbstractC0965g5.c(cls, "messageType");
            I5 i52 = (I5) concurrentMap.putIfAbsent(cls, i5);
            if (i52 != null) {
                return i52;
            }
        }
        return i5;
    }
}
