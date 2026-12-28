package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class k0 extends android.os.Binder {

    /* renamed from: g, reason: collision with root package name */
    private final com.google.firebase.messaging.k0.a f22453g;

    interface a {
        com.google.android.gms.tasks.Task a(android.content.Intent intent);
    }

    k0(com.google.firebase.messaging.k0.a aVar) {
        this.f22453g = aVar;
    }

    void b(final com.google.firebase.messaging.n0.a aVar) {
        if (android.os.Binder.getCallingUid() != android.os.Process.myUid()) {
            throw new java.lang.SecurityException("Binding only allowed within app");
        }
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f22453g.a(aVar.f22466a).addOnCompleteListener(new androidx.privacysandbox.ads.adservices.measurement.l(), new com.google.android.gms.tasks.OnCompleteListener() { // from class: com.google.firebase.messaging.j0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(com.google.android.gms.tasks.Task task) {
                com.google.firebase.messaging.n0.a.this.d();
            }
        });
    }
}
