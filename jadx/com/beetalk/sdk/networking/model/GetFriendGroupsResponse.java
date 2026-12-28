package com.beetalk.sdk.networking.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GetFriendGroupsResponse {

    @SerializedName("error")
    private String error;

    @SerializedName("friends_groups")
    @NotNull
    private List<FriendGroup> groups = CollectionsKt.k();

    public final String a() {
        return this.error;
    }

    public final List b() {
        return this.groups;
    }
}
