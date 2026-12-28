package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class GetFriendGroupsResponse {

    @com.google.gson.annotations.SerializedName("error")
    private java.lang.String error;

    @com.google.gson.annotations.SerializedName("friends_groups")
    @org.jetbrains.annotations.NotNull
    private java.util.List<com.beetalk.sdk.networking.model.FriendGroup> groups = kotlin.collections.CollectionsKt.k();

    public final java.lang.String a() {
        return this.error;
    }

    public final java.util.List b() {
        return this.groups;
    }
}
