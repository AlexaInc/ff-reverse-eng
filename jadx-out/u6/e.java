package u6;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.pm.PackageInfo f30995a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30996b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f30997c;

    e(android.content.Context context, java.lang.String str) {
        this.f30995a = a(context);
        this.f30996b = str;
    }

    private static android.content.pm.PackageInfo a(android.content.Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            throw null;
        }
    }

    public java.lang.String b() {
        java.lang.String str = this.f30997c;
        if (str != null) {
            return str;
        }
        android.content.pm.PackageInfo packageInfo = this.f30995a;
        java.lang.String str2 = packageInfo == null ? "UNK" : packageInfo.packageName;
        java.lang.String str3 = packageInfo != null ? packageInfo.versionName : "UNK";
        java.util.Locale locale = java.util.Locale.getDefault();
        java.lang.String str4 = str2 + "/" + str3 + " ChannelSDK/" + this.f30996b + " (Linux; U; Android " + android.os.Build.VERSION.RELEASE + "; " + locale.getLanguage() + "-" + locale.getCountry() + "; " + android.os.Build.MODEL + " Build/" + android.os.Build.ID + ")";
        this.f30997c = str4;
        return str4;
    }
}
