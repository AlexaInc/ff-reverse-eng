package com.beetalk.sdk.networking.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BaseResponse {

    @SerializedName("error")
    public String error = "";

    public String a() {
        return this.error;
    }

    public boolean b() {
        return !TextUtils.isEmpty(this.error);
    }
}
