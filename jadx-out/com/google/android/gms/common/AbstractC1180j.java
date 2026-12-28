package com.google.android.gms.common;

/* renamed from: com.google.android.gms.common.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1180j {

    /* renamed from: a, reason: collision with root package name */
    public static final int f16027a = 12451000;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f16029c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f16030d;

    /* renamed from: b, reason: collision with root package name */
    static final java.util.concurrent.atomic.AtomicBoolean f16028b = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f16031e = new java.util.concurrent.atomic.AtomicBoolean();

    public static void a(android.content.Context context) {
        if (f16028b.getAndSet(true)) {
            return;
        }
        try {
            android.app.NotificationManager notificationManager = (android.app.NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (java.lang.SecurityException e9) {
            android.util.Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e9);
        }
    }

    public static void b(android.content.Context context, int i9) {
        int isGooglePlayServicesAvailable = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, i9);
        if (isGooglePlayServicesAvailable != 0) {
            android.content.Intent errorResolutionIntent = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(context, isGooglePlayServicesAvailable, "e");
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(isGooglePlayServicesAvailable).length() + 46);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(isGooglePlayServicesAvailable);
            android.util.Log.e("GooglePlayServicesUtil", sb.toString());
            if (errorResolutionIntent != null) {
                throw new com.google.android.gms.common.C1173h(isGooglePlayServicesAvailable, "Google Play Services not available", errorResolutionIntent);
            }
            throw new com.google.android.gms.common.C1172g(isGooglePlayServicesAvailable);
        }
    }

    public static int c(android.content.Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            android.util.Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public static int d(android.content.Context context) {
        z3.AbstractC3519k.p(true);
        return com.google.android.gms.common.util.d.a(context, context.getPackageName());
    }

    public static java.lang.String e(int i9) {
        return com.google.android.gms.common.ConnectionResult.O2(i9);
    }

    public static android.content.res.Resources f(android.content.Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean g(android.content.Context context) {
        try {
            if (!f16030d) {
                try {
                    android.content.pm.PackageInfo e9 = I3.e.a(context).e("com.google.android.gms", android.os.Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                    com.google.android.gms.common.C1183m.a(context);
                    if (e9 == null || com.google.android.gms.common.C1183m.d(e9, false) || !com.google.android.gms.common.C1183m.d(e9, true)) {
                        f16029c = false;
                    } else {
                        f16029c = true;
                    }
                    f16030d = true;
                } catch (android.content.pm.PackageManager.NameNotFoundException e10) {
                    android.util.Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e10);
                    f16030d = true;
                }
            }
            return f16029c || !com.google.android.gms.common.util.i.b();
        } catch (java.lang.Throwable th) {
            f16030d = true;
            throw th;
        }
    }

    public static int h(android.content.Context context, int i9) {
        android.content.pm.PackageInfo packageInfo;
        try {
            context.getResources().getString(com.google.android.gms.common.AbstractC1184n.f16056a);
        } catch (java.lang.Throwable unused) {
            android.util.Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f16031e.get()) {
            int a9 = z3.D.a(context);
            if (a9 == 0) {
                throw new com.google.android.gms.common.GooglePlayServicesMissingManifestValueException();
            }
            if (a9 != f16027a) {
                throw new com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException(a9);
            }
        }
        boolean z9 = (com.google.android.gms.common.util.i.d(context) || com.google.android.gms.common.util.i.g(context)) ? false : true;
        z3.AbstractC3519k.a(i9 >= 0);
        java.lang.String packageName = context.getPackageName();
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (z9) {
            try {
                packageInfo = packageManager.getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, android.os.Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
            } catch (android.content.pm.PackageManager.NameNotFoundException unused2) {
                android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            android.content.pm.PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", android.os.Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
            com.google.android.gms.common.C1183m.a(context);
            if (com.google.android.gms.common.C1183m.d(packageInfo2, true)) {
                if (z9) {
                    z3.AbstractC3519k.l(packageInfo);
                    if (!com.google.android.gms.common.C1183m.d(packageInfo, true)) {
                        android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                    }
                }
                if (!z9 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                    if (com.google.android.gms.common.util.u.a(packageInfo2.versionCode) >= com.google.android.gms.common.util.u.a(i9)) {
                        android.content.pm.ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                                android.util.Log.wtf("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e9);
                                return 1;
                            }
                        }
                        return !applicationInfo.enabled ? 3 : 0;
                    }
                    int i10 = packageInfo2.versionCode;
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(packageName).length() + 49 + java.lang.String.valueOf(i9).length() + 11 + java.lang.String.valueOf(i10).length());
                    sb.append("Google Play services out of date for ");
                    sb.append(packageName);
                    sb.append(".  Requires ");
                    sb.append(i9);
                    sb.append(" but found ");
                    sb.append(i10);
                    android.util.Log.w("GooglePlayServicesUtil", sb.toString());
                    return 2;
                }
                android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
            } else {
                android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            }
            return 9;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused3) {
            android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
            return 1;
        }
    }

    public static boolean i(android.content.Context context, int i9) {
        if (i9 == 18) {
            return true;
        }
        if (i9 == 1) {
            return n(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean j(android.content.Context context, int i9) {
        if (i9 == 9) {
            return n(context, com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
        }
        return false;
    }

    public static boolean k(android.content.Context context) {
        java.lang.Object systemService = context.getSystemService("user");
        z3.AbstractC3519k.l(systemService);
        android.os.Bundle applicationRestrictions = ((android.os.UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    public static boolean l(int i9) {
        return i9 == 1 || i9 == 2 || i9 == 3 || i9 == 9;
    }

    public static boolean m(android.content.Context context, int i9, java.lang.String str) {
        return com.google.android.gms.common.util.s.b(context, i9, str);
    }

    static boolean n(android.content.Context context, java.lang.String str) {
        android.content.pm.ApplicationInfo applicationInfo;
        boolean equals = str.equals("com.google.android.gms");
        try {
            java.util.Iterator<android.content.pm.PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.Exception unused) {
        }
        return equals ? applicationInfo.enabled : applicationInfo.enabled && !k(context);
    }
}
