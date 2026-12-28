package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.networking.ULongListJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class FriendGroup {

    @SerializedName("platform")
    private int platform;

    @SerializedName("friends")
    @NotNull
    private List<String> friends = CollectionsKt.k();

    @SerializedName("uids")
    @JsonAdapter(ULongListJsonAdapter.class)
    @NotNull
    private List<String> uids = CollectionsKt.k();

    public final List a() {
        return this.friends;
    }

    public final int b() {
        return this.platform;
    }

    public final List c() {
        return this.uids;
    }
}
