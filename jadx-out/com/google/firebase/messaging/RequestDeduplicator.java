package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class RequestDeduplicator {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f22338a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f22339b = new y.C3465a();

    interface a {
        com.google.android.gms.tasks.Task start();
    }

    RequestDeduplicator(java.util.concurrent.Executor executor) {
        this.f22338a = executor;
    }

    public static /* synthetic */ com.google.android.gms.tasks.Task a(com.google.firebase.messaging.RequestDeduplicator requestDeduplicator, java.lang.String str, com.google.android.gms.tasks.Task task) {
        synchronized (requestDeduplicator) {
            requestDeduplicator.f22339b.remove(str);
        }
        return task;
    }

    synchronized com.google.android.gms.tasks.Task b(final java.lang.String str, com.google.firebase.messaging.RequestDeduplicator.a aVar) {
        com.google.android.gms.tasks.Task task = (com.google.android.gms.tasks.Task) this.f22339b.get(str);
        if (task != null) {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        com.google.android.gms.tasks.Task continueWithTask = aVar.start().continueWithTask(this.f22338a, new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.messaging.X
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task2) {
                return com.google.firebase.messaging.RequestDeduplicator.a(com.google.firebase.messaging.RequestDeduplicator.this, str, task2);
            }
        });
        this.f22339b.put(str, continueWithTask);
        return continueWithTask;
    }
}
