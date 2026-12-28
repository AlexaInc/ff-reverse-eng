package com.dts.freefireth.FFNetCommand.TraceRoute;

import android.text.TextUtils;
import com.dts.freefireth.FFNetCommand.UCommandResult;
import com.dts.freefireth.FFNetCommand.UCommandStatus;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TracerouteNodeResult extends UCommandResult {

    @SerializedName("average_delay")
    private int averageDelay;

    @SerializedName("hop")
    private int hop;

    @SerializedName("is_final_route")
    private boolean isFinalRoute;

    @SerializedName("loss_rate")
    private int lossRate;

    @SerializedName("route_ip")
    private String routeIp;
    private List<SingleNodeResult> singleNodeList;

    protected TracerouteNodeResult(String str, int i5, List<SingleNodeResult> list) {
        super(str);
        this.hop = i5;
        this.isFinalRoute = false;
        this.routeIp = "*";
        setSingleNodeList(list);
        this.averageDelay = averageDelay();
        this.lossRate = lossRate();
    }

    public int averageDelay() {
        List<SingleNodeResult> list = this.singleNodeList;
        int i5 = 0;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        float f5 = 0.0f;
        for (SingleNodeResult singleNodeResult : this.singleNodeList) {
            if (singleNodeResult != null) {
                float f6 = singleNodeResult.delay;
                if (f6 > 0.0f) {
                    i5++;
                    f5 += f6;
                }
            }
        }
        return Math.round(f5 / i5);
    }

    public int getHop() {
        return this.hop;
    }

    public String getRouteIp() {
        return this.routeIp;
    }

    public List<SingleNodeResult> getSingleNodeList() {
        return this.singleNodeList;
    }

    public boolean isFinalRoute() {
        return this.isFinalRoute;
    }

    public int lossRate() {
        List<SingleNodeResult> list = this.singleNodeList;
        if (list == null || list.isEmpty()) {
            return 100;
        }
        float size = this.singleNodeList.size();
        int i5 = 0;
        for (SingleNodeResult singleNodeResult : this.singleNodeList) {
            if (singleNodeResult == null || singleNodeResult.getStatus() != UCommandStatus.CMD_STATUS_SUCCESSFUL || singleNodeResult.delay == 0.0f) {
                i5++;
            }
        }
        return Math.round((i5 / size) * 100.0f);
    }

    TracerouteNodeResult setFinalRoute(boolean z5) {
        this.isFinalRoute = z5;
        return this;
    }

    TracerouteNodeResult setHop(int i5) {
        this.hop = i5;
        return this;
    }

    TracerouteNodeResult setRouteIp(String str) {
        this.routeIp = str;
        this.isFinalRoute = TextUtils.equals(this.targetIp, str);
        return this;
    }

    void setSingleNodeList(List<SingleNodeResult> list) {
        this.singleNodeList = list;
        if (list == null) {
            return;
        }
        for (SingleNodeResult singleNodeResult : list) {
            if (!TextUtils.equals("*", singleNodeResult.getRouteIp())) {
                setRouteIp(singleNodeResult.getRouteIp());
                return;
            }
        }
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
