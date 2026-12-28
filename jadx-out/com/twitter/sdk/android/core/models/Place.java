package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Place {

    @com.google.gson.annotations.SerializedName("attributes")
    public final java.util.Map<java.lang.String, java.lang.String> attributes;

    @com.google.gson.annotations.SerializedName("bounding_box")
    public final com.twitter.sdk.android.core.models.Place.BoundingBox boundingBox;

    @com.google.gson.annotations.SerializedName(com.appsflyer.AdRevenueScheme.COUNTRY)
    public final java.lang.String country;

    @com.google.gson.annotations.SerializedName("country_code")
    public final java.lang.String countryCode;

    @com.google.gson.annotations.SerializedName("full_name")
    public final java.lang.String fullName;

    @com.google.gson.annotations.SerializedName("id")
    public final java.lang.String id;

    @com.google.gson.annotations.SerializedName("name")
    public final java.lang.String name;

    @com.google.gson.annotations.SerializedName("place_type")
    public final java.lang.String placeType;

    @com.google.gson.annotations.SerializedName("url")
    public final java.lang.String url;

    public static class BoundingBox {

        @com.google.gson.annotations.SerializedName("coordinates")
        public final java.util.List<java.util.List<java.util.List<java.lang.Double>>> coordinates;

        @com.google.gson.annotations.SerializedName("type")
        public final java.lang.String type;

        private BoundingBox() {
            this(null, null);
        }

        public BoundingBox(java.util.List<java.util.List<java.util.List<java.lang.Double>>> list, java.lang.String str) {
            this.coordinates = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
            this.type = str;
        }
    }

    public Place(java.util.Map<java.lang.String, java.lang.String> map, com.twitter.sdk.android.core.models.Place.BoundingBox boundingBox, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
        this.attributes = com.twitter.sdk.android.core.models.ModelUtils.getSafeMap(map);
        this.boundingBox = boundingBox;
        this.country = str;
        this.countryCode = str2;
        this.fullName = str3;
        this.id = str4;
        this.name = str5;
        this.placeType = str6;
        this.url = str7;
    }
}
