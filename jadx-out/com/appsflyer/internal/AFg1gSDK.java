package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1gSDK {
    private final java.util.LinkedHashMap<java.lang.String, java.lang.Object> getMediationNetwork;
    public static final java.lang.Object getRevenue = new java.lang.Object() { // from class: com.appsflyer.internal.AFg1gSDK.1
        public final boolean equals(java.lang.Object obj) {
            return obj == this || obj == null;
        }

        public final int hashCode() {
            return 0;
        }

        public final java.lang.String toString() {
            return "null";
        }
    };
    private static final java.lang.Double getMonetizationNetwork = java.lang.Double.valueOf(-0.0d);

    public AFg1gSDK() {
        this.getMediationNetwork = new java.util.LinkedHashMap<>();
    }

    static java.lang.String getMediationNetwork(java.lang.Number number) throws com.appsflyer.internal.AFg1jSDK {
        if (number == null) {
            throw new com.appsflyer.internal.AFg1jSDK("Number must be non-null");
        }
        double doubleValue = number.doubleValue();
        try {
            java.lang.Object[] objArr = {java.lang.Double.valueOf(doubleValue)};
            java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
            java.lang.Object obj = map.get(-1755342830);
            if (obj == null) {
                obj = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(android.view.KeyEvent.normalizeMetaState(0) + 285, (char) (33655 - (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16)), 36 - (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16))).getDeclaredMethod("getMonetizationNetwork", java.lang.Double.TYPE);
                map.put(-1755342830, obj);
            }
            ((java.lang.Double) ((java.lang.reflect.Method) obj).invoke(null, objArr)).getClass();
            if (number.equals(getMonetizationNetwork)) {
                return "-0";
            }
            long longValue = number.longValue();
            return doubleValue == ((double) longValue) ? java.lang.Long.toString(longValue) : number.toString();
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public final com.appsflyer.internal.AFg1gSDK getRevenue(java.lang.String str, java.lang.Object obj) throws com.appsflyer.internal.AFg1jSDK {
        if (obj == null) {
            this.getMediationNetwork.remove(str);
            return this;
        }
        if (obj instanceof java.lang.Number) {
            try {
                java.lang.Object[] objArr = {java.lang.Double.valueOf(((java.lang.Number) obj).doubleValue())};
                java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
                java.lang.Object obj2 = map.get(-1755342830);
                if (obj2 == null) {
                    obj2 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(android.text.AndroidCharacter.getMirror('0') + 237, (char) ((android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 33655), 36 - android.text.TextUtils.indexOf("", ""))).getMethod("getMonetizationNetwork", java.lang.Double.TYPE);
                    map.put(-1755342830, obj2);
                }
                ((java.lang.Double) ((java.lang.reflect.Method) obj2).invoke(null, objArr)).getClass();
            } catch (java.lang.Throwable th) {
                java.lang.Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        java.util.LinkedHashMap<java.lang.String, java.lang.Object> linkedHashMap = this.getMediationNetwork;
        if (str == null) {
            throw new com.appsflyer.internal.AFg1jSDK("Names must be non-null");
        }
        linkedHashMap.put(str, obj);
        return this;
    }

    public final java.lang.String toString() {
        try {
            com.appsflyer.internal.AFg1dSDK aFg1dSDK = new com.appsflyer.internal.AFg1dSDK();
            getRevenue(aFg1dSDK);
            return aFg1dSDK.toString();
        } catch (com.appsflyer.internal.AFg1jSDK unused) {
            return null;
        }
    }

    public AFg1gSDK(java.util.Map map) {
        this();
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            if (str != null) {
                this.getMediationNetwork.put(str, getMediationNetwork(entry.getValue()));
            } else {
                throw new java.lang.NullPointerException("key == null");
            }
        }
    }

    final void getRevenue(com.appsflyer.internal.AFg1dSDK aFg1dSDK) throws com.appsflyer.internal.AFg1jSDK {
        aFg1dSDK.AFAdRevenueData(com.appsflyer.internal.AFg1dSDK.AFa1uSDK.EMPTY_OBJECT, "{");
        for (java.util.Map.Entry<java.lang.String, java.lang.Object> entry : this.getMediationNetwork.entrySet()) {
            java.lang.String key = entry.getKey();
            if (key != null) {
                aFg1dSDK.getCurrencyIso4217Code();
                aFg1dSDK.getCurrencyIso4217Code(key);
                aFg1dSDK.getMonetizationNetwork(entry.getValue());
            } else {
                throw new com.appsflyer.internal.AFg1jSDK("Names must be non-null");
            }
        }
        aFg1dSDK.getMediationNetwork(com.appsflyer.internal.AFg1dSDK.AFa1uSDK.EMPTY_OBJECT, com.appsflyer.internal.AFg1dSDK.AFa1uSDK.NONEMPTY_OBJECT, "}");
    }

    private AFg1gSDK(java.lang.Object obj) throws com.appsflyer.internal.AFg1jSDK {
        try {
            java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
            java.lang.Object obj2 = map.get(953122140);
            if (obj2 == null) {
                obj2 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData((android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 357, (char) (android.view.ViewConfiguration.getScrollBarSize() >> 8), android.text.TextUtils.getTrimmedLength("") + 36)).getDeclaredMethod("getMediationNetwork", null);
                map.put(953122140, obj2);
            }
            java.lang.Object invoke = ((java.lang.reflect.Method) obj2).invoke(obj, null);
            if (invoke instanceof com.appsflyer.internal.AFg1gSDK) {
                this.getMediationNetwork = ((com.appsflyer.internal.AFg1gSDK) invoke).getMediationNetwork;
                return;
            }
            java.lang.Object[] objArr = {invoke, "AFJsonObject"};
            java.lang.Object obj3 = map.get(-362099263);
            if (obj3 == null) {
                obj3 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(285 - (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (33655 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16)), 35 - android.graphics.ImageFormat.getBitsPerPixel(0))).getDeclaredMethod("getMediationNetwork", java.lang.Object.class, java.lang.String.class);
                map.put(-362099263, obj3);
            }
            throw ((java.lang.Throwable) ((java.lang.reflect.Method) obj3).invoke(null, objArr));
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public static java.lang.Object getMediationNetwork(java.lang.Object obj) {
        if (obj == null) {
            return getRevenue;
        }
        if (((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData((android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 321, (char) (android.text.TextUtils.indexOf("", "", 0) + 56708), 36 - (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)))).isInstance(obj) || (obj instanceof com.appsflyer.internal.AFg1gSDK)) {
            return obj;
        }
        if (obj instanceof org.json.JSONArray) {
            try {
                java.lang.Object[] objArr = {obj.toString()};
                java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
                java.lang.Object obj2 = map.get(-2136715534);
                if (obj2 == null) {
                    obj2 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(android.widget.ExpandableListView.getPackedPositionType(0L) + 321, (char) (56708 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), android.graphics.Color.rgb(0, 0, 0) + 16777252)).getDeclaredConstructor(java.lang.String.class);
                    map.put(-2136715534, obj2);
                }
                obj = ((java.lang.reflect.Constructor) obj2).newInstance(objArr);
                return obj;
            } catch (java.lang.Throwable th) {
                java.lang.Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (obj instanceof org.json.JSONObject) {
            return new com.appsflyer.internal.AFg1gSDK(obj.toString());
        }
        if (obj.equals(getRevenue)) {
            return obj;
        }
        if (obj instanceof java.util.Collection) {
            try {
                java.lang.Object[] objArr2 = {(java.util.Collection) obj};
                java.util.Map map2 = com.appsflyer.internal.AFa1jSDK.unregisterClient;
                java.lang.Object obj3 = map2.get(-1441240789);
                if (obj3 == null) {
                    obj3 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(322 - (android.os.SystemClock.elapsedRealtime() > 0L ? 1 : (android.os.SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (56708 - android.text.TextUtils.getOffsetBefore("", 0)), 36 - android.view.KeyEvent.keyCodeFromString(""))).getDeclaredConstructor(java.util.Collection.class);
                    map2.put(-1441240789, obj3);
                }
                return ((java.lang.reflect.Constructor) obj3).newInstance(objArr2);
            } catch (java.lang.Throwable th2) {
                java.lang.Throwable cause2 = th2.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th2;
            }
        }
        if (obj.getClass().isArray()) {
            try {
                java.lang.Object[] objArr3 = {obj};
                java.util.Map map3 = com.appsflyer.internal.AFa1jSDK.unregisterClient;
                java.lang.Object obj4 = map3.get(453738144);
                if (obj4 == null) {
                    obj4 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(320 - android.widget.ExpandableListView.getPackedPositionChild(0L), (char) (56708 - android.text.TextUtils.getOffsetBefore("", 0)), 36 - android.view.View.combineMeasuredStates(0, 0))).getDeclaredConstructor(java.lang.Object.class);
                    map3.put(453738144, obj4);
                }
                return ((java.lang.reflect.Constructor) obj4).newInstance(objArr3);
            } catch (java.lang.Throwable th3) {
                java.lang.Throwable cause3 = th3.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th3;
            }
        }
        if (obj instanceof java.util.Map) {
            return new com.appsflyer.internal.AFg1gSDK((java.util.Map) obj);
        }
        if ((obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Byte) || (obj instanceof java.lang.Character) || (obj instanceof java.lang.Double) || (obj instanceof java.lang.Float) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.String)) {
            return obj;
        }
        if (obj.getClass().getPackage().getName().startsWith("java.")) {
            return obj.toString();
        }
        return null;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private AFg1gSDK(java.lang.String r8) throws com.appsflyer.internal.AFg1jSDK {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L52
            r2[r0] = r8     // Catch: java.lang.Throwable -> L52
            java.util.Map r8 = com.appsflyer.internal.AFa1jSDK.unregisterClient     // Catch: java.lang.Throwable -> L52
            r3 = 932770076(0x3798f11c, float:1.8232087E-5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L52
            java.lang.Object r4 = r8.get(r4)     // Catch: java.lang.Throwable -> L52
            if (r4 == 0) goto L16
            goto L48
        L16:
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch: java.lang.Throwable -> L52
            int r4 = r4 >> 16
            int r4 = r4 + 357
            java.lang.String r5 = ""
            r6 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r5, r6)     // Catch: java.lang.Throwable -> L52
            int r5 = (-1) - r5
            char r5 = (char) r5     // Catch: java.lang.Throwable -> L52
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch: java.lang.Throwable -> L52
            int r6 = r6 >> 8
            int r6 = 36 - r6
            java.lang.Object r4 = com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(r4, r5, r6)     // Catch: java.lang.Throwable -> L52
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Throwable -> L52
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L52
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r1[r0] = r5     // Catch: java.lang.Throwable -> L52
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L52
            r8.put(r0, r4)     // Catch: java.lang.Throwable -> L52
        L48:
            java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4     // Catch: java.lang.Throwable -> L52
            java.lang.Object r8 = r4.newInstance(r2)     // Catch: java.lang.Throwable -> L52
            r7.<init>(r8)
            return
        L52:
            r8 = move-exception
            java.lang.Throwable r0 = r8.getCause()
            if (r0 == 0) goto L5a
            throw r0
        L5a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1gSDK.<init>(java.lang.String):void");
    }
}
