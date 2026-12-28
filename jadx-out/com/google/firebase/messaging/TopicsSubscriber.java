package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class TopicsSubscriber {

    /* renamed from: i, reason: collision with root package name */
    private static final long f22348i = java.util.concurrent.TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22349a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.messaging.Metadata f22350b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.firebase.messaging.GmsRpc f22351c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.messaging.FirebaseMessaging f22352d;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f22354f;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.firebase.messaging.e0 f22356h;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Map f22353e = new y.C3465a();

    /* renamed from: g, reason: collision with root package name */
    private boolean f22355g = false;

    private TopicsSubscriber(com.google.firebase.messaging.FirebaseMessaging firebaseMessaging, com.google.firebase.messaging.Metadata metadata, com.google.firebase.messaging.e0 e0Var, com.google.firebase.messaging.GmsRpc gmsRpc, android.content.Context context, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        this.f22352d = firebaseMessaging;
        this.f22350b = metadata;
        this.f22356h = e0Var;
        this.f22351c = gmsRpc;
        this.f22349a = context;
        this.f22354f = scheduledExecutorService;
    }

    public static /* synthetic */ com.google.firebase.messaging.TopicsSubscriber a(android.content.Context context, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, com.google.firebase.messaging.FirebaseMessaging firebaseMessaging, com.google.firebase.messaging.Metadata metadata, com.google.firebase.messaging.GmsRpc gmsRpc) {
        return new com.google.firebase.messaging.TopicsSubscriber(firebaseMessaging, metadata, com.google.firebase.messaging.e0.b(context, scheduledExecutorService), gmsRpc, context, scheduledExecutorService);
    }

    private void b(com.google.firebase.messaging.d0 d0Var, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        java.util.ArrayDeque arrayDeque;
        synchronized (this.f22353e) {
            try {
                java.lang.String e9 = d0Var.e();
                if (this.f22353e.containsKey(e9)) {
                    arrayDeque = (java.util.ArrayDeque) this.f22353e.get(e9);
                } else {
                    java.util.ArrayDeque arrayDeque2 = new java.util.ArrayDeque();
                    this.f22353e.put(e9, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static void c(com.google.android.gms.tasks.Task task) {
        try {
            com.google.android.gms.tasks.AbstractC1789c.b(task, 30L, java.util.concurrent.TimeUnit.SECONDS);
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException e9) {
            throw new java.io.IOException("SERVICE_NOT_AVAILABLE", e9);
        } catch (java.util.concurrent.ExecutionException e10) {
            java.lang.Throwable cause = e10.getCause();
            if (cause instanceof java.io.IOException) {
                throw ((java.io.IOException) cause);
            }
            if (!(cause instanceof java.lang.RuntimeException)) {
                throw new java.io.IOException(e10);
            }
            throw ((java.lang.RuntimeException) cause);
        }
    }

    private void d(java.lang.String str) {
        c(this.f22351c.m(this.f22352d.blockingGetToken(), str));
    }

    private void e(java.lang.String str) {
        c(this.f22351c.n(this.f22352d.blockingGetToken(), str));
    }

    static com.google.android.gms.tasks.Task f(final com.google.firebase.messaging.FirebaseMessaging firebaseMessaging, final com.google.firebase.messaging.Metadata metadata, final com.google.firebase.messaging.GmsRpc gmsRpc, final android.content.Context context, final java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.AbstractC1789c.c(scheduledExecutorService, new java.util.concurrent.Callable() { // from class: com.google.firebase.messaging.f0
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return com.google.firebase.messaging.TopicsSubscriber.a(context, scheduledExecutorService, firebaseMessaging, metadata, gmsRpc);
            }
        });
    }

    static boolean h() {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return android.os.Build.VERSION.SDK_INT == 23 && android.util.Log.isLoggable("FirebaseMessaging", 3);
    }

    private void j(com.google.firebase.messaging.d0 d0Var) {
        synchronized (this.f22353e) {
            try {
                java.lang.String e9 = d0Var.e();
                if (this.f22353e.containsKey(e9)) {
                    java.util.ArrayDeque arrayDeque = (java.util.ArrayDeque) this.f22353e.get(e9);
                    com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = (com.google.android.gms.tasks.TaskCompletionSource) arrayDeque.poll();
                    if (taskCompletionSource != null) {
                        taskCompletionSource.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f22353e.remove(e9);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void o() {
        if (i()) {
            return;
        }
        s(0L);
    }

    boolean g() {
        return this.f22356h.c() != null;
    }

    synchronized boolean i() {
        return this.f22355g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c A[Catch: IOException -> 0x001f, TryCatch #0 {IOException -> 0x001f, blocks: (B:3:0x0003, B:12:0x0033, B:14:0x0039, B:17:0x0053, B:19:0x0060, B:20:0x007c, B:22:0x0089, B:23:0x0015, B:26:0x0022), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean k(com.google.firebase.messaging.d0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 0
            java.lang.String r2 = r7.b()     // Catch: java.io.IOException -> L1f
            int r3 = r2.hashCode()     // Catch: java.io.IOException -> L1f
            r4 = 83
            r5 = 1
            if (r3 == r4) goto L22
            r4 = 85
            if (r3 == r4) goto L15
            goto L2c
        L15:
            java.lang.String r3 = "U"
            boolean r2 = r2.equals(r3)     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto L2c
            r2 = 1
            goto L2d
        L1f:
            r7 = move-exception
            goto La5
        L22:
            java.lang.String r3 = "S"
            boolean r2 = r2.equals(r3)     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto L2c
            r2 = 0
            goto L2d
        L2c:
            r2 = -1
        L2d:
            java.lang.String r3 = " succeeded."
            if (r2 == 0) goto L7c
            if (r2 == r5) goto L53
            boolean r2 = h()     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto La4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r2.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r3 = "Unknown topic operation"
            r2.append(r3)     // Catch: java.io.IOException -> L1f
            r2.append(r7)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = "."
            r2.append(r7)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r2.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r7)     // Catch: java.io.IOException -> L1f
            goto La4
        L53:
            java.lang.String r2 = r7.c()     // Catch: java.io.IOException -> L1f
            r6.e(r2)     // Catch: java.io.IOException -> L1f
            boolean r2 = h()     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto La4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r2.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r4 = "Unsubscribe from topic: "
            r2.append(r4)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r7.c()     // Catch: java.io.IOException -> L1f
            r2.append(r7)     // Catch: java.io.IOException -> L1f
            r2.append(r3)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r2.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r7)     // Catch: java.io.IOException -> L1f
            goto La4
        L7c:
            java.lang.String r2 = r7.c()     // Catch: java.io.IOException -> L1f
            r6.d(r2)     // Catch: java.io.IOException -> L1f
            boolean r2 = h()     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto La4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L1f
            r2.<init>()     // Catch: java.io.IOException -> L1f
            java.lang.String r4 = "Subscribe to topic: "
            r2.append(r4)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r7.c()     // Catch: java.io.IOException -> L1f
            r2.append(r7)     // Catch: java.io.IOException -> L1f
            r2.append(r3)     // Catch: java.io.IOException -> L1f
            java.lang.String r7 = r2.toString()     // Catch: java.io.IOException -> L1f
            android.util.Log.d(r0, r7)     // Catch: java.io.IOException -> L1f
        La4:
            return r5
        La5:
            java.lang.String r2 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r3 = r7.getMessage()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Ld7
            java.lang.String r2 = "INTERNAL_SERVER_ERROR"
            java.lang.String r3 = r7.getMessage()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Ld7
            java.lang.String r2 = "TOO_MANY_SUBSCRIBERS"
            java.lang.String r3 = r7.getMessage()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Lca
            goto Ld7
        Lca:
            java.lang.String r2 = r7.getMessage()
            if (r2 != 0) goto Ld6
            java.lang.String r7 = "Topic operation failed without exception message. Will retry Topic operation."
            android.util.Log.e(r0, r7)
            return r1
        Ld6:
            throw r7
        Ld7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Topic operation failed: "
            r2.append(r3)
            java.lang.String r7 = r7.getMessage()
            r2.append(r7)
            java.lang.String r7 = ". Will retry Topic operation."
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            android.util.Log.e(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.k(com.google.firebase.messaging.d0):boolean");
    }

    void l(java.lang.Runnable runnable, long j9) {
        this.f22354f.schedule(runnable, j9, java.util.concurrent.TimeUnit.SECONDS);
    }

    com.google.android.gms.tasks.Task m(com.google.firebase.messaging.d0 d0Var) {
        this.f22356h.a(d0Var);
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        b(d0Var, taskCompletionSource);
        return taskCompletionSource.a();
    }

    synchronized void n(boolean z9) {
        this.f22355g = z9;
    }

    void p() {
        if (g()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.Task q(java.lang.String str) {
        com.google.android.gms.tasks.Task m9 = m(com.google.firebase.messaging.d0.f(str));
        p();
        return m9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x000d, code lost:
    
        if (h() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x001b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean r() {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.e0 r0 = r2.f22356h     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.d0 r0 = r0.c()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1c
            boolean r0 = h()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L2e
        L19:
            r0 = 1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            boolean r1 = r2.k(r0)
            if (r1 != 0) goto L25
            r0 = 0
            return r0
        L25:
            com.google.firebase.messaging.e0 r1 = r2.f22356h
            r1.e(r0)
            r2.j(r0)
            goto L0
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.r():boolean");
    }

    void s(long j9) {
        l(new com.google.firebase.messaging.g0(this, this.f22349a, this.f22350b, java.lang.Math.min(java.lang.Math.max(30L, 2 * j9), f22348i)), j9);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.Task t(java.lang.String str) {
        com.google.android.gms.tasks.Task m9 = m(com.google.firebase.messaging.d0.g(str));
        p();
        return m9;
    }
}
