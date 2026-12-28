package com.gamesafe.ano;

import android.app.Activity;
import android.content.Context;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Context f11571a;

    /* renamed from: b, reason: collision with root package name */
    private static Activity f11572b;

    public static Boolean a(Object obj) {
        try {
            return (Boolean) j.a("android.app.ActivityThread$ActivityClientRecord", obj, "paused");
        } catch (Exception unused) {
            return Boolean.TRUE;
        }
    }

    public static Context b() {
        if (f11571a == null) {
            try {
                f11571a = (Context) j.a("android.app.ActivityThread", j.a("android.app.ActivityThread", "currentActivityThread", new Class[0], new Object[0]), "mInitialApplication");
            } catch (Exception unused) {
                f11571a = null;
            }
        }
        return f11571a;
    }

    public static Activity c() {
        try {
            return (Activity) j.a("com.unity3d.player.UnityPlayer", "currentActivity");
        } catch (Exception unused) {
            return null;
        }
    }

    public static Activity d() {
        Activity activity = f11572b;
        if (activity != null) {
            return activity;
        }
        Activity c5 = c();
        return c5 == null ? e() : c5;
    }

    private static Activity e() {
        try {
            Activity activity = null;
            for (Object obj : ((Collection) j.a("java.util.Map", "values", j.a("android.app.ActivityThread", j.a("android.app.ActivityThread", "currentActivityThread", new Class[0], new Object[0]), "mActivities"), new Class[0], new Object[0])).toArray()) {
                if (obj != null) {
                    Object a5 = j.a("android.app.ActivityThread$ActivityClientRecord", obj, "activity");
                    Boolean a6 = a(obj);
                    if (a5 != null && (activity == null || !a6.booleanValue())) {
                        activity = (Activity) a5;
                    }
                }
            }
            return activity;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a() {
        b.a("jar_ver:7.7.50(2020/11/10)-jar-version");
    }

    public static void a(int i5, Object obj) {
        if (i5 == 1) {
            f11572b = (Activity) obj;
        } else if (i5 == 2) {
            f11571a = (Context) obj;
        }
    }
}
