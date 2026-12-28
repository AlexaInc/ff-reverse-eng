package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.networking.ULongJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RegisterGuestResponse {

    @SerializedName("data")
    @NotNull
    private Data data = new Data();

    @SerializedName("error")
    private String error;

    @Metadata
    public static final class Data {

        @SerializedName("uid")
        @JsonAdapter(ULongJsonAdapter.class)
        @NotNull
        private String uid = "";

        public final String a() {
            return this.uid;
        }
    }

    public final String a() {
        return this.error;
    }

    public final String b() {
        return this.data.a();
    }
}
