package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class e0 {

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.ref.WeakReference f22415d;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f22416a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.firebase.messaging.b0 f22417b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f22418c;

    private e0(android.content.SharedPreferences sharedPreferences, java.util.concurrent.Executor executor) {
        this.f22418c = executor;
        this.f22416a = sharedPreferences;
    }

    public static synchronized com.google.firebase.messaging.e0 b(android.content.Context context, java.util.concurrent.Executor executor) {
        com.google.firebase.messaging.e0 e0Var;
        synchronized (com.google.firebase.messaging.e0.class) {
            try {
                java.lang.ref.WeakReference weakReference = f22415d;
                e0Var = weakReference != null ? (com.google.firebase.messaging.e0) weakReference.get() : null;
                if (e0Var == null) {
                    e0Var = new com.google.firebase.messaging.e0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                    e0Var.d();
                    f22415d = new java.lang.ref.WeakReference(e0Var);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return e0Var;
    }

    private synchronized void d() {
        this.f22417b = com.google.firebase.messaging.b0.d(this.f22416a, "topic_operation_queue", ",", this.f22418c);
    }

    synchronized boolean a(com.google.firebase.messaging.d0 d0Var) {
        return this.f22417b.b(d0Var.e());
    }

    synchronized com.google.firebase.messaging.d0 c() {
        return com.google.firebase.messaging.d0.a(this.f22417b.f());
    }

    synchronized boolean e(com.google.firebase.messaging.d0 d0Var) {
        return this.f22417b.g(d0Var.e());
    }
}
