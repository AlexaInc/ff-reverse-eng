package com.dts.freefireth.FFNetCommand.TraceRoute;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SingleNodeResult extends com.dts.freefireth.FFNetCommand.UCommandResult {

    @com.google.gson.annotations.SerializedName("delay")
    protected float delay;

    @com.google.gson.annotations.SerializedName("hop")
    private int hop;

    @com.google.gson.annotations.SerializedName("isFinalRoute")
    private boolean isFinalRoute;

    @com.google.gson.annotations.SerializedName("routeIp")
    private java.lang.String routeIp;

    protected SingleNodeResult(java.lang.String str, int i9) {
        super(str);
        this.hop = i9;
        this.isFinalRoute = false;
        this.routeIp = "*";
        this.delay = 0.0f;
    }

    public float getDelay() {
        return this.delay;
    }

    public int getHop() {
        return this.hop;
    }

    public java.lang.String getRouteIp() {
        return this.routeIp;
    }

    public boolean isFinalRoute() {
        return this.isFinalRoute;
    }

    public void setDelay(float f9) {
        this.delay = f9;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult setFinalRoute(boolean z9) {
        this.isFinalRoute = z9;
        return this;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult setHop(int i9) {
        this.hop = i9;
        return this;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult setRouteIp(java.lang.String str) {
        this.routeIp = str;
        this.isFinalRoute = android.text.TextUtils.equals(this.targetIp, str);
        return this;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult setStatus(com.dts.freefireth.FFNetCommand.UCommandStatus uCommandStatus) {
        this.status = uCommandStatus;
        return this;
    }

    public java.lang.String toString() {
        return new com.google.gson.Gson().toJson(this);
    }
}
