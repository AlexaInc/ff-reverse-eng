package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.networking.ULongJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RecallToken {

    @SerializedName("platform")
    private int platform = 0;

    @SerializedName("access_token")
    private String accessToken = "";

    @SerializedName("create_time")
    private long createTime = 0;

    @SerializedName("expiry_time")
    private long expiryTime = 0;

    @SerializedName("uid")
    @JsonAdapter(ULongJsonAdapter.class)
    private String uid = "";

    @SerializedName("open_id")
    private String openId = "";

    @SerializedName("scope")
    private long scopes = -1;

    @SerializedName("main_active_platform")
    private int primaryPlatform = 0;

    @SerializedName("login_platform")
    private int loginPlatform = 0;

    public String a() {
        return this.accessToken;
    }

    public long b() {
        return this.expiryTime;
    }

    public int c() {
        return this.loginPlatform;
    }

    public String d() {
        return this.openId;
    }

    public int e() {
        return this.platform;
    }

    public int f() {
        return this.primaryPlatform;
    }

    public void g(int i5) {
        this.loginPlatform = i5;
    }
}
