package com.dts.freefireth;

import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class GetInstallReferrerResult {

    @SerializedName("appInstallTimeSeconds")
    public long AppInstallTimeSeconds;

    @SerializedName("cached")
    public boolean Cached;

    @SerializedName("exception")
    public String Exception;

    @SerializedName("installReferrer")
    public String InstallReferrer;

    @SerializedName("instantExperienceLaunched")
    public boolean InstantExperienceLaunched;

    @SerializedName("referrerClickTimeSeconds")
    public long ReferrerClickTimeSeconds;

    @SerializedName("responseCode")
    public int ResponseCode;

    GetInstallReferrerResult() {
    }
}
