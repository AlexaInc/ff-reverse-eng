package com.beetalk.sdk.account;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import com.beetalk.sdk.helper.C0713k;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {

    @Target({ElementType.FIELD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static void a(Activity activity) {
        if (Build.VERSION.SDK_INT < 30) {
            C0713k.c("Your device is below Android 11!", new Object[0]);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(activity, MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 3001);
        activity.startActivityForResult(intent, 3001);
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT < 30) {
            C0713k.c("Your device is below Android 11!", new Object[0]);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(activity, MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 2001);
        activity.startActivityForResult(intent, 2001);
    }

    public static void c(Activity activity) {
        if (Build.VERSION.SDK_INT < 30) {
            C0713k.c("Your device is below Android 11!", new Object[0]);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(activity, MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 1001);
        activity.startActivityForResult(intent, 1001);
    }

    public static void d(Activity activity) {
        if (Build.VERSION.SDK_INT < 30) {
            C0713k.c("Your device is below Android 11!", new Object[0]);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(activity, MigrateGuestActivity.class);
        intent.putExtra("RequestCode", 4001);
        activity.startActivityForResult(intent, 4001);
    }
}
