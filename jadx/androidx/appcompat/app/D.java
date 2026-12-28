package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class D {

    /* renamed from: d, reason: collision with root package name */
    private static D f4287d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f4288a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f4289b;

    /* renamed from: c, reason: collision with root package name */
    private final a f4290c = new a();

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f4291a;

        /* renamed from: b, reason: collision with root package name */
        long f4292b;

        a() {
        }
    }

    D(Context context, LocationManager locationManager) {
        this.f4288a = context;
        this.f4289b = locationManager;
    }

    static D a(Context context) {
        if (f4287d == null) {
            Context applicationContext = context.getApplicationContext();
            f4287d = new D(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f4287d;
    }

    private Location b() {
        Location c5 = androidx.core.content.g.b(this.f4288a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location c6 = androidx.core.content.g.b(this.f4288a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (c6 == null || c5 == null) ? c6 != null ? c6 : c5 : c6.getTime() > c5.getTime() ? c6 : c5;
    }

    private Location c(String str) {
        try {
            if (this.f4289b.isProviderEnabled(str)) {
                return this.f4289b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e5) {
            Log.d("TwilightManager", "Failed to get last known location", e5);
            return null;
        }
    }

    private boolean e() {
        return this.f4290c.f4292b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j5;
        a aVar = this.f4290c;
        long currentTimeMillis = System.currentTimeMillis();
        C b5 = C.b();
        b5.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b5.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z5 = b5.f4286c == 1;
        long j6 = b5.f4285b;
        long j7 = b5.f4284a;
        b5.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j8 = b5.f4285b;
        if (j6 == -1 || j7 == -1) {
            j5 = currentTimeMillis + 43200000;
        } else {
            if (currentTimeMillis > j7) {
                j6 = j8;
            } else if (currentTimeMillis > j6) {
                j6 = j7;
            }
            j5 = j6 + 60000;
        }
        aVar.f4291a = z5;
        aVar.f4292b = j5;
    }

    boolean d() {
        a aVar = this.f4290c;
        if (e()) {
            return aVar.f4291a;
        }
        Location b5 = b();
        if (b5 != null) {
            f(b5);
            return aVar.f4291a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i5 = Calendar.getInstance().get(11);
        return i5 < 6 || i5 >= 22;
    }
}
