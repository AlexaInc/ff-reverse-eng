package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0171a f11083d = new C0171a(null);

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11084a;

    /* renamed from: b, reason: collision with root package name */
    private final b f11085b;

    /* renamed from: c, reason: collision with root package name */
    private i f11086c;

    /* renamed from: com.facebook.a$a, reason: collision with other inner class name */
    public static final class C0171a {
        public /* synthetic */ C0171a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0171a() {
        }
    }

    public static final class b {
        public final i a() {
            return new i(e.l(), null, 2, null);
        }
    }

    public a(SharedPreferences sharedPreferences, b bVar) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(bVar, "tokenCachingStrategyFactory");
        this.f11084a = sharedPreferences;
        this.f11085b = bVar;
    }

    private final AccessToken b() {
        String string = this.f11084a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return AccessToken.f10947l.b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final AccessToken c() {
        Bundle c5 = d().c();
        if (c5 == null || !i.f11170c.g(c5)) {
            return null;
        }
        return AccessToken.f10947l.c(c5);
    }

    private final i d() {
        if (this.f11086c == null) {
            synchronized (this) {
                try {
                    if (this.f11086c == null) {
                        this.f11086c = this.f11085b.a();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        i iVar = this.f11086c;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalStateException("Required value was null.");
    }

    private final boolean e() {
        return this.f11084a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    private final boolean h() {
        return e.G();
    }

    public final void a() {
        this.f11084a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h()) {
            d().a();
        }
    }

    public final AccessToken f() {
        if (e()) {
            return b();
        }
        if (!h()) {
            return null;
        }
        AccessToken c5 = c();
        if (c5 != null) {
            g(c5);
            d().a();
        }
        return c5;
    }

    public final void g(AccessToken accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        try {
            this.f11084a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.E().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a() {
        /*
            r3 = this;
            android.content.Context r0 = com.facebook.e.l()
            java.lang.String r1 = "com.facebook.AccessTokenManager.SharedPreferences"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r1 = "getSharedPreferences(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.facebook.a$b r1 = new com.facebook.a$b
            r1.<init>()
            r3.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.a.<init>():void");
    }
}
