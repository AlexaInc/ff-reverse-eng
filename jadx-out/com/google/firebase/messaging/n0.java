package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class n0 implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22460a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Intent f22461b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f22462c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Queue f22463d;

    /* renamed from: e, reason: collision with root package name */
    private com.google.firebase.messaging.k0 f22464e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f22465f;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        final android.content.Intent f22466a;

        /* renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.tasks.TaskCompletionSource f22467b = new com.google.android.gms.tasks.TaskCompletionSource();

        a(android.content.Intent intent) {
            this.f22466a = intent;
        }

        public static /* synthetic */ void b(com.google.firebase.messaging.n0.a aVar) {
            aVar.getClass();
            android.util.Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.f22466a.getAction() + " finishing.");
            aVar.d();
        }

        void c(java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
            final java.util.concurrent.ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new java.lang.Runnable() { // from class: com.google.firebase.messaging.l0
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.firebase.messaging.n0.a.b(com.google.firebase.messaging.n0.a.this);
                }
            }, 20L, java.util.concurrent.TimeUnit.SECONDS);
            e().addOnCompleteListener(scheduledExecutorService, new com.google.android.gms.tasks.OnCompleteListener() { // from class: com.google.firebase.messaging.m0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(com.google.android.gms.tasks.Task task) {
                    schedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f22467b.e(null);
        }

        com.google.android.gms.tasks.Task e() {
            return this.f22467b.a();
        }
    }

    n0(android.content.Context context, java.lang.String str) {
        this(context, str, a());
    }

    private static java.util.concurrent.ScheduledThreadPoolExecutor a() {
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, java.util.concurrent.TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    private void b() {
        while (!this.f22463d.isEmpty()) {
            ((com.google.firebase.messaging.n0.a) this.f22463d.poll()).d();
        }
    }

    private synchronized void c() {
        try {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f22463d.isEmpty()) {
                if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                    android.util.Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                com.google.firebase.messaging.k0 k0Var = this.f22464e;
                if (k0Var == null || !k0Var.isBinderAlive()) {
                    e();
                    return;
                }
                if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                    android.util.Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f22464e.b((com.google.firebase.messaging.n0.a) this.f22463d.poll());
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    private void e() {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("binder is dead. start connection? ");
            sb.append(!this.f22465f);
            android.util.Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f22465f) {
            return;
        }
        this.f22465f = true;
        try {
        } catch (java.lang.SecurityException e9) {
            android.util.Log.e("FirebaseMessaging", "Exception while binding the service", e9);
        }
        if (G3.a.b().a(this.f22460a, this.f22461b, this, 65)) {
            return;
        }
        android.util.Log.e("FirebaseMessaging", "binding to the service failed");
        this.f22465f = false;
        b();
    }

    synchronized com.google.android.gms.tasks.Task d(android.content.Intent intent) {
        com.google.firebase.messaging.n0.a aVar;
        try {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new com.google.firebase.messaging.n0.a(intent);
            aVar.c(this.f22462c);
            this.f22463d.add(aVar);
            c();
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        try {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f22465f = false;
            if (iBinder instanceof com.google.firebase.messaging.k0) {
                this.f22464e = (com.google.firebase.messaging.k0) iBinder;
                c();
                return;
            }
            android.util.Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            b();
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(android.content.ComponentName componentName) {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        c();
    }

    n0(android.content.Context context, java.lang.String str, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        this.f22463d = new java.util.ArrayDeque();
        this.f22465f = false;
        android.content.Context applicationContext = context.getApplicationContext();
        this.f22460a = applicationContext;
        this.f22461b = new android.content.Intent(str).setPackage(applicationContext.getPackageName());
        this.f22462c = scheduledExecutorService;
    }
}
