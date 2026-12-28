package com.beetalk.sdk.networking.model;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RecallTokenResponse extends BaseResponse {

    @SerializedName("tokens")
    private List<RecallToken> tokens = Collections.EMPTY_LIST;

    public List c() {
        return this.tokens;
    }
}
