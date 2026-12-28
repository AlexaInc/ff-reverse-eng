package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class T {
    public static /* synthetic */ void a(android.content.Context context, boolean z9, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        java.lang.Object systemService;
        java.lang.String notificationDelegate;
        try {
            if (!b(context)) {
                android.util.Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                return;
            }
            com.google.firebase.messaging.V.e(context, true);
            systemService = context.getSystemService((java.lang.Class<java.lang.Object>) android.app.NotificationManager.class);
            android.app.NotificationManager notificationManager = (android.app.NotificationManager) systemService;
            if (z9) {
                notificationManager.setNotificationDelegate("com.google.android.gms");
            } else {
                notificationDelegate = notificationManager.getNotificationDelegate();
                if ("com.google.android.gms".equals(notificationDelegate)) {
                    notificationManager.setNotificationDelegate(null);
                }
            }
        } finally {
            taskCompletionSource.e(null);
        }
    }

    private static boolean b(android.content.Context context) {
        return android.os.Binder.getCallingUid() == context.getApplicationInfo().uid;
    }

    static void c(android.content.Context context) {
        if (com.google.firebase.messaging.V.c(context)) {
            return;
        }
        e(new androidx.privacysandbox.ads.adservices.measurement.l(), context, f(context));
    }

    static boolean d(android.content.Context context) {
        java.lang.Object systemService;
        java.lang.String notificationDelegate;
        if (!com.google.android.gms.common.util.o.i()) {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            }
            return false;
        }
        if (!b(context)) {
            android.util.Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            return false;
        }
        systemService = context.getSystemService((java.lang.Class<java.lang.Object>) android.app.NotificationManager.class);
        notificationDelegate = ((android.app.NotificationManager) systemService).getNotificationDelegate();
        if (!"com.google.android.gms".equals(notificationDelegate)) {
            return false;
        }
        if (!android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        android.util.Log.d("FirebaseMessaging", "GMS core is set for proxying");
        return true;
    }

    static com.google.android.gms.tasks.Task e(java.util.concurrent.Executor executor, final android.content.Context context, final boolean z9) {
        if (!com.google.android.gms.common.util.o.i()) {
            return com.google.android.gms.tasks.AbstractC1789c.f(null);
        }
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        executor.execute(new java.lang.Runnable() { // from class: com.google.firebase.messaging.S
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.messaging.T.a(context, z9, taskCompletionSource);
            }
        });
        return taskCompletionSource.a();
    }

    private static boolean f(android.content.Context context) {
        android.content.pm.ApplicationInfo applicationInfo;
        android.os.Bundle bundle;
        try {
            android.content.Context applicationContext = context.getApplicationContext();
            android.content.pm.PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
