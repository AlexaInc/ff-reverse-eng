package com.beetalk.sdk.networking;

import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f10348a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10349b;

    public c(String str, String str2) {
        this.f10348a = TextUtils.isEmpty(str) ? "" : str;
        this.f10349b = TextUtils.isEmpty(str2) ? "" : str2;
    }

    public String toString() {
        return "[" + this.f10348a + " -> " + this.f10349b + "]";
    }
}
