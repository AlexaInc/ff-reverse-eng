package com.dts.freefireth.FFNetCommand.TraceRoute;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.dts.freefireth.FFNetCommand.IPUtil;
import com.dts.freefireth.FFNetCommand.UCommandStatus;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Traceroute implements Runnable {
    protected final String TAG;
    private TracerouteCallback callback;
    private Config config;
    private boolean isUserStop;
    private ExecutorService threadPool;

    public static class Config {
        private InetAddress targetAddress;
        private String targetHost;
        private int maxHop = 32;
        private int countPerRoute = 3;
        private int threadSize = 3;

        public Config(@NonNull String str) {
            this.targetHost = str;
        }

        public int getCountPerRoute() {
            return this.countPerRoute;
        }

        public int getMaxHop() {
            return this.maxHop;
        }

        InetAddress getTargetAddress() {
            return this.targetAddress;
        }

        public String getTargetHost() {
            return this.targetHost;
        }

        public int getThreadSize() {
            return this.threadSize;
        }

        InetAddress parseTargetAddress() throws UnknownHostException {
            InetAddress parseIPv4Address = IPUtil.parseIPv4Address(this.targetHost);
            this.targetAddress = parseIPv4Address;
            return parseIPv4Address;
        }

        public Config setCountPerRoute(int i5) {
            this.countPerRoute = Math.max(1, Math.min(i5, 3));
            return this;
        }

        public Config setMaxHop(int i5) {
            this.maxHop = Math.max(1, Math.min(i5, 128));
            return this;
        }

        public Config setTargetHost(@NonNull String str) {
            this.targetHost = str;
            return this;
        }

        public Config setThreadSize(int i5) {
            this.threadSize = Math.max(1, Math.min(i5, 5));
            return this;
        }
    }

    public Traceroute(@NonNull Config config, TracerouteCallback tracerouteCallback) {
        this.TAG = getClass().getSimpleName();
        this.isUserStop = false;
        this.config = config == null ? new Config("") : config;
        this.callback = tracerouteCallback;
    }

    private TracerouteResult optResult(long j5, List<Future<TracerouteNodeResult>> list) {
        TracerouteResult tracerouteResult = new TracerouteResult(this.config.getTargetAddress().getHostAddress(), j5);
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Future<TracerouteNodeResult> future = list.get(i5);
            if (future != null) {
                try {
                    TracerouteNodeResult tracerouteNodeResult = future.get();
                    if (tracerouteNodeResult != null) {
                        tracerouteResult.getTracerouteNodeResults().add(tracerouteNodeResult);
                        if (tracerouteNodeResult.isFinalRoute()) {
                            break;
                        }
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        return tracerouteResult;
    }

    private void stopTask() {
        ExecutorService executorService = this.threadPool;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.threadPool.shutdownNow();
    }

    public Config getConfig() {
        return this.config;
    }

    public boolean isRunning() {
        return !this.threadPool.isTerminated();
    }

    @Override // java.lang.Runnable
    public void run() {
        TracerouteCallback tracerouteCallback;
        this.threadPool = Executors.newFixedThreadPool(this.config.threadSize);
        this.isUserStop = false;
        ArrayList arrayList = new ArrayList();
        try {
            InetAddress parseTargetAddress = this.config.parseTargetAddress();
            for (int i5 = 1; i5 <= this.config.maxHop; i5++) {
                int i6 = this.config.countPerRoute;
                TracerouteCallback tracerouteCallback2 = this.callback;
                arrayList.add(new TracerouteTask(parseTargetAddress, i5, i6, tracerouteCallback2 instanceof TracerouteCallback2 ? (TracerouteCallback2) tracerouteCallback2 : null));
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                try {
                    SystemClock.elapsedRealtime();
                    List<Future<TracerouteNodeResult>> invokeAll = this.threadPool.invokeAll(arrayList);
                    stopTask();
                    if (invokeAll == null) {
                        TracerouteCallback tracerouteCallback3 = this.callback;
                        if (tracerouteCallback3 != null) {
                            tracerouteCallback3.onTracerouteFinish(null, UCommandStatus.CMD_STATUS_ERROR);
                            return;
                        }
                        return;
                    }
                    TracerouteResult optResult = optResult(currentTimeMillis, invokeAll);
                    TracerouteCallback tracerouteCallback4 = this.callback;
                    if (tracerouteCallback4 != null) {
                        tracerouteCallback4.onTracerouteFinish(optResult, this.isUserStop ? UCommandStatus.CMD_STATUS_USER_STOP : UCommandStatus.CMD_STATUS_SUCCESSFUL);
                    }
                } catch (InterruptedException e5) {
                    e5.printStackTrace();
                    stopTask();
                    tracerouteCallback = this.callback;
                    if (tracerouteCallback == null) {
                        return;
                    }
                    tracerouteCallback.onTracerouteFinish(null, UCommandStatus.CMD_STATUS_ERROR);
                }
            } catch (Throwable unused) {
                stopTask();
                tracerouteCallback = this.callback;
                if (tracerouteCallback == null) {
                    return;
                }
                tracerouteCallback.onTracerouteFinish(null, UCommandStatus.CMD_STATUS_ERROR);
            }
        } catch (UnknownHostException e6) {
            e6.printStackTrace();
            TracerouteCallback tracerouteCallback5 = this.callback;
            if (tracerouteCallback5 != null) {
                tracerouteCallback5.onTracerouteFinish(null, UCommandStatus.CMD_STATUS_ERROR_UNKNOW_HOST);
            }
        }
    }

    public void stop() {
        this.isUserStop = true;
        stopTask();
    }

    public Traceroute(String str, TracerouteCallback tracerouteCallback) {
        this(new Config(str), tracerouteCallback);
    }
}
