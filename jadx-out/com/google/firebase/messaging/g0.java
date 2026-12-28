package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class g0 implements java.lang.Runnable {

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.Object f22429f = new java.lang.Object();

    /* renamed from: g, reason: collision with root package name */
    private static java.lang.Boolean f22430g;

    /* renamed from: h, reason: collision with root package name */
    private static java.lang.Boolean f22431h;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22432a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.messaging.Metadata f22433b;

    /* renamed from: c, reason: collision with root package name */
    private final android.os.PowerManager.WakeLock f22434c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.messaging.TopicsSubscriber f22435d;

    /* renamed from: e, reason: collision with root package name */
    private final long f22436e;

    class a extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private com.google.firebase.messaging.g0 f22437a;

        public a(com.google.firebase.messaging.g0 g0Var) {
            this.f22437a = g0Var;
        }

        public void a() {
            if (com.google.firebase.messaging.g0.j()) {
                android.util.Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            com.google.firebase.messaging.g0.this.f22432a.registerReceiver(this, new android.content.IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(android.content.Context context, android.content.Intent intent) {
            try {
                com.google.firebase.messaging.g0 g0Var = this.f22437a;
                if (g0Var == null) {
                    return;
                }
                if (g0Var.i()) {
                    if (com.google.firebase.messaging.g0.j()) {
                        android.util.Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f22437a.f22435d.l(this.f22437a, 0L);
                    context.unregisterReceiver(this);
                    this.f22437a = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    g0(com.google.firebase.messaging.TopicsSubscriber topicsSubscriber, android.content.Context context, com.google.firebase.messaging.Metadata metadata, long j9) {
        this.f22435d = topicsSubscriber;
        this.f22432a = context;
        this.f22436e = j9;
        this.f22433b = metadata;
        this.f22434c = ((android.os.PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static java.lang.String e(java.lang.String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(android.content.Context context) {
        boolean booleanValue;
        synchronized (f22429f) {
            try {
                java.lang.Boolean bool = f22431h;
                java.lang.Boolean valueOf = java.lang.Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f22431h = valueOf;
                booleanValue = valueOf.booleanValue();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    private static boolean g(android.content.Context context, java.lang.String str, java.lang.Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z9 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z9 && android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", e(str));
        }
        return z9;
    }

    private static boolean h(android.content.Context context) {
        boolean booleanValue;
        synchronized (f22429f) {
            try {
                java.lang.Boolean bool = f22430g;
                java.lang.Boolean valueOf = java.lang.Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f22430g = valueOf;
                booleanValue = valueOf.booleanValue();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        boolean z9;
        try {
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) this.f22432a.getSystemService("connectivity");
            android.net.NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                z9 = activeNetworkInfo.isConnected();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return android.os.Build.VERSION.SDK_INT == 23 && android.util.Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    public void run() {
        android.os.PowerManager.WakeLock wakeLock;
        if (h(this.f22432a)) {
            this.f22434c.acquire(com.google.firebase.messaging.AbstractC1865e.f22414a);
        }
        try {
            try {
                try {
                    this.f22435d.n(true);
                    if (!this.f22433b.g()) {
                        this.f22435d.n(false);
                        if (!h(this.f22432a)) {
                            return;
                        } else {
                            wakeLock = this.f22434c;
                        }
                    } else if (!f(this.f22432a) || i()) {
                        if (this.f22435d.r()) {
                            this.f22435d.n(false);
                        } else {
                            this.f22435d.s(this.f22436e);
                        }
                        if (!h(this.f22432a)) {
                            return;
                        } else {
                            wakeLock = this.f22434c;
                        }
                    } else {
                        new com.google.firebase.messaging.g0.a(this).a();
                        if (!h(this.f22432a)) {
                            return;
                        } else {
                            wakeLock = this.f22434c;
                        }
                    }
                    wakeLock.release();
                } catch (java.lang.RuntimeException unused) {
                    android.util.Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            } catch (java.io.IOException e9) {
                android.util.Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e9.getMessage());
                this.f22435d.n(false);
                if (h(this.f22432a)) {
                    this.f22434c.release();
                }
            }
        } catch (java.lang.Throwable th) {
            if (h(this.f22432a)) {
                try {
                    this.f22434c.release();
                } catch (java.lang.RuntimeException unused2) {
                    android.util.Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
