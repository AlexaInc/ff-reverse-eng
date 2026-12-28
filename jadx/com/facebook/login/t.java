package com.facebook.login;

import S1.F;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.login.LoginClient;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11380d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final ScheduledExecutorService f11381e = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    private final String f11382a;

    /* renamed from: b, reason: collision with root package name */
    private final F f11383b;

    /* renamed from: c, reason: collision with root package name */
    private String f11384c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }

        private a() {
        }
    }

    public t(Context context, String str) {
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "applicationId");
        this.f11382a = str;
        this.f11383b = new F(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f11384c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void g(String str) {
        final Bundle b5 = f11380d.b(str);
        f11381e.schedule(new Runnable() { // from class: com.facebook.login.s
            @Override // java.lang.Runnable
            public final void run() {
                t.h(t.this, b5);
            }
        }, 5L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(t tVar, Bundle bundle) {
        Intrinsics.checkNotNullParameter(tVar, "this$0");
        Intrinsics.checkNotNullParameter(bundle, "$bundle");
        tVar.f11383b.g("fb_mobile_login_heartbeat", bundle);
    }

    public static /* synthetic */ void k(t tVar, String str, String str2, String str3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            str3 = "";
        }
        tVar.j(str, str2, str3);
    }

    public final String b() {
        return this.f11382a;
    }

    public final void c(String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        Bundle b5 = f11380d.b(str);
        if (str3 != null) {
            b5.putString("2_result", str3);
        }
        if (str4 != null) {
            b5.putString("5_error_message", str4);
        }
        if (str5 != null) {
            b5.putString("4_error_code", str5);
        }
        if (map != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((String) entry.getKey()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            b5.putString("6_extras", new JSONObject(linkedHashMap).toString());
        }
        b5.putString("3_method", str2);
        this.f11383b.g(str6, b5);
    }

    public final void d(String str, String str2, String str3) {
        Bundle b5 = f11380d.b(str);
        b5.putString("3_method", str2);
        this.f11383b.g(str3, b5);
    }

    public final void e(String str, String str2, String str3) {
        Bundle b5 = f11380d.b(str);
        b5.putString("3_method", str2);
        this.f11383b.g(str3, b5);
    }

    public final void f(String str, Map map, LoginClient.Result.a aVar, Map map2, Exception exc, String str2) {
        Intrinsics.checkNotNullParameter(map, "loggingExtras");
        Bundle b5 = f11380d.b(str);
        if (aVar != null) {
            b5.putString("2_result", aVar.b());
        }
        if ((exc != null ? exc.getMessage() : null) != null) {
            b5.putString("5_error_message", exc.getMessage());
        }
        JSONObject jSONObject = map.isEmpty() ? null : new JSONObject(map);
        if (map2 != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                for (Map.Entry entry : map2.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    if (str3 != null) {
                        jSONObject.put(str3, str4);
                    }
                }
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null) {
            b5.putString("6_extras", jSONObject.toString());
        }
        this.f11383b.g(str2, b5);
        if (aVar == LoginClient.Result.a.f11286b) {
            g(str);
        }
    }

    public final void i(LoginClient.Request request, String str) {
        Intrinsics.checkNotNullParameter(request, "pendingLoginRequest");
        Bundle b5 = f11380d.b(request.i());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("login_behavior", request.v().toString());
            jSONObject.put("request_code", LoginClient.f11245v.b());
            jSONObject.put("permissions", TextUtils.join(",", request.B()));
            jSONObject.put("default_audience", request.p().toString());
            jSONObject.put("isReauthorize", request.H());
            String str2 = this.f11384c;
            if (str2 != null) {
                jSONObject.put("facebookVersion", str2);
            }
            if (request.w() != null) {
                jSONObject.put("target_app", request.w().toString());
            }
            b5.putString("6_extras", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f11383b.g(str, b5);
    }

    public final void j(String str, String str2, String str3) {
        Bundle b5 = f11380d.b("");
        b5.putString("2_result", LoginClient.Result.a.f11288d.b());
        b5.putString("5_error_message", str2);
        b5.putString("3_method", str3);
        this.f11383b.g(str, b5);
    }
}
