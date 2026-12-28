package com.dts.freefireth;

import android.os.AsyncTask;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class FFTraceRoute {
    private static final String Error = "network error";
    private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
    private static final String MATCH_PING_TIME = "(?<=time=).*?ms";
    private static final String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
    private static final int MaxHop = 31;
    private final String address;
    private final Callback complete;
    private volatile boolean stopped = false;
    private Result result = null;

    public interface Callback {
        void complete(Result result);
    }

    public static class Result {
        public final HashMap<Integer, RouteInfo> RouteInfos = new HashMap<>();
        public final String ip;

        public Result(String str) {
            this.ip = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void append(int i5, String str, long j5) {
            RouteInfo routeInfo;
            if (this.RouteInfos.containsKey(Integer.valueOf(i5))) {
                routeInfo = this.RouteInfos.get(Integer.valueOf(i5));
                if (routeInfo == null) {
                    routeInfo = new RouteInfo(i5, str, j5);
                } else {
                    routeInfo.append(j5);
                }
            } else {
                routeInfo = new RouteInfo(i5, str, j5);
            }
            this.RouteInfos.put(Integer.valueOf(i5), routeInfo);
        }
    }

    public static class RouteInfo {
        public final ArrayList<Long> PingTime;
        public final String ip;
        public int ttl;

        public RouteInfo(int i5, String str, long j5) {
            this.ttl = i5;
            this.ip = str;
            ArrayList<Long> arrayList = new ArrayList<>();
            this.PingTime = arrayList;
            arrayList.add(Long.valueOf(j5));
        }

        public void append(long j5) {
            this.PingTime.add(Long.valueOf(j5));
        }
    }

    private FFTraceRoute(String str, Callback callback) {
        this.address = str;
        this.complete = callback;
    }

    private Process executePingCmd(String str, int i5) throws IOException {
        return Runtime.getRuntime().exec("ping -n -c 1 -t " + i5 + " " + str);
    }

    private static String getIp(String str) throws UnknownHostException {
        return InetAddress.getByName(str).getHostAddress();
    }

    static String getIpFromTraceMatcher(Matcher matcher) {
        String group = matcher.group();
        int indexOf = group.indexOf(40);
        return indexOf >= 0 ? group.substring(indexOf + 1) : group;
    }

    private String getPingtOutput(Process process) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                    bufferedReader.close();
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            process.waitFor();
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
        process.destroy();
        return sb.toString();
    }

    static Matcher ipMatcher(String str) {
        return Pattern.compile(MATCH_PING_IP).matcher(str);
    }

    private void printEnd(Matcher matcher, int i5, String str) {
        String group = matcher.group();
        Matcher timeMatcher = timeMatcher(str);
        if (timeMatcher.find()) {
            this.result.append(i5, group, Long.parseLong(timeMatcher.group()));
        }
    }

    private void printNormal(Matcher matcher, int i5, long j5) {
        this.result.append(i5, getIpFromTraceMatcher(matcher), j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() throws Exception {
        try {
            String ip = getIp(this.address);
            this.result = new Result(ip);
            for (int i5 = 1; i5 < 31 && !this.stopped; i5++) {
                boolean z5 = false;
                for (int i6 = 0; i6 < 3; i6++) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        Process executePingCmd = executePingCmd(ip, i5);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        String pingtOutput = getPingtOutput(executePingCmd);
                        if (pingtOutput.length() == 0) {
                            throw new Exception(Error);
                        }
                        Matcher traceMatcher = traceMatcher(pingtOutput);
                        if (traceMatcher.find()) {
                            printNormal(traceMatcher, i5, (currentTimeMillis2 - currentTimeMillis) / 2);
                        } else {
                            Matcher ipMatcher = ipMatcher(pingtOutput);
                            if (ipMatcher.find()) {
                                printEnd(ipMatcher, i5, pingtOutput);
                                z5 = true;
                            }
                        }
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        throw new Exception("ping cmd error " + e5.getMessage());
                    }
                }
                if (z5) {
                    break;
                }
            }
            this.complete.complete(this.result);
        } catch (UnknownHostException e6) {
            e6.printStackTrace();
            Result result = new Result("");
            this.result = result;
            this.complete.complete(result);
        }
    }

    public static FFTraceRoute start(String str, Callback callback) {
        FFTraceRoute fFTraceRoute = new FFTraceRoute(str, callback);
        AsyncTask.execute(new Runnable() { // from class: com.dts.freefireth.FFTraceRoute.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    FFTraceRoute.this.run();
                } catch (Exception e5) {
                    Log.e("Unity", "<Tracert> TraceRoute.run have Exception " + e5);
                }
            }
        });
        return fFTraceRoute;
    }

    static Matcher timeMatcher(String str) {
        return Pattern.compile(MATCH_PING_TIME).matcher(str);
    }

    static Matcher traceMatcher(String str) {
        return Pattern.compile(MATCH_TRACE_IP).matcher(str);
    }
}
