package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P4 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile P4 f14424b;

    /* renamed from: c, reason: collision with root package name */
    static final P4 f14425c = new P4(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f14426a = Collections.EMPTY_MAP;

    P4(boolean z5) {
    }

    public static P4 a() {
        P4 p42 = f14424b;
        if (p42 != null) {
            return p42;
        }
        synchronized (P4.class) {
            try {
                P4 p43 = f14424b;
                if (p43 != null) {
                    return p43;
                }
                int i5 = F5.f14267d;
                P4 a5 = U4.a(P4.class);
                f14424b = a5;
                return a5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Y4 b(InterfaceC1108x5 interfaceC1108x5, int i5) {
        android.support.v4.media.session.b.a(this.f14426a.get(new O4(interfaceC1108x5, i5)));
        return null;
    }
}
