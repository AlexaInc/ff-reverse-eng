package com.garena.android.vodka.model.unity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class JoinChannelResult extends BaseResult {

    @NotNull
    private ChannelInfo channelInfo;

    @NotNull
    private List<? extends MemberInfo> members;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinChannelResult(@NotNull ChannelInfo channelInfo, @NotNull List<? extends MemberInfo> list) {
        super(0, null, 3, null);
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(list, "members");
        this.channelInfo = channelInfo;
        this.members = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JoinChannelResult copy$default(JoinChannelResult joinChannelResult, ChannelInfo channelInfo, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            channelInfo = joinChannelResult.channelInfo;
        }
        if ((i5 & 2) != 0) {
            list = joinChannelResult.members;
        }
        return joinChannelResult.copy(channelInfo, list);
    }

    @NotNull
    public final ChannelInfo component1() {
        return this.channelInfo;
    }

    @NotNull
    public final List<MemberInfo> component2() {
        return this.members;
    }

    @NotNull
    public final JoinChannelResult copy(@NotNull ChannelInfo channelInfo, @NotNull List<? extends MemberInfo> list) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(list, "members");
        return new JoinChannelResult(channelInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinChannelResult)) {
            return false;
        }
        JoinChannelResult joinChannelResult = (JoinChannelResult) obj;
        return Intrinsics.a(this.channelInfo, joinChannelResult.channelInfo) && Intrinsics.a(this.members, joinChannelResult.members);
    }

    @NotNull
    public final ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    @NotNull
    public final List<MemberInfo> getMembers() {
        return this.members;
    }

    public int hashCode() {
        return (this.channelInfo.hashCode() * 31) + this.members.hashCode();
    }

    public final void setChannelInfo(@NotNull ChannelInfo channelInfo) {
        Intrinsics.checkNotNullParameter(channelInfo, "<set-?>");
        this.channelInfo = channelInfo;
    }

    public final void setMembers(@NotNull List<? extends MemberInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.members = list;
    }

    @NotNull
    public String toString() {
        return "JoinChannelResult(channelInfo=" + this.channelInfo + ", members=" + this.members + ")";
    }
}
