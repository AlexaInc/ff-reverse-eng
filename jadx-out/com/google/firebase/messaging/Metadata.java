package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Metadata {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22302a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f22303b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f22304c;

    /* renamed from: d, reason: collision with root package name */
    private int f22305d;

    /* renamed from: e, reason: collision with root package name */
    private int f22306e = 0;

    Metadata(android.content.Context context) {
        this.f22302a = context;
    }

    static java.lang.String c(com.google.firebase.FirebaseApp firebaseApp) {
        java.lang.String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        java.lang.String applicationId = firebaseApp.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:")) {
            return applicationId;
        }
        java.lang.String[] split = applicationId.split(":");
        if (split.length < 2) {
            return null;
        }
        java.lang.String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private android.content.pm.PackageInfo f(java.lang.String str) {
        try {
            return this.f22302a.getPackageManager().getPackageInfo(str, 0);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            android.util.Log.w("FirebaseMessaging", "Failed to find package " + e9);
            return null;
        }
    }

    private synchronized void h() {
        android.content.pm.PackageInfo f9 = f(this.f22302a.getPackageName());
        if (f9 != null) {
            this.f22303b = java.lang.Integer.toString(f9.versionCode);
            this.f22304c = f9.versionName;
        }
    }

    synchronized java.lang.String a() {
        try {
            if (this.f22303b == null) {
                h();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22303b;
    }

    synchronized java.lang.String b() {
        try {
            if (this.f22304c == null) {
                h();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22304c;
    }

    synchronized int d() {
        android.content.pm.PackageInfo f9;
        try {
            if (this.f22305d == 0 && (f9 = f("com.google.android.gms")) != null) {
                this.f22305d = f9.versionCode;
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22305d;
    }

    synchronized int e() {
        int i9 = this.f22306e;
        if (i9 != 0) {
            return i9;
        }
        android.content.pm.PackageManager packageManager = this.f22302a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            android.util.Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!com.google.android.gms.common.util.o.g()) {
            android.content.Intent intent = new android.content.Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            java.util.List<android.content.pm.ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.f22306e = 1;
                return 1;
            }
        }
        android.content.Intent intent2 = new android.content.Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        java.util.List<android.content.pm.ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
            this.f22306e = 2;
            return 2;
        }
        android.util.Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.o.g()) {
            this.f22306e = 2;
        } else {
            this.f22306e = 1;
        }
        return this.f22306e;
    }

    boolean g() {
        return e() != 0;
    }
}
