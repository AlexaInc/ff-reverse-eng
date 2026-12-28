package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class UserEntities {

    @com.google.gson.annotations.SerializedName("description")
    public final com.twitter.sdk.android.core.models.UserEntities.UrlEntities description;

    @com.google.gson.annotations.SerializedName("url")
    public final com.twitter.sdk.android.core.models.UserEntities.UrlEntities url;

    public static class UrlEntities {

        @com.google.gson.annotations.SerializedName("urls")
        public final java.util.List<com.twitter.sdk.android.core.models.UrlEntity> urls;

        private UrlEntities() {
            this(null);
        }

        public UrlEntities(java.util.List<com.twitter.sdk.android.core.models.UrlEntity> list) {
            this.urls = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        }
    }

    public UserEntities(com.twitter.sdk.android.core.models.UserEntities.UrlEntities urlEntities, com.twitter.sdk.android.core.models.UserEntities.UrlEntities urlEntities2) {
        this.url = urlEntities;
        this.description = urlEntities2;
    }
}
