package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class M {
    static void A(java.lang.String str, android.os.Bundle bundle) {
        try {
            com.google.firebase.FirebaseApp.getInstance();
            if (bundle == null) {
                bundle = new android.os.Bundle();
            }
            android.os.Bundle bundle2 = new android.os.Bundle();
            java.lang.String d9 = d(bundle);
            if (d9 != null) {
                bundle2.putString("_nmid", d9);
            }
            java.lang.String e9 = e(bundle);
            if (e9 != null) {
                bundle2.putString("_nmn", e9);
            }
            java.lang.String i9 = i(bundle);
            if (!android.text.TextUtils.isEmpty(i9)) {
                bundle2.putString("label", i9);
            }
            java.lang.String g9 = g(bundle);
            if (!android.text.TextUtils.isEmpty(g9)) {
                bundle2.putString("message_channel", g9);
            }
            java.lang.String r9 = r(bundle);
            if (r9 != null) {
                bundle2.putString("_nt", r9);
            }
            java.lang.String l9 = l(bundle);
            if (l9 != null) {
                try {
                    bundle2.putInt("_nmt", java.lang.Integer.parseInt(l9));
                } catch (java.lang.NumberFormatException e10) {
                    android.util.Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            java.lang.String t9 = t(bundle);
            if (t9 != null) {
                try {
                    bundle2.putInt("_ndt", java.lang.Integer.parseInt(t9));
                } catch (java.lang.NumberFormatException e11) {
                    android.util.Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            java.lang.String n9 = n(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", n9);
            }
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            o5.InterfaceC3044a interfaceC3044a = (o5.InterfaceC3044a) com.google.firebase.FirebaseApp.getInstance().get(o5.InterfaceC3044a.class);
            if (interfaceC3044a != null) {
                interfaceC3044a.b("fcm", str, bundle2);
            } else {
                android.util.Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (java.lang.IllegalStateException unused) {
            android.util.Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    static void B(boolean z9) {
        com.google.firebase.FirebaseApp.getInstance().getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", z9).apply();
    }

    private static void C(android.os.Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
                android.util.Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                return;
            }
            return;
        }
        o5.InterfaceC3044a interfaceC3044a = (o5.InterfaceC3044a) com.google.firebase.FirebaseApp.getInstance().get(o5.InterfaceC3044a.class);
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
        }
        if (interfaceC3044a == null) {
            android.util.Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
            return;
        }
        java.lang.String string = bundle.getString("google.c.a.c_id");
        interfaceC3044a.c("fcm", "_ln", string);
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("source", "Firebase");
        bundle2.putString("medium", "notification");
        bundle2.putString("campaign", string);
        interfaceC3044a.b("fcm", "_cmp", bundle2);
    }

    public static boolean D(android.content.Intent intent) {
        if (intent == null || u(intent)) {
            return false;
        }
        return a();
    }

    public static boolean E(android.content.Intent intent) {
        if (intent == null || u(intent)) {
            return false;
        }
        return F(intent.getExtras());
    }

    public static boolean F(android.os.Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    static boolean a() {
        android.content.pm.ApplicationInfo applicationInfo;
        android.os.Bundle bundle;
        try {
            com.google.firebase.FirebaseApp.getInstance();
            android.content.Context applicationContext = com.google.firebase.FirebaseApp.getInstance().getApplicationContext();
            android.content.SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                android.content.pm.PackageManager packageManager = applicationContext.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (java.lang.IllegalStateException unused2) {
            android.util.Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    static Q5.a b(Q5.a.b bVar, android.content.Intent intent) {
        if (intent == null) {
            return null;
        }
        android.os.Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = android.os.Bundle.EMPTY;
        }
        Q5.a.C0065a j9 = Q5.a.p().n(s(extras)).e(bVar).f(f(extras)).i(o()).l(Q5.a.d.ANDROID).h(m(extras)).j(k(extras));
        java.lang.String h9 = h(extras);
        if (h9 != null) {
            j9.g(h9);
        }
        java.lang.String r9 = r(extras);
        if (r9 != null) {
            j9.m(r9);
        }
        java.lang.String c9 = c(extras);
        if (c9 != null) {
            j9.c(c9);
        }
        java.lang.String i9 = i(extras);
        if (i9 != null) {
            j9.b(i9);
        }
        java.lang.String e9 = e(extras);
        if (e9 != null) {
            j9.d(e9);
        }
        long q9 = q(extras);
        if (q9 > 0) {
            j9.k(q9);
        }
        return j9.a();
    }

    static java.lang.String c(android.os.Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    static java.lang.String d(android.os.Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    static java.lang.String e(android.os.Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    static java.lang.String f(android.os.Bundle bundle) {
        java.lang.String string = bundle.getString("google.to");
        if (!android.text.TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (java.lang.String) com.google.android.gms.tasks.AbstractC1789c.a(com.google.firebase.installations.c.q(com.google.firebase.FirebaseApp.getInstance()).getId());
        } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    static java.lang.String g(android.os.Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    static java.lang.String h(android.os.Bundle bundle) {
        java.lang.String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    static java.lang.String i(android.os.Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    private static int j(java.lang.String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    static int k(android.os.Bundle bundle) {
        int p9 = p(bundle);
        if (p9 == 2) {
            return 5;
        }
        return p9 == 1 ? 10 : 0;
    }

    static java.lang.String l(android.os.Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    static Q5.a.c m(android.os.Bundle bundle) {
        return (bundle == null || !com.google.firebase.messaging.N.t(bundle)) ? Q5.a.c.DATA_MESSAGE : Q5.a.c.DISPLAY_NOTIFICATION;
    }

    static java.lang.String n(android.os.Bundle bundle) {
        return (bundle == null || !com.google.firebase.messaging.N.t(bundle)) ? "data" : "display";
    }

    static java.lang.String o() {
        return com.google.firebase.FirebaseApp.getInstance().getApplicationContext().getPackageName();
    }

    static int p(android.os.Bundle bundle) {
        java.lang.String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return j(string);
    }

    static long q(android.os.Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return java.lang.Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (java.lang.NumberFormatException e9) {
                android.util.Log.w("FirebaseMessaging", "error parsing project number", e9);
            }
        }
        com.google.firebase.FirebaseApp firebaseApp = com.google.firebase.FirebaseApp.getInstance();
        java.lang.String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            try {
                return java.lang.Long.parseLong(gcmSenderId);
            } catch (java.lang.NumberFormatException e10) {
                android.util.Log.w("FirebaseMessaging", "error parsing sender ID", e10);
            }
        }
        java.lang.String applicationId = firebaseApp.getOptions().getApplicationId();
        if (applicationId.startsWith("1:")) {
            java.lang.String[] split = applicationId.split(":");
            if (split.length < 2) {
                return 0L;
            }
            java.lang.String str = split[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return java.lang.Long.parseLong(str);
            } catch (java.lang.NumberFormatException e11) {
                android.util.Log.w("FirebaseMessaging", "error parsing app ID", e11);
            }
        } else {
            try {
                return java.lang.Long.parseLong(applicationId);
            } catch (java.lang.NumberFormatException e12) {
                android.util.Log.w("FirebaseMessaging", "error parsing app ID", e12);
            }
        }
        return 0L;
    }

    static java.lang.String r(android.os.Bundle bundle) {
        java.lang.String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    static int s(android.os.Bundle bundle) {
        java.lang.Object obj = bundle.get("google.ttl");
        if (obj instanceof java.lang.Integer) {
            return ((java.lang.Integer) obj).intValue();
        }
        if (!(obj instanceof java.lang.String)) {
            return 0;
        }
        try {
            return java.lang.Integer.parseInt((java.lang.String) obj);
        } catch (java.lang.NumberFormatException unused) {
            android.util.Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    static java.lang.String t(android.os.Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    private static boolean u(android.content.Intent intent) {
        return com.google.firebase.messaging.FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction());
    }

    public static void v(android.content.Intent intent) {
        A("_nd", intent.getExtras());
    }

    public static void w(android.content.Intent intent) {
        A("_nf", intent.getExtras());
    }

    public static void x(android.os.Bundle bundle) {
        C(bundle);
        A("_no", bundle);
    }

    public static void y(android.content.Intent intent) {
        if (E(intent)) {
            A("_nr", intent.getExtras());
        }
        if (D(intent)) {
            z(Q5.a.b.MESSAGE_DELIVERED, intent, com.google.firebase.messaging.FirebaseMessaging.getTransportFactory());
        }
    }

    private static void z(Q5.a.b bVar, android.content.Intent intent, com.google.android.datatransport.TransportFactory transportFactory) {
        if (transportFactory == null) {
            android.util.Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        Q5.a b9 = b(bVar, intent);
        if (b9 == null) {
            return;
        }
        try {
            transportFactory.a("FCM_CLIENT_EVENT_LOGGING", Q5.b.class, Z2.c.b("proto"), new Z2.h() { // from class: com.google.firebase.messaging.L
                @Override // Z2.h
                public final java.lang.Object apply(java.lang.Object obj) {
                    return ((Q5.b) obj).c();
                }
            }).a(Z2.d.g(Q5.b.b().b(b9).a(), Z2.g.b(java.lang.Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e9);
        }
    }
}
