package com.beetalk.sdk.networking;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f13431a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f13432b;

    public c(java.lang.String str, java.lang.String str2) {
        this.f13431a = android.text.TextUtils.isEmpty(str) ? "" : str;
        this.f13432b = android.text.TextUtils.isEmpty(str2) ? "" : str2;
    }

    public java.lang.String toString() {
        return "[" + this.f13431a + " -> " + this.f13432b + "]";
    }
}
