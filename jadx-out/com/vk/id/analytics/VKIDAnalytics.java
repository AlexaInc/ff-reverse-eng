package com.vk.id.analytics;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKIDAnalytics {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.analytics.VKIDAnalytics.Trackers Trackers = new com.vk.id.analytics.VKIDAnalytics.Trackers(null);

    @org.jetbrains.annotations.NotNull
    private static final java.util.ArrayList<com.vk.id.analytics.VKIDAnalytics.Tracker> trackers = new java.util.ArrayList<>();

    @org.jetbrains.annotations.NotNull
    private static volatile com.vk.id.analytics.VKIDAnalytics.Tracker[] trackersArray = new com.vk.id.analytics.VKIDAnalytics.Tracker[0];

    @kotlin.Metadata
    public interface Tracker {

        @kotlin.Metadata
        public static final class DefaultImpls {
            public static void trackEvent(@org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.Tracker tracker, @org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... params) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
                tracker.trackEvent(null, name, (com.vk.id.analytics.VKIDAnalytics.EventParam[]) java.util.Arrays.copyOf(params, params.length));
            }
        }

        void trackEvent(java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... eventParamArr);
    }

    @kotlin.Metadata
    public static final class Trackers implements com.vk.id.analytics.VKIDAnalytics.Tracker {
        public /* synthetic */ Trackers(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void addTracker(@org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.Tracker tracker) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tracker, "tracker");
            if (com.vk.id.analytics.VKIDAnalytics.trackers.contains(tracker)) {
                return;
            }
            if (tracker == this) {
                throw new java.lang.IllegalArgumentException("Cannot add VKIDAnalytics into itself.");
            }
            synchronized (com.vk.id.analytics.VKIDAnalytics.trackers) {
                com.vk.id.analytics.VKIDAnalytics.trackers.add(tracker);
                com.vk.id.analytics.VKIDAnalytics.trackersArray = (com.vk.id.analytics.VKIDAnalytics.Tracker[]) com.vk.id.analytics.VKIDAnalytics.trackers.toArray(new com.vk.id.analytics.VKIDAnalytics.Tracker[0]);
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }

        public final void removeTracker(@org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.Tracker tracker) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tracker, "tracker");
            synchronized (com.vk.id.analytics.VKIDAnalytics.trackers) {
                com.vk.id.analytics.VKIDAnalytics.trackers.remove(tracker);
                com.vk.id.analytics.VKIDAnalytics.trackersArray = (com.vk.id.analytics.VKIDAnalytics.Tracker[]) com.vk.id.analytics.VKIDAnalytics.trackers.toArray(new com.vk.id.analytics.VKIDAnalytics.Tracker[0]);
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }

        public void trackEvent(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... eventParamArr) {
            com.vk.id.analytics.VKIDAnalytics.Tracker.DefaultImpls.trackEvent(this, str, eventParamArr);
        }

        private Trackers() {
        }

        @Override // com.vk.id.analytics.VKIDAnalytics.Tracker
        public void trackEvent(java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... params) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
            for (com.vk.id.analytics.VKIDAnalytics.Tracker tracker : com.vk.id.analytics.VKIDAnalytics.trackersArray) {
                tracker.trackEvent(str, name, (com.vk.id.analytics.VKIDAnalytics.EventParam[]) java.util.Arrays.copyOf(params, params.length));
            }
        }
    }

    @kotlin.Metadata
    public static final class EventParam {
        private final java.lang.Integer intValue;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String name;
        private final java.lang.String strValue;

        public EventParam(@org.jetbrains.annotations.NotNull java.lang.String name, java.lang.String str, java.lang.Integer num) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.strValue = str;
            this.intValue = num;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.analytics.VKIDAnalytics.EventParam)) {
                return false;
            }
            com.vk.id.analytics.VKIDAnalytics.EventParam eventParam = (com.vk.id.analytics.VKIDAnalytics.EventParam) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.name, eventParam.name) && kotlin.jvm.internal.Intrinsics.a(this.strValue, eventParam.strValue) && kotlin.jvm.internal.Intrinsics.a(this.intValue, eventParam.intValue);
        }

        public final java.lang.Integer getIntValue() {
            return this.intValue;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getStrValue() {
            return this.strValue;
        }

        public int hashCode() {
            int hashCode = this.name.hashCode() * 31;
            java.lang.String str = this.strValue;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            java.lang.Integer num = this.intValue;
            return hashCode2 + (num != null ? num.hashCode() : 0);
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "EventParam(name=" + this.name + ", strValue=" + this.strValue + ", intValue=" + this.intValue + ")";
        }

        public /* synthetic */ EventParam(java.lang.String str, java.lang.String str2, java.lang.Integer num, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i9 & 2) != 0 ? null : str2, (i9 & 4) != 0 ? null : num);
        }
    }
}
