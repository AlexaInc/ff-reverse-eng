package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ChannelInfo {

    @org.jetbrains.annotations.NotNull
    private java.lang.String channelID;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ com.garena.android.vodka.model.unity.ChannelInfo copy$default(com.garena.android.vodka.model.unity.ChannelInfo channelInfo, java.lang.String str, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            str = channelInfo.channelID;
        }
        return channelInfo.copy(str);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.channelID;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.ChannelInfo copy(@org.jetbrains.annotations.NotNull java.lang.String channelID) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelID, "channelID");
        return new com.garena.android.vodka.model.unity.ChannelInfo(channelID);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.garena.android.vodka.model.unity.ChannelInfo) && kotlin.jvm.internal.Intrinsics.a(this.channelID, ((com.garena.android.vodka.model.unity.ChannelInfo) obj).channelID);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getChannelID() {
        return this.channelID;
    }

    public int hashCode() {
        return this.channelID.hashCode();
    }

    public final void setChannelID(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelID = str;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "ChannelInfo(channelID=" + this.channelID + ")";
    }

    public ChannelInfo(@org.jetbrains.annotations.NotNull java.lang.String channelID) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelID, "channelID");
        this.channelID = channelID;
    }

    public /* synthetic */ ChannelInfo(java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str);
    }
}
