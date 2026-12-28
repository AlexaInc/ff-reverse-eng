package com.garena.android.vodka.model.unity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ChannelInfo {

    @NotNull
    private String channelID;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChannelInfo() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.android.vodka.model.unity.ChannelInfo.<init>():void");
    }

    public static /* synthetic */ ChannelInfo copy$default(ChannelInfo channelInfo, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = channelInfo.channelID;
        }
        return channelInfo.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.channelID;
    }

    @NotNull
    public final ChannelInfo copy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "channelID");
        return new ChannelInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChannelInfo) && Intrinsics.a(this.channelID, ((ChannelInfo) obj).channelID);
    }

    @NotNull
    public final String getChannelID() {
        return this.channelID;
    }

    public int hashCode() {
        return this.channelID.hashCode();
    }

    public final void setChannelID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelID = str;
    }

    @NotNull
    public String toString() {
        return "ChannelInfo(channelID=" + this.channelID + ")";
    }

    public ChannelInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "channelID");
        this.channelID = str;
    }

    public /* synthetic */ ChannelInfo(String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str);
    }
}
