package com.google.firebase.messaging.cpp;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a extends Y5.b {
    public static void a(Y5.a aVar, int i9) {
        aVar.j(0, i9, 0);
    }

    public static void b(Y5.a aVar, int i9) {
        aVar.j(1, i9, 0);
    }

    public static int c(Y5.a aVar, int i9, int i10) {
        aVar.F(2);
        b(aVar, i10);
        a(aVar, i9);
        return d(aVar);
    }

    public static int d(Y5.a aVar) {
        return aVar.n();
    }
}
