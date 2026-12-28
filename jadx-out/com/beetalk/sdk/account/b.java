package com.beetalk.sdk.account;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static void a(android.app.Activity activity) {
        if (android.os.Build.VERSION.SDK_INT < 30) {
            com.beetalk.sdk.helper.C1073k.c("Your device is below Android 11!", new java.lang.Object[0]);
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setClass(activity, com.beetalk.sdk.account.MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 3001);
        activity.startActivityForResult(intent, 3001);
    }

    public static void b(android.app.Activity activity) {
        if (android.os.Build.VERSION.SDK_INT < 30) {
            com.beetalk.sdk.helper.C1073k.c("Your device is below Android 11!", new java.lang.Object[0]);
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setClass(activity, com.beetalk.sdk.account.MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 2001);
        activity.startActivityForResult(intent, 2001);
    }

    public static void c(android.app.Activity activity) {
        if (android.os.Build.VERSION.SDK_INT < 30) {
            com.beetalk.sdk.helper.C1073k.c("Your device is below Android 11!", new java.lang.Object[0]);
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setClass(activity, com.beetalk.sdk.account.MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 1001);
        activity.startActivityForResult(intent, 1001);
    }

    public static void d(android.app.Activity activity) {
        if (android.os.Build.VERSION.SDK_INT < 30) {
            com.beetalk.sdk.helper.C1073k.c("Your device is below Android 11!", new java.lang.Object[0]);
            return;
        }
        android.content.Intent intent = new android.content.Intent();
        intent.setClass(activity, com.beetalk.sdk.account.MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 4001);
        activity.startActivityForResult(intent, 4001);
    }
}
