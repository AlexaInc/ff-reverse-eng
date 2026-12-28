package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected SharedPreferences f10155a;

    public b() {
        a();
    }

    public void a() {
        Context b5;
        if (this.f10155a != null || (b5 = b()) == null) {
            return;
        }
        this.f10155a = b5.getSharedPreferences(e(), 0);
    }

    protected abstract Context b();

    public long c(String str, long j5) {
        SharedPreferences sharedPreferences = this.f10155a;
        return sharedPreferences == null ? j5 : sharedPreferences.getLong(str, j5);
    }

    public String d(String str, String str2) {
        SharedPreferences sharedPreferences = this.f10155a;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    protected String e() {
        return "";
    }

    public void f(String str, long j5) {
        SharedPreferences sharedPreferences = this.f10155a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putLong(str, j5);
        edit.apply();
    }

    public void g(String str, String str2) {
        SharedPreferences sharedPreferences = this.f10155a;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
