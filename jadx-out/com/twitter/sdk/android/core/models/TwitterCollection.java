package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TwitterCollection {

    @com.google.gson.annotations.SerializedName("objects")
    public final com.twitter.sdk.android.core.models.TwitterCollection.Content contents;

    @com.google.gson.annotations.SerializedName("response")
    public final com.twitter.sdk.android.core.models.TwitterCollection.Metadata metadata;

    public static final class Content {

        @com.google.gson.annotations.SerializedName("tweets")
        public final java.util.Map<java.lang.Long, com.twitter.sdk.android.core.models.Tweet> tweetMap;

        @com.google.gson.annotations.SerializedName("users")
        public final java.util.Map<java.lang.Long, com.twitter.sdk.android.core.models.User> userMap;

        public Content(java.util.Map<java.lang.Long, com.twitter.sdk.android.core.models.Tweet> map, java.util.Map<java.lang.Long, com.twitter.sdk.android.core.models.User> map2) {
            this.tweetMap = com.twitter.sdk.android.core.models.ModelUtils.getSafeMap(map);
            this.userMap = com.twitter.sdk.android.core.models.ModelUtils.getSafeMap(map2);
        }
    }

    public static final class Metadata {

        @com.google.gson.annotations.SerializedName("position")
        public final com.twitter.sdk.android.core.models.TwitterCollection.Metadata.Position position;

        @com.google.gson.annotations.SerializedName("timeline_id")
        public final java.lang.String timelineId;

        @com.google.gson.annotations.SerializedName("timeline")
        public final java.util.List<com.twitter.sdk.android.core.models.TwitterCollection.TimelineItem> timelineItems;

        public static final class Position {

            @com.google.gson.annotations.SerializedName("max_position")
            public final java.lang.Long maxPosition;

            @com.google.gson.annotations.SerializedName("min_position")
            public final java.lang.Long minPosition;

            public Position(java.lang.Long l9, java.lang.Long l10) {
                this.maxPosition = l9;
                this.minPosition = l10;
            }
        }

        public Metadata(java.lang.String str, com.twitter.sdk.android.core.models.TwitterCollection.Metadata.Position position, java.util.List<com.twitter.sdk.android.core.models.TwitterCollection.TimelineItem> list) {
            this.timelineId = str;
            this.position = position;
            this.timelineItems = list;
        }
    }

    public static class TimelineItem {

        @com.google.gson.annotations.SerializedName("tweet")
        public final com.twitter.sdk.android.core.models.TwitterCollection.TimelineItem.TweetItem tweetItem;

        public static final class TweetItem {

            @com.google.gson.annotations.SerializedName("id")
            public final java.lang.Long id;

            public TweetItem(java.lang.Long l9) {
                this.id = l9;
            }
        }

        public TimelineItem(com.twitter.sdk.android.core.models.TwitterCollection.TimelineItem.TweetItem tweetItem) {
            this.tweetItem = tweetItem;
        }
    }

    public TwitterCollection(com.twitter.sdk.android.core.models.TwitterCollection.Content content, com.twitter.sdk.android.core.models.TwitterCollection.Metadata metadata) {
        this.contents = content;
        this.metadata = metadata;
    }
}
