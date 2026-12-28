package Q1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {
    public static java.lang.String a(java.lang.String str, java.lang.String str2) {
        return str + "." + str2;
    }

    public static int b(android.content.Context context, java.lang.String str, java.lang.String str2) {
        android.os.Bundle bundle;
        if (context != null && !android.text.TextUtils.isEmpty(str)) {
            try {
                android.content.pm.ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(new android.content.ComponentName(str, a(str, str2)), 128);
                if (activityInfo != null && (bundle = activityInfo.metaData) != null) {
                    return bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                e9.printStackTrace();
            }
        }
        return -1;
    }
}
