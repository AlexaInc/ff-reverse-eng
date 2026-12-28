package com.dts.freefireth.FFNetCommand.TraceRoute;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TracerouteTask extends com.dts.freefireth.FFNetCommand.UCommandTask<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult> {
    private com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2 callback;
    private int count;
    private int currentCount;
    private int hop;
    private java.net.InetAddress targetAddress;

    TracerouteTask(@androidx.annotation.NonNull java.net.InetAddress inetAddress, int i9) {
        this(inetAddress, i9, 3, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult] */
    private com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult running() {
        this.isRunning = true;
        java.net.InetAddress inetAddress = this.targetAddress;
        this.command = java.lang.String.format("ping -c 1 -W 1 -t %d %s", java.lang.Integer.valueOf(this.hop), inetAddress == null ? "" : inetAddress.getHostAddress());
        this.currentCount = 0;
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (this.isRunning && this.currentCount < this.count) {
            try {
                try {
                    com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult parseSingleNodeInfoInput = parseSingleNodeInfoInput(execCommand(this.command));
                    float elapsedRealtime2 = (android.os.SystemClock.elapsedRealtime() - elapsedRealtime) / 2.0f;
                    if (!parseSingleNodeInfoInput.isFinalRoute() && parseSingleNodeInfoInput.getStatus() == com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_SUCCESSFUL) {
                        parseSingleNodeInfoInput.setDelay(elapsedRealtime2);
                    }
                    arrayList.add(parseSingleNodeInfoInput);
                } catch (java.io.IOException e9) {
                    e9.printStackTrace();
                } catch (java.lang.InterruptedException e10) {
                    e10.printStackTrace();
                }
                this.currentCount++;
            } catch (java.lang.Throwable th) {
                this.currentCount++;
                throw th;
            }
        }
        ?? tracerouteNodeResult = new com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult(this.targetAddress.getHostAddress(), this.hop, arrayList);
        this.resultData = tracerouteNodeResult;
        return tracerouteNodeResult;
    }

    @Override // com.dts.freefireth.FFNetCommand.UCommandTask
    protected void parseErrorInfo(java.lang.String str) {
    }

    @Override // com.dts.freefireth.FFNetCommand.UCommandTask
    protected void parseInputInfo(java.lang.String str) {
    }

    protected com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult parseSingleNodeInfoInput(java.lang.String str) {
        com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult singleNodeResult = new com.dts.freefireth.FFNetCommand.TraceRoute.SingleNodeResult(this.targetAddress.getHostAddress(), this.hop);
        if (android.text.TextUtils.isEmpty(str)) {
            singleNodeResult.setStatus(com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_NETWORK_ERROR);
            singleNodeResult.setDelay(0.0f);
            return singleNodeResult;
        }
        java.util.regex.Matcher matcherRouteNode = matcherRouteNode(str);
        if (matcherRouteNode.find()) {
            singleNodeResult.setRouteIp(getIpFromMatcher(matcherRouteNode));
            singleNodeResult.setStatus(com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_SUCCESSFUL);
            return singleNodeResult;
        }
        java.util.regex.Matcher matcherIp = matcherIp(str);
        if (!matcherIp.find()) {
            singleNodeResult.setStatus(com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_FAILED);
            singleNodeResult.setDelay(0.0f);
            return singleNodeResult;
        }
        singleNodeResult.setRouteIp(matcherIp.group());
        singleNodeResult.setStatus(com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_SUCCESSFUL);
        singleNodeResult.setDelay(java.lang.Float.parseFloat(getPingDelayFromMatcher(matcherTime(str))));
        return singleNodeResult;
    }

    @Override // com.dts.freefireth.FFNetCommand.UCommandTask
    protected void stop() {
        this.isRunning = false;
    }

    TracerouteTask(@androidx.annotation.NonNull java.net.InetAddress inetAddress, int i9, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2 tracerouteCallback2) {
        this(inetAddress, i9, 3, tracerouteCallback2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult] */
    @Override // java.util.concurrent.Callable
    public com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult call() throws java.lang.Exception {
        ?? running = running();
        this.resultData = running;
        com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2 tracerouteCallback2 = this.callback;
        if (tracerouteCallback2 != 0) {
            tracerouteCallback2.onTracerouteNode(running);
        }
        return (com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult) this.resultData;
    }

    TracerouteTask(@androidx.annotation.NonNull java.net.InetAddress inetAddress, int i9, int i10, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2 tracerouteCallback2) {
        this.targetAddress = inetAddress;
        this.hop = i9;
        this.count = i10;
        this.callback = tracerouteCallback2;
    }
}
