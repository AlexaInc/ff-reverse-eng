package com.google.firebase.crashlytics.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RemoteConfigDeferredProxy {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.inject.Deferred f21953a;

    public RemoteConfigDeferredProxy(com.google.firebase.inject.Deferred deferred) {
        this.f21953a = deferred;
    }

    public static /* synthetic */ void a(s5.d dVar, com.google.firebase.inject.Provider provider) {
        android.support.v4.media.session.b.a(provider.get());
        throw null;
    }

    public void b(w5.o oVar) {
        if (oVar == null) {
            s5.f.f().k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final s5.d dVar = new s5.d(oVar);
            this.f21953a.a(new com.google.firebase.inject.Deferred.a() { // from class: s5.j
                @Override // com.google.firebase.inject.Deferred.a
                public final void a(com.google.firebase.inject.Provider provider) {
                    com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy.a(s5.d.this, provider);
                }
            });
        }
    }
}
