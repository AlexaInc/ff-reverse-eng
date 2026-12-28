package com.beetalk.sdk.helper;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    static String f10256a = "SG";

    public static String a() {
        String country = Locale.getDefault().getCountry();
        if (country.length() > 2) {
            country = country.substring(0, 2);
        }
        return country.length() == 2 ? country.toUpperCase() : f10256a;
    }

    public static String b(Context context) {
        String c5 = E.b().c(context);
        return TextUtils.isEmpty(c5) ? a() : c5;
    }

    public static String c() {
        String language = Locale.getDefault().getLanguage();
        if (language.length() > 2) {
            language = language.substring(0, 2);
        }
        return language.length() == 2 ? language.toLowerCase() : f10256a;
    }

    public static Locale d() {
        return X.M() != null ? e(X.M()) : new Locale(c(), a());
    }

    public static Locale e(Context context) {
        return new Locale(c(), b(context));
    }

    public static String f(Locale locale) {
        String locale2 = locale.toString();
        return "in".equals(locale.getLanguage()) ? locale2.replace("in", "id") : locale2;
    }

    public static String g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase() : "";
    }
}
