package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFf1kSDK {
    private static com.appsflyer.internal.AFf1kSDK AFAdRevenueData;
    private final java.util.Map<java.lang.String, java.lang.String> getCurrencyIso4217Code = new java.util.HashMap<java.lang.String, java.lang.String>() { // from class: com.appsflyer.internal.AFf1kSDK.3
        {
            put("aa", "ro.arch");
            put("ab", "ro.chipname");
            put("ac", "ro.dalvik.vm.native.bridge");
            put("ad", "persist.sys.nativebridge");
            put("ae", "ro.enable.native.bridge.exec");
            put("af", "dalvik.vm.isa.x86.features");
            put("ag", "dalvik.vm.isa.x86.variant");
            put("ah", "ro.zygote");
            put("ai", "ro.allow.mock.location");
            put("aj", "ro.dalvik.vm.isa.arm");
            put("ak", "dalvik.vm.isa.arm.features");
            put("al", "dalvik.vm.isa.arm.variant");
            put("am", "dalvik.vm.isa.arm64.features");
            put("an", "dalvik.vm.isa.arm64.variant");
            put("ao", "vzw.os.rooted");
            put("ap", "ro.build.user");
            put("aq", "ro.kernel.qemu");
            put("ar", "ro.hardware");
            put("as", "ro.product.cpu.abi");
            put("at", "ro.product.cpu.abilist");
            put("au", "ro.product.cpu.abilist32");
            put("av", "ro.product.cpu.abilist64");
        }
    };

    enum AFa1tSDK {
        XPOSED("xps"),
        FRIDA("frd");

        java.lang.String AFAdRevenueData;

        AFa1tSDK(java.lang.String str) {
            this.AFAdRevenueData = str;
        }
    }

    enum AFa1ySDK {
        HOOKING("hk"),
        DEBUGGABLE("dbg");

        java.lang.String getMediationNetwork;

        AFa1ySDK(java.lang.String str) {
            this.getMediationNetwork = str;
        }
    }

    private AFf1kSDK() {
    }

    private static java.lang.String AFAdRevenueData() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        try {
            java.util.Iterator<java.util.Map.Entry<java.lang.Thread, java.lang.StackTraceElement[]>> it = java.lang.Thread.getAllStackTraces().entrySet().iterator();
            int i9 = 0;
            int i10 = 0;
            while (it.hasNext()) {
                for (java.lang.StackTraceElement stackTraceElement : it.next().getValue()) {
                    if (stackTraceElement.toString().contains("de.robv.android.xposed") && i10 <= 2) {
                        i10++;
                        sb.append(com.appsflyer.internal.AFf1kSDK.AFa1tSDK.XPOSED.AFAdRevenueData);
                        if (stackTraceElement.getMethodName().equals("main")) {
                            sb.append("+a");
                        }
                        if (stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                            sb.append("+h");
                        }
                        sb.append(";");
                    }
                    if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit")) {
                        i9++;
                    }
                }
            }
            if (i9 > 1) {
                sb.append("mz;");
            }
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("hooking check error", th);
        }
        try {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder("/proc/");
            sb2.append(android.os.Process.myPid());
            sb2.append("/maps");
            if (AFAdRevenueData(sb2.toString(), "frida")) {
                sb.append(com.appsflyer.internal.AFf1kSDK.AFa1tSDK.FRIDA.AFAdRevenueData);
                if (android.os.Build.VERSION.SDK_INT < 29 && AFAdRevenueData("/proc/net/tcp", "69A2")) {
                    sb.append("+prt");
                }
            }
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("frida detection error", e9);
            sb.append(e9.getMessage().toLowerCase(java.util.Locale.getDefault()));
        }
        sb.append(";");
        return sb.toString();
    }

    @android.annotation.SuppressLint({"PrivateApi"})
    private static java.lang.String getCurrencyIso4217Code(java.lang.String str) {
        try {
            return (java.lang.String) java.lang.Class.forName("android.os.SystemProperties").getMethod("get", java.lang.String.class).invoke(null, str);
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("error in props rfl", e9);
            return null;
        }
    }

    private com.appsflyer.internal.AFg1gSDK getMediationNetwork() {
        com.appsflyer.internal.AFg1gSDK aFg1gSDK = new com.appsflyer.internal.AFg1gSDK();
        try {
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : this.getCurrencyIso4217Code.entrySet()) {
                java.lang.String currencyIso4217Code = getCurrencyIso4217Code(entry.getValue());
                if (currencyIso4217Code != null && !currencyIso4217Code.equals("")) {
                    aFg1gSDK.getRevenue(entry.getKey(), currencyIso4217Code);
                }
            }
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("failed to create props", e9);
        }
        return aFg1gSDK;
    }

    private static boolean getMonetizationNetwork(java.lang.String str) {
        return str.matches("\\d+");
    }

    public static com.appsflyer.internal.AFf1kSDK getRevenue() {
        if (AFAdRevenueData == null) {
            AFAdRevenueData = new com.appsflyer.internal.AFf1kSDK();
        }
        return AFAdRevenueData;
    }

    private static boolean getMonetizationNetwork(android.content.Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public final java.lang.Object getRevenue(android.content.Context context, java.lang.String str) {
        java.lang.String str2 = null;
        if (str != null) {
            try {
                if (!getMonetizationNetwork(str)) {
                }
                com.appsflyer.internal.AFg1gSDK aFg1gSDK = new com.appsflyer.internal.AFg1gSDK();
                aFg1gSDK.getRevenue("pr", getMediationNetwork());
                aFg1gSDK.getRevenue("an", AFAdRevenueData(context));
                return aFg1gSDK;
            } catch (java.lang.Exception e9) {
                com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("could not get anti fraud data", e9);
                return str2;
            }
        }
        str2 = "invalid timestamp";
        com.appsflyer.internal.AFg1gSDK aFg1gSDK2 = new com.appsflyer.internal.AFg1gSDK();
        aFg1gSDK2.getRevenue("pr", getMediationNetwork());
        aFg1gSDK2.getRevenue("an", AFAdRevenueData(context));
        return aFg1gSDK2;
    }

    private com.appsflyer.internal.AFg1gSDK AFAdRevenueData(android.content.Context context) {
        com.appsflyer.internal.AFg1gSDK aFg1gSDK = new com.appsflyer.internal.AFg1gSDK();
        try {
            aFg1gSDK.getRevenue(com.appsflyer.internal.AFf1kSDK.AFa1ySDK.HOOKING.getMediationNetwork, AFAdRevenueData());
            aFg1gSDK.getRevenue(com.appsflyer.internal.AFf1kSDK.AFa1ySDK.DEBUGGABLE.getMediationNetwork, java.lang.Boolean.valueOf(getMonetizationNetwork(context)));
            return aFg1gSDK;
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("failed to perform analysis checks", th);
            return aFg1gSDK;
        }
    }

    private static boolean AFAdRevenueData(java.lang.String str, java.lang.String str2) throws java.lang.Exception {
        java.lang.String readLine;
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(new java.io.File(str));
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(fileInputStream, java.nio.charset.Charset.defaultCharset()));
            java.lang.String lowerCase = str2.toLowerCase(java.util.Locale.getDefault());
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    fileInputStream.close();
                    return false;
                }
            } while (!new java.util.HashSet(java.util.Arrays.asList(readLine.toLowerCase(java.util.Locale.getDefault()).split("[\\s.,\\]\\-:/_\\[]"))).contains(lowerCase));
            bufferedReader.close();
            fileInputStream.close();
            return true;
        } catch (java.io.FileNotFoundException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("FNF", e9);
            throw new java.lang.Exception("FNF");
        } catch (java.io.IOException e10) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("IOF", e10);
            throw new java.lang.Exception("IOF");
        } catch (java.lang.Exception e11) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("GF", e11);
            throw new java.lang.Exception("GF");
        }
    }
}
