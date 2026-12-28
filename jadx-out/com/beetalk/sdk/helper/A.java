package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    static java.lang.String f13339a = "SG";

    public static java.lang.String a() {
        java.lang.String country = java.util.Locale.getDefault().getCountry();
        if (country.length() > 2) {
            country = country.substring(0, 2);
        }
        return country.length() == 2 ? country.toUpperCase() : f13339a;
    }

    public static java.lang.String b(android.content.Context context) {
        java.lang.String c9 = com.beetalk.sdk.helper.E.b().c(context);
        return android.text.TextUtils.isEmpty(c9) ? a() : c9;
    }

    public static java.lang.String c() {
        java.lang.String language = java.util.Locale.getDefault().getLanguage();
        if (language.length() > 2) {
            language = language.substring(0, 2);
        }
        return language.length() == 2 ? language.toLowerCase() : f13339a;
    }

    public static java.util.Locale d() {
        return com.beetalk.sdk.X.M() != null ? e(com.beetalk.sdk.X.M()) : new java.util.Locale(c(), a());
    }

    public static java.util.Locale e(android.content.Context context) {
        return new java.util.Locale(c(), b(context));
    }

    public static java.lang.String f(java.util.Locale locale) {
        java.lang.String locale2 = locale.toString();
        return "in".equals(locale.getLanguage()) ? locale2.replace("in", "id") : locale2;
    }

    public static java.lang.String g(android.content.Context context) {
        android.telephony.TelephonyManager telephonyManager = (android.telephony.TelephonyManager) context.getApplicationContext().getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase() : "";
    }
}
