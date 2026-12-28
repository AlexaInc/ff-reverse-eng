package androidx.browser.customtabs;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f8336a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final e.b f8337b;

    /* renamed from: c, reason: collision with root package name */
    private final e.InterfaceC1921a f8338c;

    /* renamed from: d, reason: collision with root package name */
    private final android.content.ComponentName f8339d;

    /* renamed from: e, reason: collision with root package name */
    private final android.app.PendingIntent f8340e;

    f(e.b bVar, e.InterfaceC1921a interfaceC1921a, android.content.ComponentName componentName, android.app.PendingIntent pendingIntent) {
        this.f8337b = bVar;
        this.f8338c = interfaceC1921a;
        this.f8339d = componentName;
        this.f8340e = pendingIntent;
    }

    private void a(android.os.Bundle bundle) {
        android.app.PendingIntent pendingIntent = this.f8340e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    private android.os.Bundle b(android.os.Bundle bundle) {
        android.os.Bundle bundle2 = new android.os.Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    android.os.IBinder c() {
        return this.f8338c.asBinder();
    }

    android.content.ComponentName d() {
        return this.f8339d;
    }

    android.app.PendingIntent e() {
        return this.f8340e;
    }

    public boolean f(android.net.Uri uri, android.os.Bundle bundle, java.util.List list) {
        try {
            return this.f8337b.Y(this.f8338c, uri, b(bundle), list);
        } catch (android.os.RemoteException unused) {
            return false;
        }
    }
}
