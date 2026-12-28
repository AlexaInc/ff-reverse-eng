package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Coordinates {
    public static final int INDEX_LATITUDE = 1;
    public static final int INDEX_LONGITUDE = 0;

    @com.google.gson.annotations.SerializedName("coordinates")
    public final java.util.List<java.lang.Double> coordinates;

    @com.google.gson.annotations.SerializedName("type")
    public final java.lang.String type;

    public Coordinates(java.lang.Double d9, java.lang.Double d10, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList(2);
        arrayList.add(0, d9);
        arrayList.add(1, d10);
        this.coordinates = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(arrayList);
        this.type = str;
    }

    public java.lang.Double getLatitude() {
        return this.coordinates.get(1);
    }

    public java.lang.Double getLongitude() {
        return this.coordinates.get(0);
    }
}
