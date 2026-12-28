package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1864d {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicInteger f22406a = new java.util.concurrent.atomic.AtomicInteger((int) android.os.SystemClock.elapsedRealtime());

    /* renamed from: com.google.firebase.messaging.d$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.core.app.q.e f22407a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.String f22408b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22409c;

        a(androidx.core.app.q.e eVar, java.lang.String str, int i9) {
            this.f22407a = eVar;
            this.f22408b = str;
            this.f22409c = i9;
        }
    }

    private static android.app.PendingIntent a(android.content.Context context, com.google.firebase.messaging.N n9, java.lang.String str, android.content.pm.PackageManager packageManager) {
        android.content.Intent f9 = f(str, n9, packageManager);
        if (f9 == null) {
            return null;
        }
        f9.addFlags(67108864);
        f9.putExtras(n9.y());
        if (q(n9)) {
            f9.putExtra("gcm.n.analytics_data", n9.x());
        }
        return android.app.PendingIntent.getActivity(context, g(), f9, l(1073741824));
    }

    private static android.app.PendingIntent b(android.content.Context context, android.content.Context context2, com.google.firebase.messaging.N n9) {
        if (q(n9)) {
            return c(context, context2, new android.content.Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(n9.x()));
        }
        return null;
    }

    private static android.app.PendingIntent c(android.content.Context context, android.content.Context context2, android.content.Intent intent) {
        return android.app.PendingIntent.getBroadcast(context, g(), new android.content.Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), l(1073741824));
    }

    public static com.google.firebase.messaging.AbstractC1864d.a d(android.content.Context context, android.content.Context context2, com.google.firebase.messaging.N n9, java.lang.String str, android.os.Bundle bundle) {
        java.lang.String packageName = context2.getPackageName();
        android.content.res.Resources resources = context2.getResources();
        android.content.pm.PackageManager packageManager = context2.getPackageManager();
        androidx.core.app.q.e eVar = new androidx.core.app.q.e(context2, str);
        java.lang.String n10 = n9.n(resources, packageName, "gcm.n.title");
        if (!android.text.TextUtils.isEmpty(n10)) {
            eVar.j(n10);
        }
        java.lang.String n11 = n9.n(resources, packageName, "gcm.n.body");
        if (!android.text.TextUtils.isEmpty(n11)) {
            eVar.i(n11);
            eVar.w(new androidx.core.app.q.c().h(n11));
        }
        eVar.t(m(packageManager, resources, packageName, n9.p("gcm.n.icon"), bundle));
        android.net.Uri n12 = n(packageName, n9, resources);
        if (n12 != null) {
            eVar.u(n12);
        }
        eVar.h(a(context, n9, packageName, packageManager));
        android.app.PendingIntent b9 = b(context, context2, n9);
        if (b9 != null) {
            eVar.l(b9);
        }
        java.lang.Integer h9 = h(context2, n9.p("gcm.n.color"), bundle);
        if (h9 != null) {
            eVar.g(h9.intValue());
        }
        eVar.e(!n9.a("gcm.n.sticky"));
        eVar.p(n9.a("gcm.n.local_only"));
        java.lang.String p9 = n9.p("gcm.n.ticker");
        if (p9 != null) {
            eVar.x(p9);
        }
        java.lang.Integer m9 = n9.m();
        if (m9 != null) {
            eVar.r(m9.intValue());
        }
        java.lang.Integer r9 = n9.r();
        if (r9 != null) {
            eVar.z(r9.intValue());
        }
        java.lang.Integer l9 = n9.l();
        if (l9 != null) {
            eVar.q(l9.intValue());
        }
        java.lang.Long j9 = n9.j("gcm.n.event_time");
        if (j9 != null) {
            eVar.s(true);
            eVar.A(j9.longValue());
        }
        long[] q9 = n9.q();
        if (q9 != null) {
            eVar.y(q9);
        }
        int[] e9 = n9.e();
        if (e9 != null) {
            eVar.o(e9[0], e9[1], e9[2]);
        }
        eVar.k(i(n9));
        return new com.google.firebase.messaging.AbstractC1864d.a(eVar, o(n9), 0);
    }

    static com.google.firebase.messaging.AbstractC1864d.a e(android.content.Context context, com.google.firebase.messaging.N n9) {
        android.os.Bundle j9 = j(context.getPackageManager(), context.getPackageName());
        return d(context, context, n9, k(context, n9.k(), j9), j9);
    }

    private static android.content.Intent f(java.lang.String str, com.google.firebase.messaging.N n9, android.content.pm.PackageManager packageManager) {
        java.lang.String p9 = n9.p("gcm.n.click_action");
        if (!android.text.TextUtils.isEmpty(p9)) {
            android.content.Intent intent = new android.content.Intent(p9);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        android.net.Uri f9 = n9.f();
        if (f9 != null) {
            android.content.Intent intent2 = new android.content.Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(f9);
            return intent2;
        }
        android.content.Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            android.util.Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int g() {
        return f22406a.incrementAndGet();
    }

    private static java.lang.Integer h(android.content.Context context, java.lang.String str, android.os.Bundle bundle) {
        if (!android.text.TextUtils.isEmpty(str)) {
            try {
                return java.lang.Integer.valueOf(android.graphics.Color.parseColor(str));
            } catch (java.lang.IllegalArgumentException unused) {
                android.util.Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i9 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i9 == 0) {
            return null;
        }
        try {
            return java.lang.Integer.valueOf(androidx.core.content.b.d(context, i9));
        } catch (android.content.res.Resources.NotFoundException unused2) {
            android.util.Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int i(com.google.firebase.messaging.N n9) {
        boolean a9 = n9.a("gcm.n.default_sound");
        ?? r02 = a9;
        if (n9.a("gcm.n.default_vibrate_timings")) {
            r02 = (a9 ? 1 : 0) | 2;
        }
        return n9.a("gcm.n.default_light_settings") ? r02 | 4 : r02;
    }

    private static android.os.Bundle j(android.content.pm.PackageManager packageManager, java.lang.String str) {
        try {
            android.content.pm.ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                android.os.Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + e9);
        }
        return android.os.Bundle.EMPTY;
    }

    public static java.lang.String k(android.content.Context context, java.lang.String str, android.os.Bundle bundle) {
        java.lang.Object systemService;
        android.app.NotificationChannel notificationChannel;
        java.lang.String string;
        android.app.NotificationChannel notificationChannel2;
        android.app.NotificationChannel notificationChannel3;
        if (android.os.Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            systemService = context.getSystemService((java.lang.Class<java.lang.Object>) android.app.NotificationManager.class);
            android.app.NotificationManager notificationManager = (android.app.NotificationManager) systemService;
            if (!android.text.TextUtils.isEmpty(str)) {
                notificationChannel3 = notificationManager.getNotificationChannel(str);
                if (notificationChannel3 != null) {
                    return str;
                }
                android.util.Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            java.lang.String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (android.text.TextUtils.isEmpty(string2)) {
                android.util.Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                notificationChannel2 = notificationManager.getNotificationChannel(string2);
                if (notificationChannel2 != null) {
                    return string2;
                }
                android.util.Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            notificationChannel = notificationManager.getNotificationChannel("fcm_fallback_notification_channel");
            if (notificationChannel == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    android.util.Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(com.dts.freefireth.AbstractC1139q.a("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int l(int i9) {
        return android.os.Build.VERSION.SDK_INT >= 23 ? i9 | 67108864 : i9;
    }

    private static int m(android.content.pm.PackageManager packageManager, android.content.res.Resources resources, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        if (!android.text.TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && p(resources, identifier2)) {
                return identifier2;
            }
            android.util.Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i9 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i9 == 0 || !p(resources, i9)) {
            try {
                i9 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + e9);
            }
        }
        return (i9 == 0 || !p(resources, i9)) ? android.R.drawable.sym_def_app_icon : i9;
    }

    private static android.net.Uri n(java.lang.String str, com.google.firebase.messaging.N n9, android.content.res.Resources resources) {
        java.lang.String o9 = n9.o();
        if (android.text.TextUtils.isEmpty(o9)) {
            return null;
        }
        if ("default".equals(o9) || resources.getIdentifier(o9, "raw", str) == 0) {
            return android.media.RingtoneManager.getDefaultUri(2);
        }
        return android.net.Uri.parse("android.resource://" + str + "/raw/" + o9);
    }

    private static java.lang.String o(com.google.firebase.messaging.N n9) {
        java.lang.String p9 = n9.p("gcm.n.tag");
        if (!android.text.TextUtils.isEmpty(p9)) {
            return p9;
        }
        return "FCM-Notification:" + android.os.SystemClock.uptimeMillis();
    }

    private static boolean p(android.content.res.Resources resources, int i9) {
        if (android.os.Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!com.google.firebase.messaging.AbstractC1863c.a(resources.getDrawable(i9, null))) {
                return true;
            }
            android.util.Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i9);
            return false;
        } catch (android.content.res.Resources.NotFoundException unused) {
            android.util.Log.e("FirebaseMessaging", "Couldn't find resource " + i9 + ", treating it as an invalid icon");
            return false;
        }
    }

    static boolean q(com.google.firebase.messaging.N n9) {
        return n9.a("google.c.a.e");
    }
}
