package com.google.android.gms.common;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.common.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0820j {

    /* renamed from: a, reason: collision with root package name */
    public static final int f12944a = 12451000;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f12946c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f12947d;

    /* renamed from: b, reason: collision with root package name */
    static final AtomicBoolean f12945b = new AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f12948e = new AtomicBoolean();

    public static void a(Context context) {
        if (f12945b.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (SecurityException e5) {
            Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e5);
        }
    }

    public static void b(Context context, int i5) {
        int isGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, i5);
        if (isGooglePlayServicesAvailable != 0) {
            Intent errorResolutionIntent = GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(context, isGooglePlayServicesAvailable, "e");
            StringBuilder sb = new StringBuilder(String.valueOf(isGooglePlayServicesAvailable).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(isGooglePlayServicesAvailable);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (errorResolutionIntent != null) {
                throw new C0813h(isGooglePlayServicesAvailable, "Google Play Services not available", errorResolutionIntent);
            }
            throw new C0812g(isGooglePlayServicesAvailable);
        }
    }

    public static int c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public static int d(Context context) {
        AbstractC2546k.p(true);
        return com.google.android.gms.common.util.d.a(context, context.getPackageName());
    }

    public static String e(int i5) {
        return ConnectionResult.O2(i5);
    }

    public static Resources f(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean g(Context context) {
        try {
            if (!f12947d) {
                try {
                    PackageInfo e5 = I3.e.a(context).e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                    C0823m.a(context);
                    if (e5 == null || C0823m.d(e5, false) || !C0823m.d(e5, true)) {
                        f12946c = false;
                    } else {
                        f12946c = true;
                    }
                    f12947d = true;
                } catch (PackageManager.NameNotFoundException e6) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e6);
                    f12947d = true;
                }
            }
            return f12946c || !com.google.android.gms.common.util.i.b();
        } catch (Throwable th) {
            f12947d = true;
            throw th;
        }
    }

    public static int h(Context context, int i5) {
        PackageInfo packageInfo;
        try {
            context.getResources().getString(AbstractC0824n.f12973a);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f12948e.get()) {
            int a5 = z3.D.a(context);
            if (a5 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (a5 != f12944a) {
                throw new GooglePlayServicesIncorrectManifestValueException(a5);
            }
        }
        boolean z5 = (com.google.android.gms.common.util.i.d(context) || com.google.android.gms.common.util.i.g(context)) ? false : true;
        AbstractC2546k.a(i5 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z5) {
            try {
                packageInfo = packageManager.getPackageInfo(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
            C0823m.a(context);
            if (C0823m.d(packageInfo2, true)) {
                if (z5) {
                    AbstractC2546k.l(packageInfo);
                    if (!C0823m.d(packageInfo, true)) {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                    }
                }
                if (!z5 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                    if (com.google.android.gms.common.util.u.a(packageInfo2.versionCode) >= com.google.android.gms.common.util.u.a(i5)) {
                        ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException e5) {
                                Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e5);
                                return 1;
                            }
                        }
                        return !applicationInfo.enabled ? 3 : 0;
                    }
                    int i6 = packageInfo2.versionCode;
                    StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i5).length() + 11 + String.valueOf(i6).length());
                    sb.append("Google Play services out of date for ");
                    sb.append(packageName);
                    sb.append(".  Requires ");
                    sb.append(i5);
                    sb.append(" but found ");
                    sb.append(i6);
                    Log.w("GooglePlayServicesUtil", sb.toString());
                    return 2;
                }
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
            } else {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            }
            return 9;
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
            return 1;
        }
    }

    public static boolean i(Context context, int i5) {
        if (i5 == 18) {
            return true;
        }
        if (i5 == 1) {
            return n(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean j(Context context, int i5) {
        if (i5 == 9) {
            return n(context, GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
        }
        return false;
    }

    public static boolean k(Context context) {
        Object systemService = context.getSystemService("user");
        AbstractC2546k.l(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    public static boolean l(int i5) {
        return i5 == 1 || i5 == 2 || i5 == 3 || i5 == 9;
    }

    public static boolean m(Context context, int i5, String str) {
        return com.google.android.gms.common.util.s.b(context, i5, str);
    }

    static boolean n(Context context, String str) {
        ApplicationInfo applicationInfo;
        boolean equals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        return equals ? applicationInfo.enabled : applicationInfo.enabled && !k(context);
    }
}
