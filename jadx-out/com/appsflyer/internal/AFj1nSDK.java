package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1nSDK implements android.hardware.SensorEventListener {

    @androidx.annotation.NonNull
    private final java.lang.String AFAdRevenueData;

    @androidx.annotation.NonNull
    private final java.util.concurrent.Executor component1;
    private long component3;
    private double getCurrencyIso4217Code;

    @androidx.annotation.NonNull
    private final java.lang.String getMediationNetwork;
    private final int getMonetizationNetwork;
    private final int getRevenue;
    private final float[][] component2 = new float[2][];
    private final long[] areAllFieldsValid = new long[2];

    AFj1nSDK(android.hardware.Sensor sensor, @androidx.annotation.NonNull java.util.concurrent.ExecutorService executorService) {
        int type = sensor.getType();
        this.getRevenue = type;
        java.lang.String name = sensor.getName();
        name = name == null ? "" : name;
        this.AFAdRevenueData = name;
        java.lang.String vendor = sensor.getVendor();
        java.lang.String str = vendor != null ? vendor : "";
        this.getMediationNetwork = str;
        this.getMonetizationNetwork = ((((type + 31) * 31) + name.hashCode()) * 31) + str.hashCode();
        this.component1 = executorService;
    }

    @androidx.annotation.NonNull
    private java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData() {
        j$.util.concurrent.ConcurrentHashMap concurrentHashMap = new j$.util.concurrent.ConcurrentHashMap(7);
        concurrentHashMap.put("sT", java.lang.Integer.valueOf(this.getRevenue));
        concurrentHashMap.put("sN", this.AFAdRevenueData);
        concurrentHashMap.put("sV", this.getMediationNetwork);
        float[] fArr = this.component2[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", getMediationNetwork(fArr));
        }
        float[] fArr2 = this.component2[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", getMediationNetwork(fArr2));
        }
        return concurrentHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F_, reason: merged with bridge method [inline-methods] */
    public void G_(android.hardware.SensorEvent sensorEvent) {
        long j9 = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        float[][] fArr2 = this.component2;
        float[] fArr3 = fArr2[0];
        if (fArr3 == null) {
            fArr2[0] = java.util.Arrays.copyOf(fArr, fArr.length);
            this.areAllFieldsValid[0] = currentTimeMillis;
            return;
        }
        float[] fArr4 = fArr2[1];
        if (fArr4 == null) {
            float[] copyOf = java.util.Arrays.copyOf(fArr, fArr.length);
            this.component2[1] = copyOf;
            this.areAllFieldsValid[1] = currentTimeMillis;
            this.getCurrencyIso4217Code = getMonetizationNetwork(fArr3, copyOf);
            return;
        }
        if (50000000 <= j9 - this.component3) {
            this.component3 = j9;
            if (java.util.Arrays.equals(fArr4, fArr)) {
                this.areAllFieldsValid[1] = currentTimeMillis;
                return;
            }
            double monetizationNetwork = getMonetizationNetwork(fArr3, fArr);
            if (monetizationNetwork > this.getCurrencyIso4217Code) {
                this.component2[1] = java.util.Arrays.copyOf(fArr, fArr.length);
                this.areAllFieldsValid[1] = currentTimeMillis;
                this.getCurrencyIso4217Code = monetizationNetwork;
            }
        }
    }

    @androidx.annotation.NonNull
    private static java.util.List<java.lang.Float> getMediationNetwork(@androidx.annotation.NonNull float[] fArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(fArr.length);
        for (float f9 : fArr) {
            arrayList.add(java.lang.Float.valueOf(f9));
        }
        return arrayList;
    }

    private static double getMonetizationNetwork(@androidx.annotation.NonNull float[] fArr, @androidx.annotation.NonNull float[] fArr2) {
        int min = java.lang.Math.min(fArr.length, fArr2.length);
        double d9 = 0.0d;
        for (int i9 = 0; i9 < min; i9++) {
            d9 += java.lang.StrictMath.pow(fArr[i9] - fArr2[i9], 2.0d);
        }
        return java.lang.Math.sqrt(d9);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFj1nSDK)) {
            return false;
        }
        com.appsflyer.internal.AFj1nSDK aFj1nSDK = (com.appsflyer.internal.AFj1nSDK) obj;
        return getMediationNetwork(aFj1nSDK.getRevenue, aFj1nSDK.AFAdRevenueData, aFj1nSDK.getMediationNetwork);
    }

    final void getCurrencyIso4217Code(@androidx.annotation.NonNull java.util.Map<com.appsflyer.internal.AFj1nSDK, java.util.Map<java.lang.String, java.lang.Object>> map, boolean z9) {
        if (!getMediationNetwork()) {
            if (map.containsKey(this)) {
                return;
            }
            map.put(this, AFAdRevenueData());
            return;
        }
        map.put(this, AFAdRevenueData());
        if (z9) {
            int length = this.component2.length;
            for (int i9 = 0; i9 < length; i9++) {
                this.component2[i9] = null;
            }
            int length2 = this.areAllFieldsValid.length;
            for (int i10 = 0; i10 < length2; i10++) {
                this.areAllFieldsValid[i10] = 0;
            }
            this.getCurrencyIso4217Code = 0.0d;
            this.component3 = 0L;
        }
    }

    public final int hashCode() {
        return this.getMonetizationNetwork;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(android.hardware.Sensor sensor, int i9) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(final android.hardware.SensorEvent sensorEvent) {
        if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            this.component1.execute(new java.lang.Runnable() { // from class: com.appsflyer.internal.F
                @Override // java.lang.Runnable
                public final void run() {
                    com.appsflyer.internal.AFj1nSDK.this.G_(sensorEvent);
                }
            });
        } else {
            G_(sensorEvent);
        }
    }

    private boolean getMediationNetwork(int i9, @androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String str2) {
        return this.getRevenue == i9 && this.AFAdRevenueData.equals(str) && this.getMediationNetwork.equals(str2);
    }

    private boolean getMediationNetwork() {
        return this.component2[0] != null;
    }
}
