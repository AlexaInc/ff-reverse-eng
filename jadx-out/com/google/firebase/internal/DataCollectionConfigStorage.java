package com.google.firebase.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DataCollectionConfigStorage {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22265a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.SharedPreferences f22266b;

    /* renamed from: c, reason: collision with root package name */
    private final K5.c f22267c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f22268d;

    public DataCollectionConfigStorage(android.content.Context context, java.lang.String str, K5.c cVar) {
        android.content.Context a9 = a(context);
        this.f22265a = a9;
        this.f22266b = a9.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f22267c = cVar;
        this.f22268d = c();
    }

    private static android.content.Context a(android.content.Context context) {
        return android.os.Build.VERSION.SDK_INT < 24 ? context : androidx.core.content.b.b(context);
    }

    private boolean c() {
        return this.f22266b.contains("firebase_data_collection_default_enabled") ? this.f22266b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        android.content.pm.ApplicationInfo applicationInfo;
        android.os.Bundle bundle;
        try {
            android.content.pm.PackageManager packageManager = this.f22265a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f22265a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void f(boolean z9) {
        if (this.f22268d != z9) {
            this.f22268d = z9;
            this.f22267c.d(new K5.a(com.google.firebase.b.class, new com.google.firebase.b(z9)));
        }
    }

    public synchronized boolean b() {
        return this.f22268d;
    }

    public synchronized void e(java.lang.Boolean bool) {
        try {
            if (bool == null) {
                this.f22266b.edit().remove("firebase_data_collection_default_enabled").apply();
                f(d());
            } else {
                boolean equals = java.lang.Boolean.TRUE.equals(bool);
                this.f22266b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                f(equals);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }
}
