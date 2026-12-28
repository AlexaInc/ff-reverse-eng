package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class JoinChannelResult extends com.garena.android.vodka.model.unity.BaseResult {

    @org.jetbrains.annotations.NotNull
    private com.garena.android.vodka.model.unity.ChannelInfo channelInfo;

    @org.jetbrains.annotations.NotNull
    private java.util.List<? extends com.garena.android.vodka.model.unity.MemberInfo> members;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinChannelResult(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.unity.ChannelInfo channelInfo, @org.jetbrains.annotations.NotNull java.util.List<? extends com.garena.android.vodka.model.unity.MemberInfo> members) {
        super(0, null, 3, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(members, "members");
        this.channelInfo = channelInfo;
        this.members = members;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.garena.android.vodka.model.unity.JoinChannelResult copy$default(com.garena.android.vodka.model.unity.JoinChannelResult joinChannelResult, com.garena.android.vodka.model.unity.ChannelInfo channelInfo, java.util.List list, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            channelInfo = joinChannelResult.channelInfo;
        }
        if ((i9 & 2) != 0) {
            list = joinChannelResult.members;
        }
        return joinChannelResult.copy(channelInfo, list);
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.ChannelInfo component1() {
        return this.channelInfo;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.garena.android.vodka.model.unity.MemberInfo> component2() {
        return this.members;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.JoinChannelResult copy(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.unity.ChannelInfo channelInfo, @org.jetbrains.annotations.NotNull java.util.List<? extends com.garena.android.vodka.model.unity.MemberInfo> members) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(members, "members");
        return new com.garena.android.vodka.model.unity.JoinChannelResult(channelInfo, members);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.unity.JoinChannelResult)) {
            return false;
        }
        com.garena.android.vodka.model.unity.JoinChannelResult joinChannelResult = (com.garena.android.vodka.model.unity.JoinChannelResult) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.channelInfo, joinChannelResult.channelInfo) && kotlin.jvm.internal.Intrinsics.a(this.members, joinChannelResult.members);
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.garena.android.vodka.model.unity.MemberInfo> getMembers() {
        return this.members;
    }

    public int hashCode() {
        return (this.channelInfo.hashCode() * 31) + this.members.hashCode();
    }

    public final void setChannelInfo(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.unity.ChannelInfo channelInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelInfo, "<set-?>");
        this.channelInfo = channelInfo;
    }

    public final void setMembers(@org.jetbrains.annotations.NotNull java.util.List<? extends com.garena.android.vodka.model.unity.MemberInfo> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.members = list;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "JoinChannelResult(channelInfo=" + this.channelInfo + ", members=" + this.members + ")";
    }
}
