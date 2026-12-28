package com.garena.pay.android.helper;

import android.content.Context;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.l;
import com.google.android.gms.common.GoogleApiAvailability;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {
    private a() {
    }

    public static F2.a a(Context context) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        if (context == null) {
            context = X.M();
        }
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        return isGooglePlayServicesAvailable != 0 ? isGooglePlayServicesAvailable != 1 ? isGooglePlayServicesAvailable != 2 ? isGooglePlayServicesAvailable != 3 ? isGooglePlayServicesAvailable != 9 ? isGooglePlayServicesAvailable != 18 ? F2.a.a(l.UNKNOWN_ERROR, new Exception("Unknown error happen")) : F2.a.a(l.ERROR, new Exception("Google Service Unavailable: SERVICE_UPDATING")) : F2.a.a(l.ERROR, new Exception("Google Service Unavailable: SERVICE_INVALID")) : F2.a.a(l.ERROR, new Exception("Google Service Unavailable: SERVICE_DISABLED")) : F2.a.a(l.ERROR, new Exception("Google Service Unavailable: SERVICE_VERSION_UPDATE_REQUIRED")) : F2.a.a(l.ERROR, new Exception("Google Service Unavailable: SERVICE_MISSING")) : F2.a.i(null);
    }

    public static void b(F2.a aVar) {
        Exception e5 = aVar.e();
        if (e5 != null) {
            C0713k.a("GMS not available, message: " + e5.getMessage(), new Object[0]);
        }
    }
}
