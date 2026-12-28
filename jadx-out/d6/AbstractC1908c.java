package d6;

/* renamed from: d6.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1908c {

    /* renamed from: a, reason: collision with root package name */
    private static final z3.C3513e f23330a = new z3.C3513e("CommonUtils", "");

    public static java.lang.String a(android.content.Context context) {
        try {
            return java.lang.String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            f23330a.d("CommonUtils", "Exception thrown when trying to get app version ".concat(e9.toString()));
            return "";
        }
    }

    public static java.lang.String b(java.util.Locale locale) {
        if (com.google.android.gms.common.util.o.e()) {
            return locale.toLanguageTag();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(locale.getLanguage());
        if (!android.text.TextUtils.isEmpty(locale.getCountry())) {
            sb.append("-");
            sb.append(locale.getCountry());
        }
        if (!android.text.TextUtils.isEmpty(locale.getVariant())) {
            sb.append("-");
            sb.append(locale.getVariant());
        }
        return sb.toString();
    }
}
