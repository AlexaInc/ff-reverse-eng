package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class o {
    public static android.content.Intent a(android.app.Activity activity) {
        android.content.Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        java.lang.String c9 = c(activity);
        if (c9 == null) {
            return null;
        }
        android.content.ComponentName componentName = new android.content.ComponentName(activity, c9);
        try {
            return d(activity, componentName) == null ? android.content.Intent.makeMainActivity(componentName) : new android.content.Intent().setComponent(componentName);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            android.util.Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + c9 + "' in manifest");
            return null;
        }
    }

    public static android.content.Intent b(android.content.Context context, android.content.ComponentName componentName) {
        java.lang.String d9 = d(context, componentName);
        if (d9 == null) {
            return null;
        }
        android.content.ComponentName componentName2 = new android.content.ComponentName(componentName.getPackageName(), d9);
        return d(context, componentName2) == null ? android.content.Intent.makeMainActivity(componentName2) : new android.content.Intent().setComponent(componentName2);
    }

    public static java.lang.String c(android.app.Activity activity) {
        try {
            return d(activity, activity.getComponentName());
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public static java.lang.String d(android.content.Context context, android.content.ComponentName componentName) {
        java.lang.String string;
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        int i9 = android.os.Build.VERSION.SDK_INT;
        android.content.pm.ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i9 >= 29 ? 269222528 : i9 >= 24 ? 787072 : 640);
        java.lang.String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        android.os.Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static void e(android.app.Activity activity, android.content.Intent intent) {
        activity.navigateUpTo(intent);
    }

    public static boolean f(android.app.Activity activity, android.content.Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
