package com.facebook;

import R1.v;
import S1.F;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2215b;
import n2.C2235w;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f11419a = new m();

    /* renamed from: b, reason: collision with root package name */
    private static final String f11420b = m.class.getName();

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f11421c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f11422d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    private static final a f11423e = new a(true, "com.facebook.sdk.AutoInitEnabled");

    /* renamed from: f, reason: collision with root package name */
    private static final a f11424f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* renamed from: g, reason: collision with root package name */
    private static final a f11425g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* renamed from: h, reason: collision with root package name */
    private static final a f11426h = new a(false, "auto_event_setup_enabled");

    /* renamed from: i, reason: collision with root package name */
    private static final a f11427i = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* renamed from: j, reason: collision with root package name */
    private static SharedPreferences f11428j;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f11429a;

        /* renamed from: b, reason: collision with root package name */
        private String f11430b;

        /* renamed from: c, reason: collision with root package name */
        private Boolean f11431c;

        /* renamed from: d, reason: collision with root package name */
        private long f11432d;

        public a(boolean z5, String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            this.f11429a = z5;
            this.f11430b = str;
        }

        public final boolean a() {
            return this.f11429a;
        }

        public final String b() {
            return this.f11430b;
        }

        public final long c() {
            return this.f11432d;
        }

        public final Boolean d() {
            return this.f11431c;
        }

        public final boolean e() {
            Boolean bool = this.f11431c;
            return bool != null ? bool.booleanValue() : this.f11429a;
        }

        public final void f(long j5) {
            this.f11432d = j5;
        }

        public final void g(Boolean bool) {
            this.f11431c = bool;
        }
    }

    private m() {
    }

    public static final boolean b() {
        f11419a.h();
        return f11425g.e();
    }

    public static final boolean c() {
        f11419a.h();
        return f11423e.e();
    }

    public static final boolean d() {
        f11419a.h();
        return f11424f.e();
    }

    public static final boolean e() {
        f11419a.h();
        return f11426h.e();
    }

    private final void f() {
        a aVar = f11426h;
        n(aVar);
        final long currentTimeMillis = System.currentTimeMillis();
        if (aVar.d() == null || currentTimeMillis - aVar.c() >= 604800000) {
            aVar.g(null);
            aVar.f(0L);
            if (f11422d.compareAndSet(false, true)) {
                e.t().execute(new Runnable() { // from class: R1.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.m.g(currentTimeMillis);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(long j5) {
        C2235w o5;
        if (f11425g.e() && (o5 = C2200A.o(e.m(), false)) != null && o5.b()) {
            C2215b e5 = C2215b.f22468f.e(e.l());
            String h5 = (e5 == null || e5.h() == null) ? null : e5.h();
            if (h5 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("advertiser_id", h5);
                bundle.putString("fields", "auto_event_setup_enabled");
                GraphRequest x5 = GraphRequest.f11045n.x(null, "app", null);
                x5.H(bundle);
                JSONObject c5 = x5.k().c();
                if (c5 != null) {
                    a aVar = f11426h;
                    aVar.g(Boolean.valueOf(c5.optBoolean("auto_event_setup_enabled", false)));
                    aVar.f(j5);
                    f11419a.r(aVar);
                }
            }
        }
        f11422d.set(false);
    }

    private final void h() {
        if (e.F() && f11421c.compareAndSet(false, true)) {
            SharedPreferences sharedPreferences = e.l().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            f11428j = sharedPreferences;
            i(f11424f, f11425g, f11423e);
            f();
            m();
            l();
        }
    }

    private final void i(a... aVarArr) {
        for (a aVar : aVarArr) {
            if (aVar == f11426h) {
                f();
            } else if (aVar.d() == null) {
                n(aVar);
                if (aVar.d() == null) {
                    j(aVar);
                }
            } else {
                r(aVar);
            }
        }
    }

    private final void j(a aVar) {
        q();
        try {
            Context l5 = e.l();
            ApplicationInfo applicationInfo = l5.getPackageManager().getApplicationInfo(l5.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.containsKey(aVar.b())) {
                return;
            }
            aVar.g(Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b(), aVar.a())));
        } catch (PackageManager.NameNotFoundException e5) {
            W.j0(f11420b, e5);
        }
    }

    public static final void k() {
        try {
            Context l5 = e.l();
            ApplicationInfo applicationInfo = l5.getPackageManager().getApplicationInfo(l5.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            F f5 = new F(l5);
            Bundle bundle2 = new Bundle();
            if (!W.V()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                Log.w(f11420b, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            f5.d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void l() {
        int i5;
        int i6;
        ApplicationInfo applicationInfo;
        if (f11421c.get() && e.F()) {
            Context l5 = e.l();
            int i7 = (f11423e.e() ? 1 : 0) | ((f11424f.e() ? 1 : 0) << 1) | ((f11425g.e() ? 1 : 0) << 2) | ((f11427i.e() ? 1 : 0) << 3);
            SharedPreferences sharedPreferences = f11428j;
            SharedPreferences sharedPreferences2 = null;
            if (sharedPreferences == null) {
                Intrinsics.q("userSettingPref");
                sharedPreferences = null;
            }
            int i8 = 0;
            int i9 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
            if (i9 != i7) {
                SharedPreferences sharedPreferences3 = f11428j;
                if (sharedPreferences3 == null) {
                    Intrinsics.q("userSettingPref");
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i7).apply();
                try {
                    applicationInfo = l5.getPackageManager().getApplicationInfo(l5.getPackageName(), 128);
                    Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                } catch (PackageManager.NameNotFoundException unused) {
                    i5 = 0;
                }
                if (applicationInfo.metaData == null) {
                    i6 = 0;
                    F f5 = new F(l5);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i8);
                    bundle.putInt("initial", i6);
                    bundle.putInt("previous", i9);
                    bundle.putInt("current", i7);
                    f5.b(bundle);
                }
                String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                boolean[] zArr = {true, true, true, true};
                i6 = 0;
                i5 = 0;
                while (i8 < 4) {
                    try {
                        i5 |= (applicationInfo.metaData.containsKey(strArr[i8]) ? 1 : 0) << i8;
                        i6 |= (applicationInfo.metaData.getBoolean(strArr[i8], zArr[i8]) ? 1 : 0) << i8;
                        i8++;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i8 = i6;
                        i6 = i8;
                        i8 = i5;
                        F f52 = new F(l5);
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("usage", i8);
                        bundle2.putInt("initial", i6);
                        bundle2.putInt("previous", i9);
                        bundle2.putInt("current", i7);
                        f52.b(bundle2);
                    }
                }
                i8 = i5;
                F f522 = new F(l5);
                Bundle bundle22 = new Bundle();
                bundle22.putInt("usage", i8);
                bundle22.putInt("initial", i6);
                bundle22.putInt("previous", i9);
                bundle22.putInt("current", i7);
                f522.b(bundle22);
            }
        }
    }

    private final void m() {
        try {
            Context l5 = e.l();
            ApplicationInfo applicationInfo = l5.getPackageManager().getApplicationInfo(l5.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled")) {
                    Log.w(f11420b, "Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (!applicationInfo.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w(f11420b, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (b()) {
                    return;
                }
                Log.w(f11420b, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void n(a aVar) {
        String str = "";
        q();
        try {
            SharedPreferences sharedPreferences = f11428j;
            if (sharedPreferences == null) {
                Intrinsics.q("userSettingPref");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString(aVar.b(), "");
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                aVar.g(Boolean.valueOf(jSONObject.getBoolean("value")));
                aVar.f(jSONObject.getLong("last_timestamp"));
            }
        } catch (JSONException e5) {
            W.j0(f11420b, e5);
        }
    }

    public static final void o(boolean z5) {
        a aVar = f11425g;
        aVar.g(Boolean.valueOf(z5));
        aVar.f(System.currentTimeMillis());
        if (f11421c.get()) {
            f11419a.r(aVar);
        } else {
            f11419a.h();
        }
    }

    public static final void p(boolean z5) {
        a aVar = f11424f;
        aVar.g(Boolean.valueOf(z5));
        aVar.f(System.currentTimeMillis());
        if (f11421c.get()) {
            f11419a.r(aVar);
        } else {
            f11419a.h();
        }
    }

    private final void q() {
        if (!f11421c.get()) {
            throw new v("The UserSettingManager has not been initialized successfully");
        }
    }

    private final void r(a aVar) {
        q();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", aVar.d());
            jSONObject.put("last_timestamp", aVar.c());
            SharedPreferences sharedPreferences = f11428j;
            if (sharedPreferences == null) {
                Intrinsics.q("userSettingPref");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString(aVar.b(), jSONObject.toString()).apply();
            l();
        } catch (Exception e5) {
            W.j0(f11420b, e5);
        }
    }
}
