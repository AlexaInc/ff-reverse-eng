package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class FriendGroup {

    @com.google.gson.annotations.SerializedName("platform")
    private int platform;

    @com.google.gson.annotations.SerializedName("friends")
    @org.jetbrains.annotations.NotNull
    private java.util.List<java.lang.String> friends = kotlin.collections.CollectionsKt.k();

    @com.google.gson.annotations.SerializedName("uids")
    @com.google.gson.annotations.JsonAdapter(com.beetalk.sdk.networking.ULongListJsonAdapter.class)
    @org.jetbrains.annotations.NotNull
    private java.util.List<java.lang.String> uids = kotlin.collections.CollectionsKt.k();

    public final java.util.List a() {
        return this.friends;
    }

    public final int b() {
        return this.platform;
    }

    public final java.util.List c() {
        return this.uids;
    }
}
