package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static com.google.android.play.core.integrity.B f21260a;

    static synchronized com.google.android.play.core.integrity.B a(android.content.Context context) {
        com.google.android.play.core.integrity.B b9;
        synchronized (com.google.android.play.core.integrity.E.class) {
            try {
                if (f21260a == null) {
                    com.google.android.play.core.integrity.z zVar = new com.google.android.play.core.integrity.z(null);
                    zVar.a(V4.h.a(context));
                    f21260a = zVar.b();
                }
                b9 = f21260a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return b9;
    }
}
