package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
class GetInstallReferrerResult {

    @com.google.gson.annotations.SerializedName("appInstallTimeSeconds")
    public long AppInstallTimeSeconds;

    @com.google.gson.annotations.SerializedName("cached")
    public boolean Cached;

    @com.google.gson.annotations.SerializedName("exception")
    public java.lang.String Exception;

    @com.google.gson.annotations.SerializedName("installReferrer")
    public java.lang.String InstallReferrer;

    @com.google.gson.annotations.SerializedName("instantExperienceLaunched")
    public boolean InstantExperienceLaunched;

    @com.google.gson.annotations.SerializedName("referrerClickTimeSeconds")
    public long ReferrerClickTimeSeconds;

    @com.google.gson.annotations.SerializedName("responseCode")
    public int ResponseCode;

    GetInstallReferrerResult() {
    }
}
