package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Z {

    /* renamed from: e, reason: collision with root package name */
    private static com.google.firebase.messaging.Z f22362e;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f22363a = null;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Boolean f22364b = null;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Boolean f22365c = null;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Queue f22366d = new java.util.ArrayDeque();

    private Z() {
    }

    private int a(android.content.Context context, android.content.Intent intent) {
        android.content.ComponentName startService;
        java.lang.String f9 = f(context, intent);
        if (f9 != null) {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Restricting intent to a specific service: " + f9);
            }
            intent.setClassName(context.getPackageName(), f9);
        }
        try {
            if (e(context)) {
                startService = com.google.firebase.messaging.i0.g(context, intent);
            } else {
                startService = context.startService(intent);
                android.util.Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
            }
            if (startService != null) {
                return -1;
            }
            android.util.Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
            return 404;
        } catch (java.lang.IllegalStateException e9) {
            android.util.Log.e("FirebaseMessaging", "Failed to start service while in background: " + e9);
            return 402;
        } catch (java.lang.SecurityException e10) {
            android.util.Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e10);
            return 401;
        }
    }

    static synchronized com.google.firebase.messaging.Z b() {
        com.google.firebase.messaging.Z z9;
        synchronized (com.google.firebase.messaging.Z.class) {
            try {
                if (f22362e == null) {
                    f22362e = new com.google.firebase.messaging.Z();
                }
                z9 = f22362e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    private synchronized java.lang.String f(android.content.Context context, android.content.Intent intent) {
        android.content.pm.ServiceInfo serviceInfo;
        java.lang.String str;
        try {
            java.lang.String str2 = this.f22363a;
            if (str2 != null) {
                return str2;
            }
            android.content.pm.ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        this.f22363a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f22363a = serviceInfo.name;
                    }
                    return this.f22363a;
                }
                android.util.Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                return null;
            }
            android.util.Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
            return null;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    android.content.Intent c() {
        return (android.content.Intent) this.f22366d.poll();
    }

    boolean d(android.content.Context context) {
        if (this.f22365c == null) {
            this.f22365c = java.lang.Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f22364b.booleanValue() && android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22365c.booleanValue();
    }

    boolean e(android.content.Context context) {
        if (this.f22364b == null) {
            this.f22364b = java.lang.Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f22364b.booleanValue() && android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22364b.booleanValue();
    }

    public int g(android.content.Context context, android.content.Intent intent) {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Starting service");
        }
        this.f22366d.offer(intent);
        android.content.Intent intent2 = new android.content.Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return a(context, intent2);
    }
}
