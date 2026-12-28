package o3;

import a4.e;
import a4.f;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.C0812g;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.ServiceConnectionC0806a;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import z3.AbstractC2546k;

/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2257a {

    /* renamed from: a, reason: collision with root package name */
    ServiceConnectionC0806a f22705a;

    /* renamed from: b, reason: collision with root package name */
    f f22706b;

    /* renamed from: c, reason: collision with root package name */
    boolean f22707c;

    /* renamed from: d, reason: collision with root package name */
    final Object f22708d = new Object();

    /* renamed from: e, reason: collision with root package name */
    C2259c f22709e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f22710f;

    /* renamed from: g, reason: collision with root package name */
    final long f22711g;

    /* renamed from: o3.a$a, reason: collision with other inner class name */
    public static final class C0243a {

        /* renamed from: a, reason: collision with root package name */
        private final String f22712a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f22713b;

        public C0243a(String str, boolean z5) {
            this.f22712a = str;
            this.f22713b = z5;
        }

        public String a() {
            return this.f22712a;
        }

        public boolean b() {
            return this.f22713b;
        }

        public String toString() {
            String str = this.f22712a;
            boolean z5 = this.f22713b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z5);
            return sb.toString();
        }
    }

    public C2257a(Context context, long j5, boolean z5, boolean z6) {
        Context applicationContext;
        AbstractC2546k.l(context);
        if (z5 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f22710f = context;
        this.f22707c = false;
        this.f22711g = j5;
    }

    public static C0243a a(Context context) {
        C2257a c2257a = new C2257a(context, -1L, true, false);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c2257a.d(false);
            C0243a f5 = c2257a.f(-1);
            c2257a.e(f5, true, 0.0f, SystemClock.elapsedRealtime() - elapsedRealtime, "", null);
            return f5;
        } finally {
        }
    }

    private final C0243a f(int i5) {
        C0243a c0243a;
        AbstractC2546k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f22707c) {
                    synchronized (this.f22708d) {
                        C2259c c2259c = this.f22709e;
                        if (c2259c == null || !c2259c.f22718d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f22707c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e5) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e5);
                    }
                }
                AbstractC2546k.l(this.f22705a);
                AbstractC2546k.l(this.f22706b);
                try {
                    c0243a = new C0243a(this.f22706b.a(), this.f22706b.I(true));
                } catch (RemoteException e6) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e6);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c0243a;
    }

    private final void g() {
        synchronized (this.f22708d) {
            C2259c c2259c = this.f22709e;
            if (c2259c != null) {
                c2259c.f22717c.countDown();
                try {
                    this.f22709e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j5 = this.f22711g;
            if (j5 > 0) {
                this.f22709e = new C2259c(this, j5);
            }
        }
    }

    public final void c() {
        AbstractC2546k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f22710f == null || this.f22705a == null) {
                    return;
                }
                try {
                    if (this.f22707c) {
                        G3.a.b().c(this.f22710f, this.f22705a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f22707c = false;
                this.f22706b = null;
                this.f22705a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z5) {
        AbstractC2546k.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f22707c) {
                    c();
                }
                Context context = this.f22710f;
                try {
                    context.getPackageManager().getPackageInfo(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0);
                    int isGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, AbstractC0820j.f12944a);
                    if (isGooglePlayServicesAvailable != 0 && isGooglePlayServicesAvailable != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC0806a serviceConnectionC0806a = new ServiceConnectionC0806a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!G3.a.b().a(context, intent, serviceConnectionC0806a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f22705a = serviceConnectionC0806a;
                        try {
                            this.f22706b = e.f(serviceConnectionC0806a.a(10000L, TimeUnit.MILLISECONDS));
                            this.f22707c = true;
                            if (z5) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C0812g(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final boolean e(C0243a c0243a, boolean z5, float f5, long j5, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_context", "1");
        if (c0243a != null) {
            hashMap.put("limit_ad_tracking", true != c0243a.b() ? "0" : "1");
            String a5 = c0243a.a();
            if (a5 != null) {
                hashMap.put("ad_id_size", Integer.toString(a5.length()));
            }
        }
        if (th != null) {
            hashMap.put("error", th.getClass().getName());
        }
        hashMap.put("tag", "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j5));
        new C2258b(this, hashMap).start();
        return true;
    }

    protected final void finalize() {
        c();
        super.finalize();
    }

    public static void b(boolean z5) {
    }
}
