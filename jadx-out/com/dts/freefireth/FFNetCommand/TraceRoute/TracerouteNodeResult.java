package com.dts.freefireth.FFNetCommand.TraceRoute;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TracerouteNodeResult extends com.dts.freefireth.FFNetCommand.UCommandResult {

    @com.google.gson.annotations.SerializedName("average_delay")
    private int averageDelay;

    @com.google.gson.annotations.SerializedName("hop")
    private int hop;

    @com.google.gson.annotations.SerializedName("is_final_route")
    private boolean isFinalRoute;

    @com.google.gson.annotations.SerializedName("loss_rate")
    private int lossRate;

    @com.google.gson.annotations.SerializedName("route_ip")
    private java.lang.String routeIp;
    private java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> singleNodeList;

    protected TracerouteNodeResult(java.lang.String str, int i9, java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> list) {
        super(str);
        this.hop = i9;
        this.isFinalRoute = false;
        this.routeIp = "*";
        setSingleNodeList(list);
        this.averageDelay = averageDelay();
        this.lossRate = lossRate();
    }

    public int averageDelay() {
        java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> list = this.singleNodeList;
        int i9 = 0;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        float f9 = 0.0f;
        for (com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult singleNodeResult : this.singleNodeList) {
            if (singleNodeResult != null) {
                float f10 = singleNodeResult.delay;
                if (f10 > 0.0f) {
                    i9++;
                    f9 += f10;
                }
            }
        }
        return java.lang.Math.round(f9 / i9);
    }

    public int getHop() {
        return this.hop;
    }

    public java.lang.String getRouteIp() {
        return this.routeIp;
    }

    public java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> getSingleNodeList() {
        return this.singleNodeList;
    }

    public boolean isFinalRoute() {
        return this.isFinalRoute;
    }

    public int lossRate() {
        java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> list = this.singleNodeList;
        if (list == null || list.isEmpty()) {
            return 100;
        }
        float size = this.singleNodeList.size();
        int i9 = 0;
        for (com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult singleNodeResult : this.singleNodeList) {
            if (singleNodeResult == null || singleNodeResult.getStatus() != com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_SUCCESSFUL || singleNodeResult.delay == 0.0f) {
                i9++;
            }
        }
        return java.lang.Math.round((i9 / size) * 100.0f);
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult setFinalRoute(boolean z9) {
        this.isFinalRoute = z9;
        return this;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult setHop(int i9) {
        this.hop = i9;
        return this;
    }

    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult setRouteIp(java.lang.String str) {
        this.routeIp = str;
        this.isFinalRoute = android.text.TextUtils.equals(this.targetIp, str);
        return this;
    }

    void setSingleNodeList(java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult> list) {
        this.singleNodeList = list;
        if (list == null) {
            return;
        }
        for (com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult singleNodeResult : list) {
            if (!android.text.TextUtils.equals("*", singleNodeResult.getRouteIp())) {
                setRouteIp(singleNodeResult.getRouteIp());
                return;
            }
        }
    }

    public java.lang.String toString() {
        return new com.google.gson.Gson().toJson(this);
    }
}
