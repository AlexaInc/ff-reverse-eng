package com.google.android.gms.cloudmessaging;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: h, reason: collision with root package name */
    private static int f15699h;

    /* renamed from: i, reason: collision with root package name */
    private static android.app.PendingIntent f15700i;

    /* renamed from: j, reason: collision with root package name */
    private static final java.util.concurrent.Executor f15701j = new java.util.concurrent.Executor() { // from class: v3.y
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final java.util.regex.Pattern f15702k = java.util.regex.Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f15704b;

    /* renamed from: c, reason: collision with root package name */
    private final v3.x f15705c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f15706d;

    /* renamed from: f, reason: collision with root package name */
    private android.os.Messenger f15708f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.gms.cloudmessaging.zzd f15709g;

    /* renamed from: a, reason: collision with root package name */
    private final y.i f15703a = new y.i();

    /* renamed from: e, reason: collision with root package name */
    private final android.os.Messenger f15707e = new android.os.Messenger(new com.google.android.gms.cloudmessaging.c(this, android.os.Looper.getMainLooper()));

    public a(android.content.Context context) {
        this.f15704b = context;
        this.f15705c = new v3.x(context);
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, java.util.concurrent.TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f15706d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ com.google.android.gms.tasks.Task e(android.os.Bundle bundle) {
        return m(bundle) ? com.google.android.gms.tasks.AbstractC1789c.f(null) : com.google.android.gms.tasks.AbstractC1789c.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(com.google.android.gms.cloudmessaging.a aVar, android.os.Message message) {
        if (message != null) {
            java.lang.Object obj = message.obj;
            if (obj instanceof android.content.Intent) {
                android.content.Intent intent = (android.content.Intent) obj;
                intent.setExtrasClassLoader(new v3.f());
                if (intent.hasExtra("google.messenger")) {
                    android.os.Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof com.google.android.gms.cloudmessaging.zzd) {
                        aVar.f15709g = (com.google.android.gms.cloudmessaging.zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof android.os.Messenger) {
                        aVar.f15708f = (android.os.Messenger) parcelableExtra;
                    }
                }
                android.content.Intent intent2 = (android.content.Intent) message.obj;
                java.lang.String action = intent2.getAction();
                if (!j$.util.Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (android.util.Log.isLoggable("Rpc", 3)) {
                        android.util.Log.d("Rpc", "Unexpected response action: ".concat(java.lang.String.valueOf(action)));
                        return;
                    }
                    return;
                }
                java.lang.String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    java.util.regex.Matcher matcher = f15702k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (android.util.Log.isLoggable("Rpc", 3)) {
                            android.util.Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    java.lang.String group = matcher.group(1);
                    java.lang.String group2 = matcher.group(2);
                    if (group != null) {
                        android.os.Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", group2);
                        aVar.l(group, extras);
                        return;
                    }
                    return;
                }
                java.lang.String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    android.util.Log.w("Rpc", "Unexpected response, no error or registration id ".concat(java.lang.String.valueOf(intent2.getExtras())));
                    return;
                }
                if (android.util.Log.isLoggable("Rpc", 3)) {
                    android.util.Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (aVar.f15703a) {
                        for (int i9 = 0; i9 < aVar.f15703a.size(); i9++) {
                            try {
                                aVar.l((java.lang.String) aVar.f15703a.h(i9), intent2.getExtras());
                            } catch (java.lang.Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                java.lang.String[] split = stringExtra2.split("\\|");
                if (split.length <= 2 || !j$.util.Objects.equals(split[1], "ID")) {
                    android.util.Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                java.lang.String str = split[2];
                java.lang.String str2 = split[3];
                if (str2.startsWith(":")) {
                    str2 = str2.substring(1);
                }
                aVar.l(str, intent2.putExtra("error", str2).getExtras());
                return;
            }
        }
        android.util.Log.w("Rpc", "Dropping invalid message");
    }

    private final com.google.android.gms.tasks.Task i(android.os.Bundle bundle) {
        final java.lang.String j9 = j();
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        synchronized (this.f15703a) {
            this.f15703a.put(j9, taskCompletionSource);
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f15705c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f15704b, intent);
        intent.putExtra(io.jsonwebtoken.JwsHeader.KEY_ID, "|ID|" + j9 + "|");
        if (android.util.Log.isLoggable("Rpc", 3)) {
            android.util.Log.d("Rpc", "Sending ".concat(java.lang.String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f15707e);
        if (this.f15708f != null || this.f15709g != null) {
            android.os.Message obtain = android.os.Message.obtain();
            obtain.obj = intent;
            try {
                android.os.Messenger messenger = this.f15708f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    this.f15709g.l(obtain);
                }
            } catch (android.os.RemoteException unused) {
                if (android.util.Log.isLoggable("Rpc", 3)) {
                    android.util.Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            final java.util.concurrent.ScheduledFuture<?> schedule = this.f15706d.schedule(new java.lang.Runnable() { // from class: v3.e
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.google.android.gms.tasks.TaskCompletionSource.this.d(new java.io.IOException("TIMEOUT"))) {
                        android.util.Log.w("Rpc", "No response");
                    }
                }
            }, 30L, java.util.concurrent.TimeUnit.SECONDS);
            taskCompletionSource.a().addOnCompleteListener(f15701j, new com.google.android.gms.tasks.OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(com.google.android.gms.tasks.Task task) {
                    com.google.android.gms.cloudmessaging.a.this.h(j9, schedule, task);
                }
            });
            return taskCompletionSource.a();
        }
        if (this.f15705c.b() == 2) {
            this.f15704b.sendBroadcast(intent);
        } else {
            this.f15704b.startService(intent);
        }
        final java.util.concurrent.ScheduledFuture schedule2 = this.f15706d.schedule(new java.lang.Runnable() { // from class: v3.e
            @Override // java.lang.Runnable
            public final void run() {
                if (com.google.android.gms.tasks.TaskCompletionSource.this.d(new java.io.IOException("TIMEOUT"))) {
                    android.util.Log.w("Rpc", "No response");
                }
            }
        }, 30L, java.util.concurrent.TimeUnit.SECONDS);
        taskCompletionSource.a().addOnCompleteListener(f15701j, new com.google.android.gms.tasks.OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(com.google.android.gms.tasks.Task task) {
                com.google.android.gms.cloudmessaging.a.this.h(j9, schedule2, task);
            }
        });
        return taskCompletionSource.a();
    }

    private static synchronized java.lang.String j() {
        java.lang.String num;
        synchronized (com.google.android.gms.cloudmessaging.a.class) {
            int i9 = f15699h;
            f15699h = i9 + 1;
            num = java.lang.Integer.toString(i9);
        }
        return num;
    }

    private static synchronized void k(android.content.Context context, android.content.Intent intent) {
        synchronized (com.google.android.gms.cloudmessaging.a.class) {
            try {
                if (f15700i == null) {
                    android.content.Intent intent2 = new android.content.Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f15700i = android.app.PendingIntent.getBroadcast(context, 0, intent2, e4.AbstractC1931a.f23535a);
                }
                intent.putExtra("app", f15700i);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final void l(java.lang.String str, android.os.Bundle bundle) {
        synchronized (this.f15703a) {
            try {
                com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = (com.google.android.gms.tasks.TaskCompletionSource) this.f15703a.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.c(bundle);
                    return;
                }
                android.util.Log.w("Rpc", "Missing callback for " + str);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(android.os.Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public com.google.android.gms.tasks.Task a() {
        return this.f15705c.a() >= 241100000 ? v3.w.b(this.f15704b).d(5, android.os.Bundle.EMPTY).continueWith(f15701j, new com.google.android.gms.tasks.Continuation() { // from class: v3.d
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                android.content.Intent intent = (android.content.Intent) ((android.os.Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new com.google.android.gms.cloudmessaging.CloudMessage(intent);
                }
                return null;
            }
        }) : com.google.android.gms.tasks.AbstractC1789c.e(new java.io.IOException("SERVICE_NOT_AVAILABLE"));
    }

    public com.google.android.gms.tasks.Task b(com.google.android.gms.cloudmessaging.CloudMessage cloudMessage) {
        if (this.f15705c.a() < 233700000) {
            return com.google.android.gms.tasks.AbstractC1789c.e(new java.io.IOException("SERVICE_NOT_AVAILABLE"));
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("google.message_id", cloudMessage.J2());
        java.lang.Integer K22 = cloudMessage.K2();
        if (K22 != null) {
            bundle.putInt("google.product_id", K22.intValue());
        }
        return v3.w.b(this.f15704b).c(3, bundle);
    }

    public com.google.android.gms.tasks.Task c(final android.os.Bundle bundle) {
        return this.f15705c.a() < 12000000 ? this.f15705c.b() != 0 ? i(bundle).continueWithTask(f15701j, new com.google.android.gms.tasks.Continuation() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                return com.google.android.gms.cloudmessaging.a.this.f(bundle, task);
            }
        }) : com.google.android.gms.tasks.AbstractC1789c.e(new java.io.IOException("MISSING_INSTANCEID_SERVICE")) : v3.w.b(this.f15704b).d(1, bundle).continueWith(f15701j, new com.google.android.gms.tasks.Continuation() { // from class: v3.c
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                if (task.isSuccessful()) {
                    return (android.os.Bundle) task.getResult();
                }
                if (android.util.Log.isLoggable("Rpc", 3)) {
                    android.util.Log.d("Rpc", "Error making request: ".concat(java.lang.String.valueOf(task.getException())));
                }
                throw new java.io.IOException("SERVICE_NOT_AVAILABLE", task.getException());
            }
        });
    }

    public com.google.android.gms.tasks.Task d(boolean z9) {
        if (this.f15705c.a() < 241100000) {
            return com.google.android.gms.tasks.AbstractC1789c.e(new java.io.IOException("SERVICE_NOT_AVAILABLE"));
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putBoolean("proxy_retention", z9);
        return v3.w.b(this.f15704b).c(4, bundle);
    }

    final /* synthetic */ com.google.android.gms.tasks.Task f(android.os.Bundle bundle, com.google.android.gms.tasks.Task task) {
        return (task.isSuccessful() && m((android.os.Bundle) task.getResult())) ? i(bundle).onSuccessTask(f15701j, new com.google.android.gms.tasks.SuccessContinuation() { // from class: com.google.android.gms.cloudmessaging.f
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.Task a(java.lang.Object obj) {
                return com.google.android.gms.cloudmessaging.a.e((android.os.Bundle) obj);
            }
        }) : task;
    }

    final /* synthetic */ void h(java.lang.String str, java.util.concurrent.ScheduledFuture scheduledFuture, com.google.android.gms.tasks.Task task) {
        synchronized (this.f15703a) {
            this.f15703a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
