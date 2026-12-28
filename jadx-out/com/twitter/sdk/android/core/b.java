package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b implements L8.d {
    @Override // L8.d
    public final void a(L8.InterfaceC0500b interfaceC0500b, L8.x xVar) {
        if (xVar.f()) {
            d(new com.twitter.sdk.android.core.i(xVar.a(), xVar));
        } else {
            c(new com.twitter.sdk.android.core.n(xVar));
        }
    }

    @Override // L8.d
    public final void b(L8.InterfaceC0500b interfaceC0500b, java.lang.Throwable th) {
        c(new com.twitter.sdk.android.core.v("Request Failure", th));
    }

    public abstract void c(com.twitter.sdk.android.core.v vVar);

    public abstract void d(com.twitter.sdk.android.core.i iVar);
}
