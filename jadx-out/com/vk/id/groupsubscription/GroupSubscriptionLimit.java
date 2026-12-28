package com.vk.id.groupsubscription;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class GroupSubscriptionLimit {
    private final int maxSubscriptionsToShow;
    private final int periodInDays;

    public GroupSubscriptionLimit(int i9, int i10) {
        this.maxSubscriptionsToShow = i9;
        this.periodInDays = i10;
    }

    public final int getMaxSubscriptionsToShow() {
        return this.maxSubscriptionsToShow;
    }

    public final int getPeriodInDays() {
        return this.periodInDays;
    }

    public /* synthetic */ GroupSubscriptionLimit(int i9, int i10, int i11, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 2 : i9, (i11 & 2) != 0 ? 30 : i10);
    }
}
