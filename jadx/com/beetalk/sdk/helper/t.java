package com.beetalk.sdk.helper;

import W.AbstractC0371j0;
import W.C0398x0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import k1.C1678a;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private static Integer f10308a;

    class a implements W.G {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10309a;

        a(View view) {
            this.f10309a = view;
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            this.f10309a.setPadding(0, 0, 0, c0398x0.f(C0398x0.o.a()).f1272d);
            return c0398x0;
        }
    }

    public static String A() {
        Context M5 = X.M();
        try {
            String str = M5.getPackageManager().getPackageInfo(M5.getPackageName(), 0).versionName;
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (PackageManager.NameNotFoundException e5) {
            C0713k.b(e5);
            return "";
        }
    }

    public static int B(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return -1;
        } catch (ActivityNotFoundException unused) {
            return 0;
        }
    }

    public static int C(Activity activity, String str, String str2) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            intent.setPackage(str);
            if (intent.resolveActivity(activity.getPackageManager()) == null) {
                return 0;
            }
            activity.startActivity(intent);
            return -1;
        } catch (Exception e5) {
            C0713k.b(e5);
            return 0;
        }
    }

    public static String D(String str) {
        return (!D2.a.f344a.c() || TextUtils.isEmpty(str)) ? str : str.replaceAll("(?<![0-9a-fA-F])([0-9a-fA-F]{64})(?![0-9a-fA-F])", "ACCESS_TOKEN_REMOVED").replaceAll("token=\\S*", "token=ACCESS_TOKEN_REMOVED ").replaceAll("client_secret=\\S*", "client_secret=CLIENT_SECRET_REMOVED ").replaceAll("app_key=\\S*", "app_key=APP_SECRET_REMOVED ").replaceAll("access_token=\\S*", "access_token=ACCESS_TOKEN_REMOVED ").replaceAll("code=\\S*", "code=SOME_CODE_REMOVED ").replaceAll("facebook_access_token=\\S*", "facebook_access_token=ACCESS_TOKEN_REMOVED ").replaceAll("msdk_token_session=\\S*", "msdk_token_session=SESSION_TOKEN_REMOVED ");
    }

    public static void a(Window window, View view) {
        if (Build.VERSION.SDK_INT < 30) {
            window.setSoftInputMode(16);
        } else {
            AbstractC0371j0.b(window, false);
            W.X.B0(view, new a(view));
        }
    }

    public static com.garena.pay.android.l b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.garena.pay.android.l c5 = com.beetalk.sdk.networking.r.c(str);
        if (c5 != com.garena.pay.android.l.ERROR_TOKEN_SESSION && c5 != com.garena.pay.android.l.GOP_ERROR_TOKEN) {
            return c5;
        }
        C0755s.W();
        return c5;
    }

    public static com.garena.pay.android.l c(JSONObject jSONObject) {
        return jSONObject == null ? com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL : b(jSONObject.optString("error"));
    }

    public static String d() {
        return g(X.M()).getString("com.garena.sdk.google_client_id", "");
    }

    public static String e(Context context) {
        return g(context).getString("com.garena.sdk.gms.games.OAUTH_CLIENT_ID");
    }

    public static int f(Context context) {
        return g(context).getInt("com.garena.sdk.applicationId", -1);
    }

    private static Bundle g(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle;
            }
        } catch (Exception e5) {
            C0713k.b(e5);
        }
        return new Bundle();
    }

    public static String h(Context context) {
        int f5 = f(context);
        if (f5 > 0) {
            return String.valueOf(f5);
        }
        C0713k.c("App ID is less than or equal to 0.", new Object[0]);
        return null;
    }

    public static String i(Context context) {
        return g(context).getString("com.garena.sdk.applicationVariant", "");
    }

    public static String j() {
        return g(X.M()).getString("com.garena.sdk.applicationKey", "");
    }

    public static Integer k(Context context) {
        Integer num = f10308a;
        if (num != null) {
            return num;
        }
        Integer valueOf = Integer.valueOf(g(context).getInt("com.garena.sdk.ApplicationSourceId", 2));
        f10308a = valueOf;
        return valueOf;
    }

    public static String l(Context context) {
        N.b(context, "context");
        return g(context).getString("com.facebook.sdk.ApplicationId");
    }

    public static int m(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            return packageManager.getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static String n(Context context) {
        return g(context).getString("com.garena.sdk.tiktok_client_key");
    }

    public static int o() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public static String p(Context context) {
        String string = g(context).getString("com.garena.sdk.twitter.key");
        return string == null ? "" : string;
    }

    public static String q(Context context) {
        String string = g(context).getString("com.garena.sdk.twitter.secret");
        return string == null ? "" : string;
    }

    public static boolean r(Context context) {
        return !TextUtils.isEmpty(g(context).getString("com.google.android.gms.games.APP_ID"));
    }

    public static boolean s() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) X.M().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static boolean t(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean u(String str, Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean v(Activity activity) {
        return X.t(activity, 1) >= 103;
    }

    public static boolean w(Activity activity) {
        return X.t(activity, 1) >= 60;
    }

    public static String x() {
        C1678a H5;
        C0755s w5 = C0755s.w();
        if (w5 != null && (H5 = w5.H()) != null) {
            String c5 = H5.c();
            if (!TextUtils.isEmpty(c5)) {
                return c5;
            }
        }
        throw new W2.b(com.garena.pay.android.l.GOP_ERROR_TOKEN);
    }

    public static String y() {
        String h5 = h(X.M());
        if (TextUtils.isEmpty(h5)) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "invalid app id");
        }
        return h5;
    }

    public static String z() {
        Context M5 = X.M();
        try {
            return String.valueOf(K.a.a(M5.getPackageManager().getPackageInfo(M5.getPackageName(), 0)));
        } catch (PackageManager.NameNotFoundException e5) {
            C0713k.b(e5);
            return "";
        }
    }
}
