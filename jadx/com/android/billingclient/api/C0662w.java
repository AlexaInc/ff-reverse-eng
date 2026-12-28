package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.android.billingclient.api.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0662w {

    /* renamed from: a, reason: collision with root package name */
    private final String f9801a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9802b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9803c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9804d;

    /* renamed from: e, reason: collision with root package name */
    private final String f9805e;

    C0662w(String str) {
        this.f9801a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f9802b = jSONObject.optString("productId");
        String optString = jSONObject.optString("type");
        this.f9803c = optString;
        this.f9804d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f9805e = jSONObject.optString("serializedDocid");
    }

    public String a() {
        return this.f9802b;
    }

    public int b() {
        return this.f9804d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0662w) {
            return TextUtils.equals(this.f9801a, ((C0662w) obj).f9801a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9801a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f9802b + "', productType='" + this.f9803c + "', statusCode=" + this.f9804d + "}";
    }
}
