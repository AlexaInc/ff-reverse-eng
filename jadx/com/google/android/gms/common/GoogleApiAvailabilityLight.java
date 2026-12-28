package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleApiAvailabilityLight {

    @NonNull
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @NonNull
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    static final String TRACKING_SOURCE_DIALOG = "d";
    static final String TRACKING_SOURCE_NOTIFICATION = "n";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = AbstractC0820j.f12944a;
    private static final GoogleApiAvailabilityLight zza = new GoogleApiAvailabilityLight();

    GoogleApiAvailabilityLight() {
    }

    @NonNull
    public static GoogleApiAvailabilityLight getInstance() {
        return zza;
    }

    public void cancelAvailabilityErrorNotifications(@NonNull Context context) {
        AbstractC0820j.a(context);
    }

    public int getApkVersion(@NonNull Context context) {
        return AbstractC0820j.c(context);
    }

    public int getClientVersion(Context context) {
        return AbstractC0820j.d(context);
    }

    @Deprecated
    public Intent getErrorResolutionIntent(int i5) {
        return getErrorResolutionIntent(null, i5, null);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, int i5, int i6) {
        return getErrorResolutionPendingIntent(context, i5, i6, null);
    }

    public String getErrorString(int i5) {
        return AbstractC0820j.e(i5);
    }

    public int isGooglePlayServicesAvailable(Context context) {
        return isGooglePlayServicesAvailable(context, GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public boolean isPlayServicesPossiblyUpdating(@NonNull Context context, int i5) {
        return AbstractC0820j.i(context, i5);
    }

    public boolean isPlayStorePossiblyUpdating(@NonNull Context context, int i5) {
        return AbstractC0820j.j(context, i5);
    }

    public boolean isUninstalledAppPossiblyUpdating(@NonNull Context context, @NonNull String str) {
        return AbstractC0820j.n(context, str);
    }

    public boolean isUserResolvableError(int i5) {
        return AbstractC0820j.l(i5);
    }

    public void verifyGooglePlayServicesIsAvailable(@NonNull Context context, int i5) throws C0813h, C0812g {
        AbstractC0820j.b(context, i5);
    }

    public Intent getErrorResolutionIntent(Context context, int i5, String str) {
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && com.google.android.gms.common.util.i.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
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
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String sb2 = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage(GOOGLE_PLAY_STORE_PACKAGE);
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent getErrorResolutionPendingIntent(@NonNull Context context, int i5, int i6, String str) {
        Intent errorResolutionIntent = getErrorResolutionIntent(context, i5, str);
        if (errorResolutionIntent == null) {
            return null;
        }
        return androidx.core.app.x.b(context, i6, errorResolutionIntent, 134217728, false);
    }

    public int isGooglePlayServicesAvailable(Context context, int i5) {
        int h5 = AbstractC0820j.h(context, i5);
        if (AbstractC0820j.i(context, h5)) {
            return 18;
        }
        return h5;
    }
}
