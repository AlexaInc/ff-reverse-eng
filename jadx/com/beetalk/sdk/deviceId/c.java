package com.beetalk.sdk.deviceId;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.D;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f10217a = new c();

    private c() {
    }

    private final String r(Context context, String str) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r(context, "ad_aaid");
    }

    public final String b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r(context, "android_id");
    }

    public final String c() {
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str, "RELEASE");
        return str;
    }

    public final int d() {
        return Build.VERSION.SDK_INT;
    }

    public final String e() {
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str, "MANUFACTURER");
        return str;
    }

    public final long f() {
        return Build.TIME;
    }

    public final String g() {
        String str = Build.DISPLAY;
        Intrinsics.checkNotNullExpressionValue(str, "DISPLAY");
        return str;
    }

    public final String h() {
        String str = Build.ID;
        Intrinsics.checkNotNullExpressionValue(str, "ID");
        return str;
    }

    public final String i() {
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
        return j.L(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String j() {
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        return str;
    }

    public final String k() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        return str;
    }

    public final String l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r(context, "gcbooster_uuid");
    }

    public final String m() {
        String str = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(str, "HARDWARE");
        return str;
    }

    public final String n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (D.f10265a.a(context)) {
            try {
                Object systemService = context.getSystemService("phone");
                TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                String a5 = telephonyManager != null ? T.b.a(telephonyManager) : null;
                return a5 == null ? "" : a5;
            } catch (SecurityException unused) {
            }
        }
        return "";
    }

    public final String o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return r(context, "key_mqs_uuid");
    }

    public final String p() {
        String str = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(str, "PRODUCT");
        return str;
    }

    public final String q() {
        Context M5 = X.M();
        Intrinsics.checkNotNullExpressionValue(M5, "getApplicationContext(...)");
        SharedPreferences a5 = com.beetalk.sdk.exts.e.a(M5, "com.garena.msdk");
        String string = a5.getString("uuid", "");
        if (string != null && string.length() != 0) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        SharedPreferences.Editor edit = a5.edit();
        edit.putString("uuid", uuid);
        edit.apply();
        return uuid;
    }

    public final String s() {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return "";
        }
        str = Build.SOC_MANUFACTURER;
        Intrinsics.c(str);
        return str;
    }

    public final String t() {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return "";
        }
        str = Build.SOC_MODEL;
        Intrinsics.c(str);
        return str;
    }
}
