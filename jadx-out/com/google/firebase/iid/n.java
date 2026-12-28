package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22201a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f22202b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f22203c;

    /* renamed from: d, reason: collision with root package name */
    private int f22204d;

    /* renamed from: e, reason: collision with root package name */
    private int f22205e = 0;

    public n(android.content.Context context) {
        this.f22201a = context;
    }

    public static java.lang.String c(com.google.firebase.FirebaseApp firebaseApp) {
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
            return this.f22201a.getPackageManager().getPackageInfo(str, 0);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            java.lang.String valueOf = java.lang.String.valueOf(e9);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 23);
            sb.append("Failed to find package ");
            sb.append(valueOf);
            android.util.Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    private synchronized void h() {
        android.content.pm.PackageInfo f9 = f(this.f22201a.getPackageName());
        if (f9 != null) {
            this.f22202b = java.lang.Integer.toString(f9.versionCode);
            this.f22203c = f9.versionName;
        }
    }

    public synchronized java.lang.String a() {
        try {
            if (this.f22202b == null) {
                h();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22202b;
    }

    public synchronized java.lang.String b() {
        try {
            if (this.f22203c == null) {
                h();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22203c;
    }

    public synchronized int d() {
        android.content.pm.PackageInfo f9;
        try {
            if (this.f22204d == 0 && (f9 = f("com.google.android.gms")) != null) {
                this.f22204d = f9.versionCode;
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f22204d;
    }

    public synchronized int e() {
        int i9 = this.f22205e;
        if (i9 != 0) {
            return i9;
        }
        android.content.pm.PackageManager packageManager = this.f22201a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            android.util.Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i10 = 1;
        if (!com.google.android.gms.common.util.o.g()) {
            android.content.Intent intent = new android.content.Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            java.util.List<android.content.pm.ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.f22205e = 1;
                return 1;
            }
        }
        android.content.Intent intent2 = new android.content.Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        java.util.List<android.content.pm.ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
            this.f22205e = 2;
            return 2;
        }
        android.util.Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.o.g()) {
            this.f22205e = 2;
            i10 = 2;
        } else {
            this.f22205e = 1;
        }
        return i10;
    }

    public boolean g() {
        return e() != 0;
    }
}
