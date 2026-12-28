package com.beetalk.sdk.cache;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected android.content.SharedPreferences f13238a;

    public b() {
        a();
    }

    public void a() {
        android.content.Context b9;
        if (this.f13238a != null || (b9 = b()) == null) {
            return;
        }
        this.f13238a = b9.getSharedPreferences(e(), 0);
    }

    protected abstract android.content.Context b();

    public long c(java.lang.String str, long j9) {
        android.content.SharedPreferences sharedPreferences = this.f13238a;
        return sharedPreferences == null ? j9 : sharedPreferences.getLong(str, j9);
    }

    public java.lang.String d(java.lang.String str, java.lang.String str2) {
        android.content.SharedPreferences sharedPreferences = this.f13238a;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    protected java.lang.String e() {
        return "";
    }

    public void f(java.lang.String str, long j9) {
        android.content.SharedPreferences sharedPreferences = this.f13238a;
        if (sharedPreferences == null) {
            return;
        }
        android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putLong(str, j9);
        edit.apply();
    }

    public void g(java.lang.String str, java.lang.String str2) {
        android.content.SharedPreferences sharedPreferences = this.f13238a;
        if (sharedPreferences == null) {
            return;
        }
        android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
