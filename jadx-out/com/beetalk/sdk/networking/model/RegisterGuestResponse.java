package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RegisterGuestResponse {

    @com.google.gson.annotations.SerializedName("data")
    @org.jetbrains.annotations.NotNull
    private com.beetalk.sdk.networking.model.RegisterGuestResponse.Data data = new com.beetalk.sdk.networking.model.RegisterGuestResponse.Data();

    @com.google.gson.annotations.SerializedName("error")
    private java.lang.String error;

    @kotlin.Metadata
    public static final class Data {

        @com.google.gson.annotations.SerializedName("uid")
        @com.google.gson.annotations.JsonAdapter(com.beetalk.sdk.networking.ULongJsonAdapter.class)
        @org.jetbrains.annotations.NotNull
        private java.lang.String uid = "";

        public final java.lang.String a() {
            return this.uid;
        }
    }

    public final java.lang.String a() {
        return this.error;
    }

    public final java.lang.String b() {
        return this.data.a();
    }
}
