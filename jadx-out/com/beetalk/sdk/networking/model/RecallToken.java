package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RecallToken {

    @com.google.gson.annotations.SerializedName("platform")
    private int platform = 0;

    @com.google.gson.annotations.SerializedName("access_token")
    private java.lang.String accessToken = "";

    @com.google.gson.annotations.SerializedName("create_time")
    private long createTime = 0;

    @com.google.gson.annotations.SerializedName("expiry_time")
    private long expiryTime = 0;

    @com.google.gson.annotations.SerializedName("uid")
    @com.google.gson.annotations.JsonAdapter(com.beetalk.sdk.networking.ULongJsonAdapter.class)
    private java.lang.String uid = "";

    @com.google.gson.annotations.SerializedName("open_id")
    private java.lang.String openId = "";

    @com.google.gson.annotations.SerializedName("scope")
    private long scopes = -1;

    @com.google.gson.annotations.SerializedName("main_active_platform")
    private int primaryPlatform = 0;

    @com.google.gson.annotations.SerializedName("login_platform")
    private int loginPlatform = 0;

    public java.lang.String a() {
        return this.accessToken;
    }

    public long b() {
        return this.expiryTime;
    }

    public int c() {
        return this.loginPlatform;
    }

    public java.lang.String d() {
        return this.openId;
    }

    public int e() {
        return this.platform;
    }

    public int f() {
        return this.primaryPlatform;
    }

    public void g(int i9) {
        this.loginPlatform = i9;
    }
}
