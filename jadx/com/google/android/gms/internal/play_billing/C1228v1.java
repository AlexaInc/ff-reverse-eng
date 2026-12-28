package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1228v1 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile C1228v1 f15583b;

    /* renamed from: c, reason: collision with root package name */
    static final C1228v1 f15584c = new C1228v1(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f15585a = Collections.EMPTY_MAP;

    C1228v1(boolean z5) {
    }

    public static C1228v1 a() {
        C1228v1 c1228v1 = f15583b;
        if (c1228v1 != null) {
            return c1228v1;
        }
        synchronized (C1228v1.class) {
            try {
                C1228v1 c1228v12 = f15583b;
                if (c1228v12 != null) {
                    return c1228v12;
                }
                int i5 = C1169i2.f15496d;
                C1228v1 a5 = B1.a(C1228v1.class);
                f15583b = a5;
                return a5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final E1 b(InterfaceC1134b2 interfaceC1134b2, int i5) {
        android.support.v4.media.session.b.a(this.f15585a.get(new C1224u1(interfaceC1134b2, i5)));
        return null;
    }
}
