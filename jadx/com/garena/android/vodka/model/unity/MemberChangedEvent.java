package com.garena.android.vodka.model.unity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class MemberChangedEvent {

    @NotNull
    private String channelID;
    private int eventType;

    @NotNull
    private MemberInfo member;

    public MemberChangedEvent(@NotNull String str, @NotNull MemberInfo memberInfo, int i5) {
        Intrinsics.checkNotNullParameter(str, "channelID");
        Intrinsics.checkNotNullParameter(memberInfo, "member");
        this.channelID = str;
        this.member = memberInfo;
        this.eventType = i5;
    }

    @NotNull
    public final String getChannelID() {
        return this.channelID;
    }

    public final int getEventType() {
        return this.eventType;
    }

    @NotNull
    public final MemberInfo getMember() {
        return this.member;
    }

    public final void setChannelID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelID = str;
    }

    public final void setEventType(int i5) {
        this.eventType = i5;
    }

    public final void setMember(@NotNull MemberInfo memberInfo) {
        Intrinsics.checkNotNullParameter(memberInfo, "<set-?>");
        this.member = memberInfo;
    }

    public /* synthetic */ MemberChangedEvent(String str, MemberInfo memberInfo, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, memberInfo, i5);
    }
}
