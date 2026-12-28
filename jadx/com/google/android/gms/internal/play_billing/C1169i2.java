package com.google.android.gms.internal.play_billing;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.google.android.gms.internal.play_billing.i2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1169i2 {

    /* renamed from: c, reason: collision with root package name */
    private static final C1169i2 f15495c = new C1169i2();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f15496d = 0;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f15498b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1189m2 f15497a = new U1();

    private C1169i2() {
    }

    public static C1169i2 a() {
        return f15495c;
    }

    public final InterfaceC1184l2 b(Class cls) {
        L1.c(cls, "messageType");
        ConcurrentMap concurrentMap = this.f15498b;
        InterfaceC1184l2 interfaceC1184l2 = (InterfaceC1184l2) concurrentMap.get(cls);
        if (interfaceC1184l2 == null) {
            interfaceC1184l2 = this.f15497a.a(cls);
            L1.c(cls, "messageType");
            InterfaceC1184l2 interfaceC1184l22 = (InterfaceC1184l2) concurrentMap.putIfAbsent(cls, interfaceC1184l2);
            if (interfaceC1184l22 != null) {
                return interfaceC1184l22;
            }
        }
        return interfaceC1184l2;
    }
}
