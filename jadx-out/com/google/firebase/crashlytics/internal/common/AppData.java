package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class AppData {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f21954a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f21955b;

    /* renamed from: c, reason: collision with root package name */
    public final java.util.List f21956c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.String f21957d;

    /* renamed from: e, reason: collision with root package name */
    public final java.lang.String f21958e;

    /* renamed from: f, reason: collision with root package name */
    public final java.lang.String f21959f;

    /* renamed from: g, reason: collision with root package name */
    public final java.lang.String f21960g;

    /* renamed from: h, reason: collision with root package name */
    public final s5.e f21961h;

    public AppData(java.lang.String str, java.lang.String str2, java.util.List list, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, s5.e eVar) {
        this.f21954a = str;
        this.f21955b = str2;
        this.f21956c = list;
        this.f21957d = str3;
        this.f21958e = str4;
        this.f21959f = str5;
        this.f21960g = str6;
        this.f21961h = eVar;
    }

    public static com.google.firebase.crashlytics.internal.common.AppData a(android.content.Context context, com.google.firebase.crashlytics.internal.common.IdManager idManager, java.lang.String str, java.lang.String str2, java.util.List list, s5.e eVar) {
        java.lang.String packageName = context.getPackageName();
        java.lang.String g9 = idManager.g();
        android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        java.lang.String b9 = b(packageInfo);
        java.lang.String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new com.google.firebase.crashlytics.internal.common.AppData(str, str2, list, g9, packageName, b9, str3, eVar);
    }

    private static java.lang.String b(android.content.pm.PackageInfo packageInfo) {
        long longVersionCode;
        if (android.os.Build.VERSION.SDK_INT < 28) {
            return java.lang.Integer.toString(packageInfo.versionCode);
        }
        longVersionCode = packageInfo.getLongVersionCode();
        return java.lang.Long.toString(longVersionCode);
    }
}
