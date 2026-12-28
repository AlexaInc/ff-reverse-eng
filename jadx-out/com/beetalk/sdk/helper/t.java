package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.Integer f13391a;

    class a implements W.G {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.view.View f13392a;

        a(android.view.View view) {
            this.f13392a = view;
        }

        @Override // W.G
        public W.C0706x0 a(android.view.View view, W.C0706x0 c0706x0) {
            this.f13392a.setPadding(0, 0, 0, c0706x0.f(W.C0706x0.o.a()).f2320d);
            return c0706x0;
        }
    }

    public static java.lang.String A() {
        android.content.Context M9 = com.beetalk.sdk.X.M();
        try {
            java.lang.String str = M9.getPackageManager().getPackageInfo(M9.getPackageName(), 0).versionName;
            return !android.text.TextUtils.isEmpty(str) ? str : "";
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return "";
        }
    }

    public static int B(android.content.Context context, java.lang.String str) {
        try {
            context.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(str)));
            return -1;
        } catch (android.content.ActivityNotFoundException unused) {
            return 0;
        }
    }

    public static int C(android.app.Activity activity, java.lang.String str, java.lang.String str2) {
        try {
            android.content.Intent intent = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(str2));
            intent.setPackage(str);
            if (intent.resolveActivity(activity.getPackageManager()) == null) {
                return 0;
            }
            activity.startActivity(intent);
            return -1;
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return 0;
        }
    }

    public static java.lang.String D(java.lang.String str) {
        return (!D2.a.f540a.c() || android.text.TextUtils.isEmpty(str)) ? str : str.replaceAll("(?<![0-9a-fA-F])([0-9a-fA-F]{64})(?![0-9a-fA-F])", "ACCESS_TOKEN_REMOVED").replaceAll("token=\\S*", "token=ACCESS_TOKEN_REMOVED ").replaceAll("client_secret=\\S*", "client_secret=CLIENT_SECRET_REMOVED ").replaceAll("app_key=\\S*", "app_key=APP_SECRET_REMOVED ").replaceAll("access_token=\\S*", "access_token=ACCESS_TOKEN_REMOVED ").replaceAll("code=\\S*", "code=SOME_CODE_REMOVED ").replaceAll("facebook_access_token=\\S*", "facebook_access_token=ACCESS_TOKEN_REMOVED ").replaceAll("msdk_token_session=\\S*", "msdk_token_session=SESSION_TOKEN_REMOVED ");
    }

    public static void a(android.view.Window window, android.view.View view) {
        if (android.os.Build.VERSION.SDK_INT < 30) {
            window.setSoftInputMode(16);
        } else {
            W.AbstractC0679j0.b(window, false);
            W.X.B0(view, new com.beetalk.sdk.helper.t.a(view));
        }
    }

    public static com.garena.pay.android.l b(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        com.garena.pay.android.l c9 = com.beetalk.sdk.networking.r.c(str);
        if (c9 != com.garena.pay.android.l.ERROR_TOKEN_SESSION && c9 != com.garena.pay.android.l.GOP_ERROR_TOKEN) {
            return c9;
        }
        com.beetalk.sdk.C1115s.W();
        return c9;
    }

    public static com.garena.pay.android.l c(org.json.JSONObject jSONObject) {
        return jSONObject == null ? com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL : b(jSONObject.optString("error"));
    }

    public static java.lang.String d() {
        return g(com.beetalk.sdk.X.M()).getString("com.garena.sdk.google_client_id", "");
    }

    public static java.lang.String e(android.content.Context context) {
        return g(context).getString("com.garena.sdk.gms.games.OAUTH_CLIENT_ID");
    }

    public static int f(android.content.Context context) {
        return g(context).getInt("com.garena.sdk.applicationId", -1);
    }

    private static android.os.Bundle g(android.content.Context context) {
        try {
            android.os.Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle;
            }
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
        }
        return new android.os.Bundle();
    }

    public static java.lang.String h(android.content.Context context) {
        int f9 = f(context);
        if (f9 > 0) {
            return java.lang.String.valueOf(f9);
        }
        com.beetalk.sdk.helper.C1073k.c("App ID is less than or equal to 0.", new java.lang.Object[0]);
        return null;
    }

    public static java.lang.String i(android.content.Context context) {
        return g(context).getString("com.garena.sdk.applicationVariant", "");
    }

    public static java.lang.String j() {
        return g(com.beetalk.sdk.X.M()).getString("com.garena.sdk.applicationKey", "");
    }

    public static java.lang.Integer k(android.content.Context context) {
        java.lang.Integer num = f13391a;
        if (num != null) {
            return num;
        }
        java.lang.Integer valueOf = java.lang.Integer.valueOf(g(context).getInt("com.garena.sdk.ApplicationSourceId", 2));
        f13391a = valueOf;
        return valueOf;
    }

    public static java.lang.String l(android.content.Context context) {
        com.beetalk.sdk.helper.N.b(context, "context");
        return g(context).getString("com.facebook.sdk.ApplicationId");
    }

    public static int m(android.content.Context context, java.lang.String str) {
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            return packageManager.getPackageInfo(str, 0).versionCode;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static java.lang.String n(android.content.Context context) {
        return g(context).getString("com.garena.sdk.tiktok_client_key");
    }

    public static int o() {
        return (int) (java.lang.System.currentTimeMillis() / 1000);
    }

    public static java.lang.String p(android.content.Context context) {
        java.lang.String string = g(context).getString("com.garena.sdk.twitter.key");
        return string == null ? "" : string;
    }

    public static java.lang.String q(android.content.Context context) {
        java.lang.String string = g(context).getString("com.garena.sdk.twitter.secret");
        return string == null ? "" : string;
    }

    public static boolean r(android.content.Context context) {
        return !android.text.TextUtils.isEmpty(g(context).getString("com.google.android.gms.games.APP_ID"));
    }

    public static boolean s() {
        android.net.NetworkInfo activeNetworkInfo;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) com.beetalk.sdk.X.M().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static boolean t(java.lang.String str) {
        return str == null || str.length() == 0;
    }

    public static boolean u(java.lang.String str, android.content.Context context) {
        try {
            android.content.pm.ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean v(android.app.Activity activity) {
        return com.beetalk.sdk.X.t(activity, 1) >= 103;
    }

    public static boolean w(android.app.Activity activity) {
        return com.beetalk.sdk.X.t(activity, 1) >= 60;
    }

    public static java.lang.String x() {
        k1.C2378a H9;
        com.beetalk.sdk.C1115s w9 = com.beetalk.sdk.C1115s.w();
        if (w9 != null && (H9 = w9.H()) != null) {
            java.lang.String c9 = H9.c();
            if (!android.text.TextUtils.isEmpty(c9)) {
                return c9;
            }
        }
        throw new W2.b(com.garena.pay.android.l.GOP_ERROR_TOKEN);
    }

    public static java.lang.String y() {
        java.lang.String h9 = h(com.beetalk.sdk.X.M());
        if (android.text.TextUtils.isEmpty(h9)) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "invalid app id");
        }
        return h9;
    }

    public static java.lang.String z() {
        android.content.Context M9 = com.beetalk.sdk.X.M();
        try {
            return java.lang.String.valueOf(K.a.a(M9.getPackageManager().getPackageInfo(M9.getPackageName(), 0)));
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return "";
        }
    }
}
