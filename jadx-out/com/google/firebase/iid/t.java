package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class t {

    /* renamed from: c, reason: collision with root package name */
    private static com.google.firebase.iid.t f22213c;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Boolean f22214a = null;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Boolean f22215b = null;

    private t() {
    }

    public static synchronized com.google.firebase.iid.t a() {
        com.google.firebase.iid.t tVar;
        synchronized (com.google.firebase.iid.t.class) {
            try {
                if (f22213c == null) {
                    f22213c = new com.google.firebase.iid.t();
                }
                tVar = f22213c;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    boolean b(android.content.Context context) {
        if (this.f22215b == null) {
            this.f22215b = java.lang.Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f22214a.booleanValue() && android.util.Log.isLoggable("FirebaseInstanceId", 3)) {
            android.util.Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22215b.booleanValue();
    }

    boolean c(android.content.Context context) {
        if (this.f22214a == null) {
            this.f22214a = java.lang.Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f22214a.booleanValue() && android.util.Log.isLoggable("FirebaseInstanceId", 3)) {
            android.util.Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f22214a.booleanValue();
    }
}
