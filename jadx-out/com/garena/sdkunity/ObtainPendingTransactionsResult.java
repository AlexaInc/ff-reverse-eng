package com.garena.sdkunity;

/* loaded from: /home/user/ff_apk/classes.dex */
class ObtainPendingTransactionsResult {

    @com.google.gson.annotations.SerializedName("errorMessage")
    public java.lang.String errorMessage;

    @com.google.gson.annotations.SerializedName("result")
    public int result;

    @com.google.gson.annotations.SerializedName("transactions")
    public com.garena.sdkunity.PendingTransaction[] transactions;

    ObtainPendingTransactionsResult() {
    }
}
