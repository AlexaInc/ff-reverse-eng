package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class D {

    /* renamed from: d, reason: collision with root package name */
    private static androidx.appcompat.app.D f7230d;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f7231a;

    /* renamed from: b, reason: collision with root package name */
    private final android.location.LocationManager f7232b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.appcompat.app.D.a f7233c = new androidx.appcompat.app.D.a();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f7234a;

        /* renamed from: b, reason: collision with root package name */
        long f7235b;

        a() {
        }
    }

    D(android.content.Context context, android.location.LocationManager locationManager) {
        this.f7231a = context;
        this.f7232b = locationManager;
    }

    static androidx.appcompat.app.D a(android.content.Context context) {
        if (f7230d == null) {
            android.content.Context applicationContext = context.getApplicationContext();
            f7230d = new androidx.appcompat.app.D(applicationContext, (android.location.LocationManager) applicationContext.getSystemService("location"));
        }
        return f7230d;
    }

    private android.location.Location b() {
        android.location.Location c9 = androidx.core.content.g.b(this.f7231a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        android.location.Location c10 = androidx.core.content.g.b(this.f7231a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (c10 == null || c9 == null) ? c10 != null ? c10 : c9 : c10.getTime() > c9.getTime() ? c10 : c9;
    }

    private android.location.Location c(java.lang.String str) {
        try {
            if (this.f7232b.isProviderEnabled(str)) {
                return this.f7232b.getLastKnownLocation(str);
            }
            return null;
        } catch (java.lang.Exception e9) {
            android.util.Log.d("TwilightManager", "Failed to get last known location", e9);
            return null;
        }
    }

    private boolean e() {
        return this.f7233c.f7235b > java.lang.System.currentTimeMillis();
    }

    private void f(android.location.Location location) {
        long j9;
        androidx.appcompat.app.D.a aVar = this.f7233c;
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        androidx.appcompat.app.C b9 = androidx.appcompat.app.C.b();
        b9.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b9.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z9 = b9.f7229c == 1;
        long j10 = b9.f7228b;
        long j11 = b9.f7227a;
        b9.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j12 = b9.f7228b;
        if (j10 == -1 || j11 == -1) {
            j9 = currentTimeMillis + 43200000;
        } else {
            if (currentTimeMillis > j11) {
                j10 = j12;
            } else if (currentTimeMillis > j10) {
                j10 = j11;
            }
            j9 = j10 + 60000;
        }
        aVar.f7234a = z9;
        aVar.f7235b = j9;
    }

    boolean d() {
        androidx.appcompat.app.D.a aVar = this.f7233c;
        if (e()) {
            return aVar.f7234a;
        }
        android.location.Location b9 = b();
        if (b9 != null) {
            f(b9);
            return aVar.f7234a;
        }
        android.util.Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i9 = java.util.Calendar.getInstance().get(11);
        return i9 < 6 || i9 >= 22;
    }
}
