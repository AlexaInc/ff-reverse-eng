package v3;

/* renamed from: v3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3338a extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.ref.SoftReference f31104a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.ref.SoftReference f31105b;

    private final int e(android.content.Context context, android.content.Intent intent) {
        android.app.PendingIntent pendingIntent = (android.app.PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (android.app.PendingIntent.CanceledException unused) {
                android.util.Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        android.os.Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new android.os.Bundle();
        }
        if (j$.util.Objects.equals(intent.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            c(context, extras);
            return -1;
        }
        android.util.Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    }

    protected java.util.concurrent.Executor a() {
        java.util.concurrent.ExecutorService executorService;
        synchronized (v3.AbstractC3338a.class) {
            try {
                java.lang.ref.SoftReference softReference = f31104a;
                executorService = softReference != null ? (java.util.concurrent.ExecutorService) softReference.get() : null;
                if (executorService == null) {
                    e4.e.a();
                    executorService = java.util.concurrent.Executors.unconfigurableExecutorService(java.util.concurrent.Executors.newCachedThreadPool(new H3.a("firebase-iid-executor")));
                    f31104a = new java.lang.ref.SoftReference(executorService);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    protected abstract int b(android.content.Context context, com.google.android.gms.cloudmessaging.CloudMessage cloudMessage);

    protected abstract void c(android.content.Context context, android.os.Bundle bundle);

    final /* synthetic */ void d(android.content.Intent intent, final android.content.Context context, boolean z9, android.content.BroadcastReceiver.PendingResult pendingResult) {
        java.util.concurrent.Executor executor;
        int i9;
        try {
            android.os.Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
            android.content.Intent intent2 = parcelableExtra instanceof android.content.Intent ? (android.content.Intent) parcelableExtra : null;
            if (intent2 != null) {
                i9 = e(context, intent2);
            } else if (intent.getExtras() == null) {
                i9 = 500;
            } else {
                final com.google.android.gms.cloudmessaging.CloudMessage cloudMessage = new com.google.android.gms.cloudmessaging.CloudMessage(intent);
                final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                synchronized (v3.AbstractC3338a.class) {
                    try {
                        java.lang.ref.SoftReference softReference = f31105b;
                        executor = softReference != null ? (java.util.concurrent.Executor) softReference.get() : null;
                        if (executor == null) {
                            e4.e.a();
                            java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(1, 1, 60L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new H3.a("pscm-ack-executor"));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            executor = java.util.concurrent.Executors.unconfigurableExecutorService(threadPoolExecutor);
                            f31105b = new java.lang.ref.SoftReference(executor);
                        }
                    } finally {
                    }
                }
                executor.execute(new java.lang.Runnable() { // from class: com.google.android.gms.cloudmessaging.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.gms.tasks.Task c9;
                        com.google.android.gms.cloudmessaging.CloudMessage cloudMessage2 = cloudMessage;
                        if (android.text.TextUtils.isEmpty(cloudMessage2.J2())) {
                            c9 = com.google.android.gms.tasks.AbstractC1789c.f(null);
                        } else {
                            android.os.Bundle bundle = new android.os.Bundle();
                            bundle.putString("google.message_id", cloudMessage2.J2());
                            java.lang.Integer K22 = cloudMessage2.K2();
                            if (K22 != null) {
                                bundle.putInt("google.product_id", K22.intValue());
                            }
                            android.content.Context context2 = context;
                            bundle.putBoolean("supports_message_handled", true);
                            c9 = v3.w.b(context2).c(2, bundle);
                        }
                        final java.util.concurrent.CountDownLatch countDownLatch2 = countDownLatch;
                        c9.addOnCompleteListener(new java.util.concurrent.Executor() { // from class: v3.g
                            @Override // java.util.concurrent.Executor
                            public final void execute(java.lang.Runnable runnable) {
                                runnable.run();
                            }
                        }, new com.google.android.gms.tasks.OnCompleteListener() { // from class: v3.h
                            @Override // com.google.android.gms.tasks.OnCompleteListener
                            public final void onComplete(com.google.android.gms.tasks.Task task) {
                                countDownLatch2.countDown();
                            }
                        });
                    }
                });
                int b9 = b(context, cloudMessage);
                try {
                    if (!countDownLatch.await(java.util.concurrent.TimeUnit.SECONDS.toMillis(1L), java.util.concurrent.TimeUnit.MILLISECONDS)) {
                        android.util.Log.w("CloudMessagingReceiver", "Message ack timed out");
                    }
                } catch (java.lang.InterruptedException e9) {
                    android.util.Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e9.toString()));
                }
                i9 = b9;
            }
            if (z9 && pendingResult != null) {
                pendingResult.setResultCode(i9);
            }
            if (pendingResult != null) {
                pendingResult.finish();
            }
        } catch (java.lang.Throwable th) {
            if (pendingResult != null) {
                pendingResult.finish();
            }
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final android.content.Context context, final android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        final boolean isOrderedBroadcast = isOrderedBroadcast();
        final android.content.BroadcastReceiver.PendingResult goAsync = goAsync();
        a().execute(new java.lang.Runnable() { // from class: v3.i
            @Override // java.lang.Runnable
            public final void run() {
                v3.AbstractC3338a.this.d(intent, context, isOrderedBroadcast, goAsync);
            }
        });
    }
}
