package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BoundedAccount {

    @com.google.gson.annotations.SerializedName("user_info")
    private com.beetalk.sdk.networking.model.AccountInfo accountInfo;

    @com.google.gson.annotations.SerializedName("create_time")
    private long createTime;

    @com.google.gson.annotations.SerializedName("platform")
    private int platformType;

    @com.google.gson.annotations.SerializedName("uid")
    @com.google.gson.annotations.JsonAdapter(com.beetalk.sdk.networking.ULongJsonAdapter.class)
    @org.jetbrains.annotations.NotNull
    private java.lang.String uid = "";
}
