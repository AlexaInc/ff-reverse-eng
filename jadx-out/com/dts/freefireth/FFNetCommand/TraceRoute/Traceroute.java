package com.dts.freefireth.FFNetCommand.TraceRoute;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Traceroute implements java.lang.Runnable {
    protected final java.lang.String TAG;
    private com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback callback;
    private com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config config;
    private boolean isUserStop;
    private java.util.concurrent.ExecutorService threadPool;

    public static class Config {
        private java.net.InetAddress targetAddress;
        private java.lang.String targetHost;
        private int maxHop = 32;
        private int countPerRoute = 3;
        private int threadSize = 3;

        public Config(@androidx.annotation.NonNull java.lang.String str) {
            this.targetHost = str;
        }

        public int getCountPerRoute() {
            return this.countPerRoute;
        }

        public int getMaxHop() {
            return this.maxHop;
        }

        java.net.InetAddress getTargetAddress() {
            return this.targetAddress;
        }

        public java.lang.String getTargetHost() {
            return this.targetHost;
        }

        public int getThreadSize() {
            return this.threadSize;
        }

        java.net.InetAddress parseTargetAddress() throws java.net.UnknownHostException {
            java.net.InetAddress parseIPv4Address = com.dts.freefireth.FFNetCommand.IPUtil.parseIPv4Address(this.targetHost);
            this.targetAddress = parseIPv4Address;
            return parseIPv4Address;
        }

        public com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config setCountPerRoute(int i9) {
            this.countPerRoute = java.lang.Math.max(1, java.lang.Math.min(i9, 3));
            return this;
        }

        public com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config setMaxHop(int i9) {
            this.maxHop = java.lang.Math.max(1, java.lang.Math.min(i9, 128));
            return this;
        }

        public com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config setTargetHost(@androidx.annotation.NonNull java.lang.String str) {
            this.targetHost = str;
            return this;
        }

        public com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config setThreadSize(int i9) {
            this.threadSize = java.lang.Math.max(1, java.lang.Math.min(i9, 5));
            return this;
        }
    }

    public Traceroute(@androidx.annotation.NonNull com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config config, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback) {
        this.TAG = getClass().getSimpleName();
        this.isUserStop = false;
        this.config = config == null ? new com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config("") : config;
        this.callback = tracerouteCallback;
    }

    private com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteResult optResult(long j9, java.util.List<java.util.concurrent.Future<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult>> list) {
        com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteResult tracerouteResult = new com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteResult(this.config.getTargetAddress().getHostAddress(), j9);
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            java.util.concurrent.Future<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult> future = list.get(i9);
            if (future != null) {
                try {
                    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult tracerouteNodeResult = future.get();
                    if (tracerouteNodeResult != null) {
                        tracerouteResult.getTracerouteNodeResults().add(tracerouteNodeResult);
                        if (tracerouteNodeResult.isFinalRoute()) {
                            break;
                        }
                    }
                } catch (java.lang.Exception e9) {
                    e9.printStackTrace();
                }
            }
        }
        return tracerouteResult;
    }

    private void stopTask() {
        java.util.concurrent.ExecutorService executorService = this.threadPool;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.threadPool.shutdownNow();
    }

    public com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config getConfig() {
        return this.config;
    }

    public boolean isRunning() {
        return !this.threadPool.isTerminated();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback;
        this.threadPool = java.util.concurrent.Executors.newFixedThreadPool(this.config.threadSize);
        this.isUserStop = false;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            java.net.InetAddress parseTargetAddress = this.config.parseTargetAddress();
            for (int i9 = 1; i9 <= this.config.maxHop; i9++) {
                int i10 = this.config.countPerRoute;
                com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback2 = this.callback;
                arrayList.add(new com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteTask(parseTargetAddress, i9, i10, tracerouteCallback2 instanceof com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2 ? (com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback2) tracerouteCallback2 : null));
            }
            long currentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
            try {
                try {
                    android.os.SystemClock.elapsedRealtime();
                    java.util.List<java.util.concurrent.Future<com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteNodeResult>> invokeAll = this.threadPool.invokeAll(arrayList);
                    stopTask();
                    if (invokeAll == null) {
                        com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback3 = this.callback;
                        if (tracerouteCallback3 != null) {
                            tracerouteCallback3.onTracerouteFinish(null, com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_ERROR);
                            return;
                        }
                        return;
                    }
                    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteResult optResult = optResult(currentTimeMillis, invokeAll);
                    com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback4 = this.callback;
                    if (tracerouteCallback4 != null) {
                        tracerouteCallback4.onTracerouteFinish(optResult, this.isUserStop ? com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_USER_STOP : com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_SUCCESSFUL);
                    }
                } catch (java.lang.InterruptedException e9) {
                    e9.printStackTrace();
                    stopTask();
                    tracerouteCallback = this.callback;
                    if (tracerouteCallback == null) {
                        return;
                    }
                    tracerouteCallback.onTracerouteFinish(null, com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_ERROR);
                }
            } catch (java.lang.Throwable unused) {
                stopTask();
                tracerouteCallback = this.callback;
                if (tracerouteCallback == null) {
                    return;
                }
                tracerouteCallback.onTracerouteFinish(null, com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_ERROR);
            }
        } catch (java.net.UnknownHostException e10) {
            e10.printStackTrace();
            com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback5 = this.callback;
            if (tracerouteCallback5 != null) {
                tracerouteCallback5.onTracerouteFinish(null, com.dts.freefireth.FFNetCommand.UCommandStatus.CMD_STATUS_ERROR_UNKNOW_HOST);
            }
        }
    }

    public void stop() {
        this.isUserStop = true;
        stopTask();
    }

    public Traceroute(java.lang.String str, com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback tracerouteCallback) {
        this(new com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute.Config(str), tracerouteCallback);
    }
}
