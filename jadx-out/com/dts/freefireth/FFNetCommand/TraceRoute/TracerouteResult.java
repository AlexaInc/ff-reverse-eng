package com.dts.freefireth.FFNetCommand.TraceRoute;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TracerouteResult {

    @com.google.gson.annotations.SerializedName("target_ip")
    private java.lang.String targetIp;

    @com.google.gson.annotations.SerializedName("time_stamp")
    private long timestamp;

    @com.google.gson.annotations.SerializedName("traceroute_node_results")
    private java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult> tracerouteNodeResults = new java.util.ArrayList();

    public TracerouteResult(java.lang.String str, long j9) {
        this.targetIp = str;
        this.timestamp = j9;
    }

    public java.lang.String getTargetIp() {
        return this.targetIp;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public java.util.List<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult> getTracerouteNodeResults() {
        return this.tracerouteNodeResults;
    }

    public java.lang.String toString() {
        return new com.google.gson.Gson().toJson(this);
    }
}
