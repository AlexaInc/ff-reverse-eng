package com.dts.freefireth.FFNetCommand.TraceRoute;

import android.text.TextUtils;
import com.dts.freefireth.FFNetCommand.UCommandResult;
import com.dts.freefireth.FFNetCommand.UCommandStatus;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SingleNodeResult extends UCommandResult {

    @SerializedName("delay")
    protected float delay;

    @SerializedName("hop")
    private int hop;

    @SerializedName("isFinalRoute")
    private boolean isFinalRoute;

    @SerializedName("routeIp")
    private String routeIp;

    protected SingleNodeResult(String str, int i5) {
        super(str);
        this.hop = i5;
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

    public String getRouteIp() {
        return this.routeIp;
    }

    public boolean isFinalRoute() {
        return this.isFinalRoute;
    }

    public void setDelay(float f5) {
        this.delay = f5;
    }

    SingleNodeResult setFinalRoute(boolean z5) {
        this.isFinalRoute = z5;
        return this;
    }

    SingleNodeResult setHop(int i5) {
        this.hop = i5;
        return this;
    }

    SingleNodeResult setRouteIp(String str) {
        this.routeIp = str;
        this.isFinalRoute = TextUtils.equals(this.targetIp, str);
        return this;
    }

    SingleNodeResult setStatus(UCommandStatus uCommandStatus) {
        this.status = uCommandStatus;
        return this;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
