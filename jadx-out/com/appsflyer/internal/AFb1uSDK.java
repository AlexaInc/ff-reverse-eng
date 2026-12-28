package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1uSDK {
    public final java.lang.String[] getMediationNetwork;

    public AFb1uSDK(java.lang.String... strArr) {
        if (strArr == null || strArr.length == 0) {
            this.getMediationNetwork = null;
            return;
        }
        java.util.regex.Pattern compile = java.util.regex.Pattern.compile("[\\w]{1,45}");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : strArr) {
            if (str == null || !compile.matcher(str).matches()) {
                com.appsflyer.AFLogger.afWarnLog("Invalid partner name: ".concat(java.lang.String.valueOf(str)));
            } else {
                arrayList.add(str.toLowerCase(java.util.Locale.getDefault()));
            }
        }
        if (arrayList.contains("all")) {
            this.getMediationNetwork = new java.lang.String[]{"all"};
        } else if (arrayList.isEmpty()) {
            this.getMediationNetwork = null;
        } else {
            this.getMediationNetwork = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
        }
    }
}
