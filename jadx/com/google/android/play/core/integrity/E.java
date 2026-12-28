package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static B f18177a;

    static synchronized B a(Context context) {
        B b5;
        synchronized (E.class) {
            try {
                if (f18177a == null) {
                    z zVar = new z(null);
                    zVar.a(V4.h.a(context));
                    f18177a = zVar.b();
                }
                b5 = f18177a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b5;
    }
}
