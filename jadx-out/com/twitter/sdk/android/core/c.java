package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c implements com.twitter.sdk.android.core.g {

    /* renamed from: a, reason: collision with root package name */
    private int f22749a;

    public c(int i9) {
        this.f22749a = i9;
    }

    @Override // com.twitter.sdk.android.core.g
    public void a(java.lang.String str, java.lang.String str2) {
        f(str, str2, null);
    }

    @Override // com.twitter.sdk.android.core.g
    public void b(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (e(str, 6)) {
            android.util.Log.e(str, str2, th);
        }
    }

    @Override // com.twitter.sdk.android.core.g
    public void c(java.lang.String str, java.lang.String str2) {
        d(str, str2, null);
    }

    public void d(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (e(str, 3)) {
            android.util.Log.d(str, str2, th);
        }
    }

    public boolean e(java.lang.String str, int i9) {
        return this.f22749a <= i9;
    }

    public void f(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (e(str, 5)) {
            android.util.Log.w(str, str2, th);
        }
    }

    public c() {
        this.f22749a = 4;
    }
}
