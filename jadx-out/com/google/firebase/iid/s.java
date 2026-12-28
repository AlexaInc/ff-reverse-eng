package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
class s {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f22211a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f22212b = new y.C3465a();

    interface a {
        com.google.android.gms.tasks.Task start();
    }

    s(java.util.concurrent.Executor executor) {
        this.f22211a = executor;
    }

    synchronized com.google.android.gms.tasks.Task a(java.lang.String str, java.lang.String str2, com.google.firebase.iid.s.a aVar) {
        final android.util.Pair pair = new android.util.Pair(str, str2);
        com.google.android.gms.tasks.Task task = (com.google.android.gms.tasks.Task) this.f22212b.get(pair);
        if (task != null) {
            if (android.util.Log.isLoggable("FirebaseInstanceId", 3)) {
                java.lang.String valueOf = java.lang.String.valueOf(pair);
                java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(valueOf);
                android.util.Log.d("FirebaseInstanceId", sb.toString());
            }
            return task;
        }
        if (android.util.Log.isLoggable("FirebaseInstanceId", 3)) {
            java.lang.String valueOf2 = java.lang.String.valueOf(pair);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(valueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(valueOf2);
            android.util.Log.d("FirebaseInstanceId", sb2.toString());
        }
        com.google.android.gms.tasks.Task continueWithTask = aVar.start().continueWithTask(this.f22211a, new com.google.android.gms.tasks.Continuation(this, pair) { // from class: com.google.firebase.iid.r

            /* renamed from: a, reason: collision with root package name */
            private final com.google.firebase.iid.s f22209a;

            /* renamed from: b, reason: collision with root package name */
            private final android.util.Pair f22210b;

            {
                this.f22209a = this;
                this.f22210b = pair;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public java.lang.Object then(com.google.android.gms.tasks.Task task2) {
                this.f22209a.b(this.f22210b, task2);
                return task2;
            }
        });
        this.f22212b.put(pair, continueWithTask);
        return continueWithTask;
    }

    final /* synthetic */ com.google.android.gms.tasks.Task b(android.util.Pair pair, com.google.android.gms.tasks.Task task) {
        synchronized (this) {
            this.f22212b.remove(pair);
        }
        return task;
    }
}
