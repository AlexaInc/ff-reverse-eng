package com.twitter.sdk.android.core.models;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes3.dex */
public class TweetContent {

    @com.google.gson.annotations.SerializedName("media")
    public final com.twitter.sdk.android.core.models.TweetContent.AttachedMedia media;

    @com.google.gson.annotations.SerializedName("text")
    public final java.lang.String text;

    @androidx.annotation.Keep
    public static class AttachedMedia {

        @com.google.gson.annotations.SerializedName("media_ids")
        public final java.util.List<java.lang.String> mediaIds;

        @com.google.gson.annotations.SerializedName("tagged_user_ids")
        public final java.util.List<java.lang.String> taggedUserIds;

        public AttachedMedia(java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2) {
            this.mediaIds = list;
            this.taggedUserIds = list2;
        }
    }

    public TweetContent(java.lang.String str, java.lang.String str2) {
        this.text = str;
        if (android.text.TextUtils.isEmpty(str2)) {
            this.media = null;
        } else {
            this.media = new com.twitter.sdk.android.core.models.TweetContent.AttachedMedia(java.util.Collections.singletonList(str2), null);
        }
    }
}
