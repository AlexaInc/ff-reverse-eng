package com.beetalk.sdk.networking.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SimpleResponse {

    @SerializedName("result")
    private int result = -1;

    public final int a() {
        return this.result;
    }
}
