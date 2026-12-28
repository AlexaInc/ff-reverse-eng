package com.dts.freefireth.FFNetCommand;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class UCommandTask<T> implements java.util.concurrent.Callable<T> {
    protected static final java.lang.String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
    protected static final java.lang.String MATCH_PING_TIME = "(?<=time=).*?ms";
    protected static final java.lang.String MATCH_PING_TTL = "(?<=ttl=).*(?= time)";
    protected static final java.lang.String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
    protected static final java.lang.String MATCH_TTL_EXCEEDED = "Time to live exceeded";
    protected java.lang.String command;
    protected com.dts.freefireth.FFNetCommand.UCommandTask.Result originalResult;
    protected java.lang.Process process;
    protected T resultData;
    protected final java.lang.String TAG = getClass().getSimpleName();
    protected boolean isRunning = false;
    protected java.io.InputStream dataInputStream = null;
    protected java.io.InputStream errorInputStream = null;
    protected java.io.OutputStream outputStream = null;

    protected static class Result {
        protected java.lang.String dataResult;
        protected java.lang.String errorResult;

        protected Result() {
        }

        protected java.lang.String getDataResult() {
            return this.dataResult;
        }

        protected java.lang.String getErrorResult() {
            return this.errorResult;
        }

        protected com.dts.freefireth.FFNetCommand.UCommandTask.Result setDataResult(java.lang.String str) {
            this.dataResult = str;
            return this;
        }

        protected com.dts.freefireth.FFNetCommand.UCommandTask.Result setErrorResult(java.lang.String str) {
            this.errorResult = str;
            return this;
        }
    }

    protected java.lang.Process createProcess(java.lang.String str) throws java.io.IOException {
        return java.lang.Runtime.getRuntime().exec(str);
    }

    protected java.lang.String execCommand(java.lang.String str) throws java.lang.InterruptedException, java.io.IOException {
        java.lang.String str2;
        java.lang.Process createProcess = createProcess(str);
        this.process = createProcess;
        createProcess.waitFor();
        this.dataInputStream = this.process.getInputStream();
        this.errorInputStream = this.process.getErrorStream();
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(this.dataInputStream);
        java.io.BufferedInputStream bufferedInputStream2 = new java.io.BufferedInputStream(this.errorInputStream);
        try {
            try {
                str2 = readData(bufferedInputStream);
            } catch (java.lang.Throwable th) {
                com.dts.freefireth.FFNetCommand.BaseUtil.closeAllCloseable(bufferedInputStream, this.dataInputStream, bufferedInputStream2, this.errorInputStream);
                this.process.destroy();
                parseErrorInfo("");
                throw th;
            }
        } catch (java.io.IOException e9) {
            e = e9;
            str2 = "";
        }
        try {
            java.lang.String readData = readData(bufferedInputStream);
            com.dts.freefireth.FFNetCommand.BaseUtil.closeAllCloseable(bufferedInputStream, this.dataInputStream, bufferedInputStream2, this.errorInputStream);
            this.process.destroy();
            parseErrorInfo(readData);
            return str2;
        } catch (java.io.IOException e10) {
            e = e10;
            e.printStackTrace();
            com.dts.freefireth.FFNetCommand.BaseUtil.closeAllCloseable(bufferedInputStream, this.dataInputStream, bufferedInputStream2, this.errorInputStream);
            this.process.destroy();
            parseErrorInfo("");
            return str2;
        }
    }

    protected java.lang.String getIpFromMatcher(java.util.regex.Matcher matcher) {
        java.lang.String group = matcher.group();
        int indexOf = group.indexOf(40);
        return indexOf >= 0 ? group.substring(indexOf + 1) : group;
    }

    protected java.lang.String getPingDelayFromMatcher(java.util.regex.Matcher matcher) {
        java.lang.String str;
        if (matcher.find()) {
            str = matcher.group();
            if (!android.text.TextUtils.isEmpty(str)) {
                str = str.replace(" ms", "");
            }
        } else {
            str = "0";
        }
        return str.trim();
    }

    protected java.lang.String getPingTTLFromMatcher(java.util.regex.Matcher matcher) {
        return (matcher.find() ? matcher.group() : "0").trim();
    }

    public T getResultData() {
        return this.resultData;
    }

    protected java.util.regex.Matcher matcherIp(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_PING_IP).matcher(str);
    }

    protected java.util.regex.Matcher matcherRouteNode(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_TRACE_IP).matcher(str);
    }

    protected java.util.regex.Matcher matcherTTL(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_PING_TTL).matcher(str);
    }

    protected java.util.regex.Matcher matcherTTLExceeded(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_TTL_EXCEEDED).matcher(str);
    }

    protected java.util.regex.Matcher matcherTime(java.lang.String str) {
        return java.util.regex.Pattern.compile(MATCH_PING_TIME).matcher(str);
    }

    protected abstract void parseErrorInfo(java.lang.String str);

    protected abstract void parseInputInfo(java.lang.String str);

    protected java.lang.String readData(java.io.InputStream inputStream) throws java.io.IOException {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        byte[] bArr2 = null;
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= 0) {
                break;
            }
            if (bArr2 == null) {
                bArr2 = java.util.Arrays.copyOf(bArr, read);
            } else {
                int length = bArr2.length;
                byte[] bArr3 = new byte[length + read];
                java.lang.System.arraycopy(bArr2, 0, bArr3, 0, length);
                java.lang.System.arraycopy(bArr, 0, bArr3, length, read);
                bArr2 = bArr3;
            }
        }
        if (bArr2 == null) {
            return null;
        }
        return new java.lang.String(bArr2, java.nio.charset.Charset.forName("UTF-8"));
    }

    protected abstract void stop();
}
