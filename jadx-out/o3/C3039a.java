package o3;

/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3039a {

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.common.ServiceConnectionC1166a f29737a;

    /* renamed from: b, reason: collision with root package name */
    a4.f f29738b;

    /* renamed from: c, reason: collision with root package name */
    boolean f29739c;

    /* renamed from: d, reason: collision with root package name */
    final java.lang.Object f29740d = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    o3.C3041c f29741e;

    /* renamed from: f, reason: collision with root package name */
    private final android.content.Context f29742f;

    /* renamed from: g, reason: collision with root package name */
    final long f29743g;

    /* renamed from: o3.a$a, reason: collision with other inner class name */
    public static final class C0368a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f29744a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f29745b;

        public C0368a(java.lang.String str, boolean z9) {
            this.f29744a = str;
            this.f29745b = z9;
        }

        public java.lang.String a() {
            return this.f29744a;
        }

        public boolean b() {
            return this.f29745b;
        }

        public java.lang.String toString() {
            java.lang.String str = this.f29744a;
            boolean z9 = this.f29745b;
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z9);
            return sb.toString();
        }
    }

    public C3039a(android.content.Context context, long j9, boolean z9, boolean z10) {
        android.content.Context applicationContext;
        z3.AbstractC3519k.l(context);
        if (z9 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f29742f = context;
        this.f29739c = false;
        this.f29743g = j9;
    }

    public static o3.C3039a.C0368a a(android.content.Context context) {
        o3.C3039a c3039a = new o3.C3039a(context, -1L, true, false);
        try {
            long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
            c3039a.d(false);
            o3.C3039a.C0368a f9 = c3039a.f(-1);
            c3039a.e(f9, true, 0.0f, android.os.SystemClock.elapsedRealtime() - elapsedRealtime, "", null);
            return f9;
        } finally {
        }
    }

    private final o3.C3039a.C0368a f(int i9) {
        o3.C3039a.C0368a c0368a;
        z3.AbstractC3519k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f29739c) {
                    synchronized (this.f29740d) {
                        o3.C3041c c3041c = this.f29741e;
                        if (c3041c == null || !c3041c.f29750d) {
                            throw new java.io.IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f29739c) {
                            throw new java.io.IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (java.lang.Exception e9) {
                        throw new java.io.IOException("AdvertisingIdClient cannot reconnect.", e9);
                    }
                }
                z3.AbstractC3519k.l(this.f29737a);
                z3.AbstractC3519k.l(this.f29738b);
                try {
                    c0368a = new o3.C3039a.C0368a(this.f29738b.a(), this.f29738b.I(true));
                } catch (android.os.RemoteException e10) {
                    android.util.Log.i("AdvertisingIdClient", "GMS remote exception ", e10);
                    throw new java.io.IOException("Remote exception");
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        g();
        return c0368a;
    }

    private final void g() {
        synchronized (this.f29740d) {
            o3.C3041c c3041c = this.f29741e;
            if (c3041c != null) {
                c3041c.f29749c.countDown();
                try {
                    this.f29741e.join();
                } catch (java.lang.InterruptedException unused) {
                }
            }
            long j9 = this.f29743g;
            if (j9 > 0) {
                this.f29741e = new o3.C3041c(this, j9);
            }
        }
    }

    public final void c() {
        z3.AbstractC3519k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f29742f == null || this.f29737a == null) {
                    return;
                }
                try {
                    if (this.f29739c) {
                        G3.a.b().c(this.f29742f, this.f29737a);
                    }
                } catch (java.lang.Throwable th) {
                    android.util.Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f29739c = false;
                this.f29738b = null;
                this.f29737a = null;
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z9) {
        z3.AbstractC3519k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f29739c) {
                    c();
                }
                android.content.Context context = this.f29742f;
                try {
                    context.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0);
                    int isGooglePlayServicesAvailable = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, com.google.android.gms.common.AbstractC1180j.f16027a);
                    if (isGooglePlayServicesAvailable != 0 && isGooglePlayServicesAvailable != 2) {
                        throw new java.io.IOException("Google Play services not available");
                    }
                    com.google.android.gms.common.ServiceConnectionC1166a serviceConnectionC1166a = new com.google.android.gms.common.ServiceConnectionC1166a();
                    android.content.Intent intent = new android.content.Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!G3.a.b().a(context, intent, serviceConnectionC1166a, 1)) {
                            throw new java.io.IOException("Connection failure");
                        }
                        this.f29737a = serviceConnectionC1166a;
                        try {
                            this.f29738b = a4.e.f(serviceConnectionC1166a.a(10000L, java.util.concurrent.TimeUnit.MILLISECONDS));
                            this.f29739c = true;
                            if (z9) {
                                g();
                            }
                        } catch (java.lang.InterruptedException unused) {
                            throw new java.io.IOException("Interrupted exception");
                        } catch (java.lang.Throwable th) {
                            throw new java.io.IOException(th);
                        }
                    } finally {
                        java.io.IOException iOException = new java.io.IOException(th);
                    }
                } catch (android.content.pm.PackageManager.NameNotFoundException unused2) {
                    throw new com.google.android.gms.common.C1172g(9);
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    final boolean e(o3.C3039a.C0368a c0368a, boolean z9, float f9, long j9, java.lang.String str, java.lang.Throwable th) {
        if (java.lang.Math.random() > 0.0d) {
            return false;
        }
        java.util.HashMap hashMap = new java.util.HashMap();
        hashMap.put("app_context", "1");
        if (c0368a != null) {
            hashMap.put("limit_ad_tracking", true != c0368a.b() ? "0" : "1");
            java.lang.String a9 = c0368a.a();
            if (a9 != null) {
                hashMap.put("ad_id_size", java.lang.Integer.toString(a9.length()));
            }
        }
        if (th != null) {
            hashMap.put("error", th.getClass().getName());
        }
        hashMap.put("tag", "AdvertisingIdClient");
        hashMap.put("time_spent", java.lang.Long.toString(j9));
        new o3.C3040b(this, hashMap).start();
        return true;
    }

    protected final void finalize() {
        c();
        super.finalize();
    }

    public static void b(boolean z9) {
    }
}
