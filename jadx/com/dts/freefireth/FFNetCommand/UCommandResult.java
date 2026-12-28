package com.dts.freefireth.FFNetCommand;

import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class UCommandResult {

    @SerializedName("status")
    protected UCommandStatus status;

    @SerializedName("target_ip")
    protected String targetIp;

    protected UCommandResult(String str) {
        this.targetIp = str;
    }

    public UCommandStatus getStatus() {
        return this.status;
    }

    public String getTargetIp() {
        return this.targetIp;
    }

    protected UCommandResult setTargetIp(String str) {
        this.targetIp = str;
        return this;
    }
}
