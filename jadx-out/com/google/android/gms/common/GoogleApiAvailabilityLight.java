package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GoogleApiAvailabilityLight {

    @androidx.annotation.NonNull
    public static final java.lang.String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @androidx.annotation.NonNull
    public static final java.lang.String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    static final java.lang.String TRACKING_SOURCE_DIALOG = "d";
    static final java.lang.String TRACKING_SOURCE_NOTIFICATION = "n";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = com.google.android.gms.common.AbstractC1180j.f16027a;
    private static final com.google.android.gms.common.GoogleApiAvailabilityLight zza = new com.google.android.gms.common.GoogleApiAvailabilityLight();

    GoogleApiAvailabilityLight() {
    }

    @androidx.annotation.NonNull
    public static com.google.android.gms.common.GoogleApiAvailabilityLight getInstance() {
        return zza;
    }

    public void cancelAvailabilityErrorNotifications(@androidx.annotation.NonNull android.content.Context context) {
        com.google.android.gms.common.AbstractC1180j.a(context);
    }

    public int getApkVersion(@androidx.annotation.NonNull android.content.Context context) {
        return com.google.android.gms.common.AbstractC1180j.c(context);
    }

    public int getClientVersion(android.content.Context context) {
        return com.google.android.gms.common.AbstractC1180j.d(context);
    }

    @java.lang.Deprecated
    public android.content.Intent getErrorResolutionIntent(int i9) {
        return getErrorResolutionIntent(null, i9, null);
    }

    public android.app.PendingIntent getErrorResolutionPendingIntent(android.content.Context context, int i9, int i10) {
        return getErrorResolutionPendingIntent(context, i9, i10, null);
    }

    public java.lang.String getErrorString(int i9) {
        return com.google.android.gms.common.AbstractC1180j.e(i9);
    }

    public int isGooglePlayServicesAvailable(android.content.Context context) {
        return isGooglePlayServicesAvailable(context, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public boolean isPlayServicesPossiblyUpdating(@androidx.annotation.NonNull android.content.Context context, int i9) {
        return com.google.android.gms.common.AbstractC1180j.i(context, i9);
    }

    public boolean isPlayStorePossiblyUpdating(@androidx.annotation.NonNull android.content.Context context, int i9) {
        return com.google.android.gms.common.AbstractC1180j.j(context, i9);
    }

    public boolean isUninstalledAppPossiblyUpdating(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull java.lang.String str) {
        return com.google.android.gms.common.AbstractC1180j.n(context, str);
    }

    public boolean isUserResolvableError(int i9) {
        return com.google.android.gms.common.AbstractC1180j.l(i9);
    }

    public void verifyGooglePlayServicesIsAvailable(@androidx.annotation.NonNull android.content.Context context, int i9) throws com.google.android.gms.common.C1173h, com.google.android.gms.common.C1172g {
        com.google.android.gms.common.AbstractC1180j.b(context, i9);
    }

    public android.content.Intent getErrorResolutionIntent(android.content.Context context, int i9, java.lang.String str) {
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3) {
                return null;
            }
            android.net.Uri fromParts = android.net.Uri.fromParts("package", "com.google.android.gms", null);
            android.content.Intent intent = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && com.google.android.gms.common.util.i.d(context)) {
            android.content.Intent intent2 = new android.content.Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("gcore_");
        sb.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        sb.append("-");
        if (!android.text.TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(I3.e.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            }
        }
        java.lang.String sb2 = sb.toString();
        android.content.Intent intent3 = new android.content.Intent("android.intent.action.VIEW");
        android.net.Uri.Builder appendQueryParameter = android.net.Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!android.text.TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage(GOOGLE_PLAY_STORE_PACKAGE);
        intent3.addFlags(524288);
        return intent3;
    }

    public android.app.PendingIntent getErrorResolutionPendingIntent(@androidx.annotation.NonNull android.content.Context context, int i9, int i10, java.lang.String str) {
        android.content.Intent errorResolutionIntent = getErrorResolutionIntent(context, i9, str);
        if (errorResolutionIntent == null) {
            return null;
        }
        return androidx.core.app.x.b(context, i10, errorResolutionIntent, 134217728, false);
    }

    public int isGooglePlayServicesAvailable(android.content.Context context, int i9) {
        int h9 = com.google.android.gms.common.AbstractC1180j.h(context, i9);
        if (com.google.android.gms.common.AbstractC1180j.i(context, h9)) {
            return 18;
        }
        return h9;
    }
}
