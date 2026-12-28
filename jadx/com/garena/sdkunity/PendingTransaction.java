package com.garena.sdkunity;

import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class PendingTransaction {

    @SerializedName("id")
    public String id;

    @SerializedName("productIds")
    public String[] productIds;

    @SerializedName("roleId")
    public int roleId;

    @SerializedName("serverId")
    public int serverId;

    PendingTransaction() {
    }
}
