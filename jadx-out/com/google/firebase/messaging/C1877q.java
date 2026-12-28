package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1877q implements android.app.Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Queue f22470a = new java.util.ArrayDeque(10);

    C1877q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(android.content.Intent intent) {
        android.os.Bundle bundle = null;
        try {
            android.os.Bundle extras = intent.getExtras();
            if (extras != null) {
                java.lang.String h9 = com.google.firebase.messaging.M.h(extras);
                if (!android.text.TextUtils.isEmpty(h9)) {
                    if (this.f22470a.contains(h9)) {
                        return;
                    } else {
                        this.f22470a.add(h9);
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e9);
        }
        if (com.google.firebase.messaging.M.F(bundle)) {
            com.google.firebase.messaging.M.x(bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        final android.content.Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT <= 25) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.google.firebase.messaging.p
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.firebase.messaging.C1877q.this.b(intent);
                }
            });
        } else {
            b(intent);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(android.app.Activity activity) {
    }
}
