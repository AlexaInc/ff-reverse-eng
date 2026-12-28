package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ApiErrors {

    @com.google.gson.annotations.SerializedName("errors")
    public final java.util.List<com.twitter.sdk.android.core.models.ApiError> errors;

    private ApiErrors() {
        this(null);
    }

    public ApiErrors(java.util.List<com.twitter.sdk.android.core.models.ApiError> list) {
        this.errors = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
    }
}
