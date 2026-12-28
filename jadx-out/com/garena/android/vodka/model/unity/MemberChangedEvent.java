package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class MemberChangedEvent {

    @org.jetbrains.annotations.NotNull
    private java.lang.String channelID;
    private int eventType;

    @org.jetbrains.annotations.NotNull
    private com.garena.android.vodka.model.unity.MemberInfo member;

    public MemberChangedEvent(@org.jetbrains.annotations.NotNull java.lang.String channelID, @org.jetbrains.annotations.NotNull com.garena.android.vodka.model.unity.MemberInfo member, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelID, "channelID");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(member, "member");
        this.channelID = channelID;
        this.member = member;
        this.eventType = i9;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getChannelID() {
        return this.channelID;
    }

    public final int getEventType() {
        return this.eventType;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.MemberInfo getMember() {
        return this.member;
    }

    public final void setChannelID(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelID = str;
    }

    public final void setEventType(int i9) {
        this.eventType = i9;
    }

    public final void setMember(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.unity.MemberInfo memberInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(memberInfo, "<set-?>");
        this.member = memberInfo;
    }

    public /* synthetic */ MemberChangedEvent(java.lang.String str, com.garena.android.vodka.model.unity.MemberInfo memberInfo, int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, memberInfo, i9);
    }
}
