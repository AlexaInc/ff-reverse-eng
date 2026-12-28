package com.garena.sdkunity;

import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ObtainPendingTransactionsResult {

    @SerializedName("errorMessage")
    public String errorMessage;

    @SerializedName("result")
    public int result;

    @SerializedName("transactions")
    public PendingTransaction[] transactions;

    ObtainPendingTransactionsResult() {
    }
}
