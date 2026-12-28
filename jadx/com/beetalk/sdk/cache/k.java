package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.beetalk.sdk.X;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k extends l implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10182a;

    /* renamed from: b, reason: collision with root package name */
    private String f10183b;

    public k(Context context) {
        this(context, null);
    }

    public static k q() {
        return new k(X.M());
    }

    public static k r() {
        return new k(X.M(), "com.garena.msdk.bind_token");
    }

    public static k s() {
        return new k(X.M(), "com.garena.msdk.app_platform_bind_token");
    }

    public static k t() {
        return new k(X.M(), "com.garena.msdk.account_security_verifier_token");
    }

    private String u(Object obj) {
        return obj instanceof String ? (String) obj : "";
    }

    @Override // com.beetalk.sdk.cache.l
    public Map i() {
        HashMap hashMap = new HashMap();
        for (String str : this.f10182a.getAll().keySet()) {
            hashMap.put(str, this.f10182a.getString(str, ""));
        }
        return hashMap;
    }

    @Override // com.beetalk.sdk.cache.l
    public void m(String str) {
        SharedPreferences.Editor edit = this.f10182a.edit();
        edit.remove(str);
        edit.apply();
    }

    @Override // com.beetalk.sdk.cache.l
    public void o(Map map) {
        SharedPreferences.Editor edit = this.f10182a.edit();
        for (String str : map.keySet()) {
            edit.putString(str, u(map.get(str)));
        }
        edit.apply();
    }

    public void p() {
        SharedPreferences.Editor edit = this.f10182a.edit();
        edit.clear();
        edit.apply();
    }

    public k(Context context, String str) {
        this.f10183b = str;
        if (TextUtils.isEmpty(str)) {
            this.f10183b = "com.garena.msdk.token_cache";
        }
        Context applicationContext = context.getApplicationContext();
        this.f10182a = (applicationContext != null ? applicationContext : context).getSharedPreferences(this.f10183b, 0);
    }
}
