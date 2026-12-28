package com.dts.freefireth.FFNetCommand;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UCommandResult {

    @com.google.gson.annotations.SerializedName("status")
    protected com.dts.freefireth.FFNetCommand.UCommandStatus status;

    @com.google.gson.annotations.SerializedName("target_ip")
    protected java.lang.String targetIp;

    protected UCommandResult(java.lang.String str) {
        this.targetIp = str;
    }

    public com.dts.freefireth.FFNetCommand.UCommandStatus getStatus() {
        return this.status;
    }

    public java.lang.String getTargetIp() {
        return this.targetIp;
    }

    protected com.dts.freefireth.FFNetCommand.UCommandResult setTargetIp(java.lang.String str) {
        this.targetIp = str;
        return this;
    }
}
