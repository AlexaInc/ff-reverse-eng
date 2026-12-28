package com.beetalk.sdk.networking.model;

import com.garena.pay.android.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CommonResponse {

    @SerializedName("result")
    private final int code;

    @SerializedName("error")
    @NotNull
    private String error = "";

    public CommonResponse() {
        Integer b5 = l.ERROR.b();
        Intrinsics.checkNotNullExpressionValue(b5, "getCode(...)");
        this.code = b5.intValue();
    }

    public final int a() {
        return this.code;
    }

    public final String b() {
        return this.error;
    }

    public final boolean c() {
        int i5 = this.code;
        Integer b5 = l.SUCCESS.b();
        return b5 != null && i5 == b5.intValue();
    }
}
