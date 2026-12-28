package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static android.content.Context f14654a;

    /* renamed from: b, reason: collision with root package name */
    private static android.app.Activity f14655b;

    public static java.lang.Boolean a(java.lang.Object obj) {
        try {
            return (java.lang.Boolean) com.gamesafe.ano.j.a("android.app.ActivityThread$ActivityClientRecord", obj, "paused");
        } catch (java.lang.Exception unused) {
            return java.lang.Boolean.TRUE;
        }
    }

    public static android.content.Context b() {
        if (f14654a == null) {
            try {
                f14654a = (android.content.Context) com.gamesafe.ano.j.a("android.app.ActivityThread", com.gamesafe.ano.j.a("android.app.ActivityThread", "currentActivityThread", new java.lang.Class[0], new java.lang.Object[0]), "mInitialApplication");
            } catch (java.lang.Exception unused) {
                f14654a = null;
            }
        }
        return f14654a;
    }

    public static android.app.Activity c() {
        try {
            return (android.app.Activity) com.gamesafe.ano.j.a("com.unity3d.player.UnityPlayer", "currentActivity");
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public static android.app.Activity d() {
        android.app.Activity activity = f14655b;
        if (activity != null) {
            return activity;
        }
        android.app.Activity c9 = c();
        return c9 == null ? e() : c9;
    }

    private static android.app.Activity e() {
        try {
            android.app.Activity activity = null;
            for (java.lang.Object obj : ((java.util.Collection) com.gamesafe.ano.j.a("java.util.Map", "values", com.gamesafe.ano.j.a("android.app.ActivityThread", com.gamesafe.ano.j.a("android.app.ActivityThread", "currentActivityThread", new java.lang.Class[0], new java.lang.Object[0]), "mActivities"), new java.lang.Class[0], new java.lang.Object[0])).toArray()) {
                if (obj != null) {
                    java.lang.Object a9 = com.gamesafe.ano.j.a("android.app.ActivityThread$ActivityClientRecord", obj, "activity");
                    java.lang.Boolean a10 = a(obj);
                    if (a9 != null && (activity == null || !a10.booleanValue())) {
                        activity = (android.app.Activity) a9;
                    }
                }
            }
            return activity;
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public static void a() {
        com.gamesafe.ano.b.a("jar_ver:7.7.50(2020/11/10)-jar-version");
    }

    public static void a(int i9, java.lang.Object obj) {
        if (i9 == 1) {
            f14655b = (android.app.Activity) obj;
        } else if (i9 == 2) {
            f14654a = (android.content.Context) obj;
        }
    }
}
