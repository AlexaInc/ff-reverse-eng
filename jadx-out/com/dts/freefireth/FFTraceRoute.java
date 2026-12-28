package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class FFTraceRoute {
    private static final java.lang.String Error = "network error";
    private static final java.lang.String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
    private static final java.lang.String MATCH_PING_TIME = "(?<=time=).*?ms";
    private static final java.lang.String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
    private static final int MaxHop = 31;
    private final java.lang.String address;
    private final com.dts.freefireth.FFTraceRoute.Callback complete;
    private volatile boolean stopped = false;
    private com.dts.freefireth.FFTraceRoute.Result result = null;

    public interface Callback {
        void complete(com.dts.freefireth.FFTraceRoute.Result result);
    }

    public static class Result {
        public final java.util.HashMap<java.lang.Integer, com.dts.freefireth.FFTraceRoute.RouteInfo> RouteInfos = new java.util.HashMap<>();
        public final java.lang.String ip;

        public Result(java.lang.String str) {
            this.ip = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void append(int i9, java.lang.String str, long j9) {
            com.dts.freefireth.FFTraceRoute.RouteInfo routeInfo;
            if (this.RouteInfos.containsKey(java.lang.Integer.valueOf(i9))) {
                routeInfo = this.RouteInfos.get(java.lang.Integer.valueOf(i9));
                if (routeInfo == null) {
                    routeInfo = new com.dts.freefireth.FFTraceRoute.RouteInfo(i9, str, j9);
                } else {
                    routeInfo.append(j9);
                }
            } else {
                routeInfo = new com.dts.freefireth.FFTraceRoute.RouteInfo(i9, str, j9);
            }
            this.RouteInfos.put(java.lang.Integer.valueOf(i9), routeInfo);
        }
    }

    public static class RouteInfo {
        public final java.util.ArrayList<java.lang.Long> PingTime;
        public final java.lang.String ip;
        public int ttl;

        public RouteInfo(int i9, java.lang.String str, long j9) {
            this.ttl = i9;
            this.ip = str;
            java.util.ArrayList<java.lang.Long> arrayList = new java.util.ArrayList<>();
            this.PingTime = arrayList;
            arrayList.add(java.lang.Long.valueOf(j9));
        }

        public void append(long j9) {
            this.PingTime.add(java.lang.Long.valueOf(j9));
        }
    }

    private FFTraceRoute(java.lang.String str, com.dts.freefireth.FFTraceRoute.Callback callback) {
        this.address = str;
        this.complete = callback;
    }

    private java.lang.Process executePingCmd(java.lang.String str, int i9) throws java.io.IOException {
        return java.lang.Runtime.getRuntime().exec("ping -n -c 1 -t " + i9 + " " + str);
    }

    private static java.lang.String getIp(java.lang.String str) throws java.net.UnknownHostException {
        return java.net.InetAddress.getByName(str).getHostAddress();
    }

    static java.lang.String getIpFromTraceMatcher(java.util.regex.Matcher matcher) {
        java.lang.String group = matcher.group();
        int indexOf = group.indexOf(40);
        return indexOf >= 0 ? group.substring(indexOf + 1) : group;
    }

    private java.lang.String getPingtOutput(java.lang.Process process) {
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        java.lang.String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (java.io.IOException e9) {
                        e9.printStackTrace();
                    }
                } catch (java.io.IOException e10) {
                    e10.printStackTrace();
                    bufferedReader.close();
                }
            } catch (java.lang.Throwable th) {
                try {
                    bufferedReader.close();
                } catch (java.io.IOException e11) {
                    e11.printStackTrace();
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            process.waitFor();
        } catch (java.lang.InterruptedException e12) {
            e12.printStackTrace();
        }
        process.destroy();
        return sb.toString();
    }

    static java.util.regex.Matcher ipMatcher(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_PING_IP).matcher(str);
    }

    private void printEnd(java.util.regex.Matcher matcher, int i9, java.lang.String str) {
        java.lang.String group = matcher.group();
        java.util.regex.Matcher timeMatcher = timeMatcher(str);
        if (timeMatcher.find()) {
            this.result.append(i9, group, java.lang.Long.parseLong(timeMatcher.group()));
        }
    }

    private void printNormal(java.util.regex.Matcher matcher, int i9, long j9) {
        this.result.append(i9, getIpFromTraceMatcher(matcher), j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() throws java.lang.Exception {
        try {
            java.lang.String ip = getIp(this.address);
            this.result = new com.dts.freefireth.FFTraceRoute.Result(ip);
            for (int i9 = 1; i9 < 31 && !this.stopped; i9++) {
                boolean z9 = false;
                for (int i10 = 0; i10 < 3; i10++) {
                    long currentTimeMillis = java.lang.System.currentTimeMillis();
                    try {
                        java.lang.Process executePingCmd = executePingCmd(ip, i9);
                        long currentTimeMillis2 = java.lang.System.currentTimeMillis();
                        java.lang.String pingtOutput = getPingtOutput(executePingCmd);
                        if (pingtOutput.length() == 0) {
                            throw new java.lang.Exception(Error);
                        }
                        java.util.regex.Matcher traceMatcher = traceMatcher(pingtOutput);
                        if (traceMatcher.find()) {
                            printNormal(traceMatcher, i9, (currentTimeMillis2 - currentTimeMillis) / 2);
                        } else {
                            java.util.regex.Matcher ipMatcher = ipMatcher(pingtOutput);
                            if (ipMatcher.find()) {
                                printEnd(ipMatcher, i9, pingtOutput);
                                z9 = true;
                            }
                        }
                    } catch (java.io.IOException e9) {
                        e9.printStackTrace();
                        throw new java.lang.Exception("ping cmd error " + e9.getMessage());
                    }
                }
                if (z9) {
                    break;
                }
            }
            this.complete.complete(this.result);
        } catch (java.net.UnknownHostException e10) {
            e10.printStackTrace();
            com.dts.freefireth.FFTraceRoute.Result result = new com.dts.freefireth.FFTraceRoute.Result("");
            this.result = result;
            this.complete.complete(result);
        }
    }

    public static com.dts.freefireth.FFTraceRoute start(java.lang.String str, com.dts.freefireth.FFTraceRoute.Callback callback) {
        com.dts.freefireth.FFTraceRoute fFTraceRoute = new com.dts.freefireth.FFTraceRoute(str, callback);
        android.os.AsyncTask.execute(new java.lang.Runnable() { // from class: com.dts.freefireth.FFTraceRoute.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.dts.freefireth.FFTraceRoute.this.run();
                } catch (java.lang.Exception e9) {
                    android.util.Log.e("Unity", "<Tracert> TraceRoute.run have Exception " + e9);
                }
            }
        });
        return fFTraceRoute;
    }

    static java.util.regex.Matcher timeMatcher(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_PING_TIME).matcher(str);
    }

    static java.util.regex.Matcher traceMatcher(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_TRACE_IP).matcher(str);
    }
}
