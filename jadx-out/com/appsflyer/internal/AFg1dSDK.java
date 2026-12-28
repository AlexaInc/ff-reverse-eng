package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1dSDK {
    private java.lang.StringBuilder getMediationNetwork = new java.lang.StringBuilder();
    private final java.util.List<com.appsflyer.internal.AFg1dSDK.AFa1uSDK> AFAdRevenueData = new java.util.ArrayList();
    private final java.lang.String getRevenue = null;

    enum AFa1uSDK {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public final com.appsflyer.internal.AFg1dSDK AFAdRevenueData(com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK, java.lang.String str) throws com.appsflyer.internal.AFg1jSDK {
        if (this.AFAdRevenueData.isEmpty() && this.getMediationNetwork.length() > 0) {
            throw new com.appsflyer.internal.AFg1jSDK("Nesting problem: multiple top-level roots");
        }
        getMonetizationNetwork();
        this.AFAdRevenueData.add(aFa1uSDK);
        this.getMediationNetwork.append(str);
        return this;
    }

    final void getCurrencyIso4217Code(java.lang.String str) {
        this.getMediationNetwork.append("\"");
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char charAt = str.charAt(i9);
            if (charAt == '\f') {
                this.getMediationNetwork.append("\\f");
            } else if (charAt == '\r') {
                this.getMediationNetwork.append("\\r");
            } else if (charAt != '\"' && charAt != '/' && charAt != '\\') {
                switch (charAt) {
                    case '\b':
                        this.getMediationNetwork.append("\\b");
                        break;
                    case '\t':
                        this.getMediationNetwork.append("\\t");
                        break;
                    case '\n':
                        this.getMediationNetwork.append("\\n");
                        break;
                    default:
                        if (charAt <= 31) {
                            this.getMediationNetwork.append(java.lang.String.format("\\u%04x", java.lang.Integer.valueOf(charAt)));
                            break;
                        } else {
                            this.getMediationNetwork.append(charAt);
                            break;
                        }
                }
            } else {
                java.lang.StringBuilder sb = this.getMediationNetwork;
                sb.append('\\');
                sb.append(charAt);
            }
        }
        this.getMediationNetwork.append("\"");
    }

    public final com.appsflyer.internal.AFg1dSDK getMediationNetwork(com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK, com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK2, java.lang.String str) throws com.appsflyer.internal.AFg1jSDK {
        com.appsflyer.internal.AFg1dSDK.AFa1uSDK mediationNetwork = getMediationNetwork();
        if (mediationNetwork != aFa1uSDK2 && mediationNetwork != aFa1uSDK) {
            throw new com.appsflyer.internal.AFg1jSDK("Nesting problem");
        }
        this.AFAdRevenueData.remove(r2.size() - 1);
        this.getMediationNetwork.append(str);
        return this;
    }

    public final com.appsflyer.internal.AFg1dSDK getMonetizationNetwork(java.lang.Object obj) throws com.appsflyer.internal.AFg1jSDK {
        if (this.AFAdRevenueData.isEmpty()) {
            throw new com.appsflyer.internal.AFg1jSDK("Nesting problem");
        }
        if (((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData((android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16) + 321, (char) (56707 - android.graphics.ImageFormat.getBitsPerPixel(0)), android.view.MotionEvent.axisFromString("") + 37)).isInstance(obj)) {
            try {
                java.lang.Object[] objArr = {this};
                java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
                java.lang.Object obj2 = map.get(1322349739);
                if (obj2 == null) {
                    obj2 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData((android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 321, (char) (android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0') + 56709), (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 35)).getDeclaredMethod("getRevenue", com.appsflyer.internal.AFg1dSDK.class);
                    map.put(1322349739, obj2);
                }
                ((java.lang.reflect.Method) obj2).invoke(obj, objArr);
                return this;
            } catch (java.lang.Throwable th) {
                java.lang.Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (obj instanceof com.appsflyer.internal.AFg1gSDK) {
            ((com.appsflyer.internal.AFg1gSDK) obj).getRevenue(this);
            return this;
        }
        getMonetizationNetwork();
        if (obj == null || (obj instanceof java.lang.Boolean) || obj == com.appsflyer.internal.AFg1gSDK.getRevenue) {
            this.getMediationNetwork.append(obj);
            return this;
        }
        if (obj instanceof java.lang.Number) {
            this.getMediationNetwork.append(com.appsflyer.internal.AFg1gSDK.getMediationNetwork((java.lang.Number) obj));
            return this;
        }
        getCurrencyIso4217Code(obj.toString());
        return this;
    }

    public final java.lang.String toString() {
        if (this.getMediationNetwork.length() == 0) {
            return null;
        }
        return this.getMediationNetwork.toString();
    }

    private com.appsflyer.internal.AFg1dSDK.AFa1uSDK getMediationNetwork() throws com.appsflyer.internal.AFg1jSDK {
        if (!this.AFAdRevenueData.isEmpty()) {
            return this.AFAdRevenueData.get(r0.size() - 1);
        }
        throw new com.appsflyer.internal.AFg1jSDK("Nesting problem");
    }

    private void getMonetizationNetwork() throws com.appsflyer.internal.AFg1jSDK {
        if (this.AFAdRevenueData.isEmpty()) {
            return;
        }
        com.appsflyer.internal.AFg1dSDK.AFa1uSDK mediationNetwork = getMediationNetwork();
        if (mediationNetwork == com.appsflyer.internal.AFg1dSDK.AFa1uSDK.EMPTY_ARRAY) {
            com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK = com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NONEMPTY_ARRAY;
            this.AFAdRevenueData.set(r1.size() - 1, aFa1uSDK);
        } else {
            if (mediationNetwork == com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NONEMPTY_ARRAY) {
                this.getMediationNetwork.append(',');
                return;
            }
            if (mediationNetwork == com.appsflyer.internal.AFg1dSDK.AFa1uSDK.DANGLING_KEY) {
                this.getMediationNetwork.append(":");
                com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK2 = com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NONEMPTY_OBJECT;
                this.AFAdRevenueData.set(r1.size() - 1, aFa1uSDK2);
                return;
            }
            if (mediationNetwork != com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NULL) {
                throw new com.appsflyer.internal.AFg1jSDK("Nesting problem");
            }
        }
    }

    final void getCurrencyIso4217Code() throws com.appsflyer.internal.AFg1jSDK {
        com.appsflyer.internal.AFg1dSDK.AFa1uSDK mediationNetwork = getMediationNetwork();
        if (mediationNetwork == com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NONEMPTY_OBJECT) {
            this.getMediationNetwork.append(',');
        } else if (mediationNetwork != com.appsflyer.internal.AFg1dSDK.AFa1uSDK.EMPTY_OBJECT) {
            throw new com.appsflyer.internal.AFg1jSDK("Nesting problem");
        }
        com.appsflyer.internal.AFg1dSDK.AFa1uSDK aFa1uSDK = com.appsflyer.internal.AFg1dSDK.AFa1uSDK.DANGLING_KEY;
        this.AFAdRevenueData.set(r1.size() - 1, aFa1uSDK);
    }
}
