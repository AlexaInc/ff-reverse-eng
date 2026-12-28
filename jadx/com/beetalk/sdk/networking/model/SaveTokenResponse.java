package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.networking.ResultCodeAdapter;
import com.beetalk.sdk.networking.s;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SaveTokenResponse extends BaseResponse {

    @SerializedName("result")
    @JsonAdapter(ResultCodeAdapter.class)
    private s result;

    public s c() {
        return this.result;
    }

    public boolean d() {
        return this.result != s.SUCCESS;
    }
}
