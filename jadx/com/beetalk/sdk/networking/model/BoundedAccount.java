package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.networking.ULongJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BoundedAccount {

    @SerializedName("user_info")
    private AccountInfo accountInfo;

    @SerializedName("create_time")
    private long createTime;

    @SerializedName("platform")
    private int platformType;

    @SerializedName("uid")
    @JsonAdapter(ULongJsonAdapter.class)
    @NotNull
    private String uid = "";
}
