package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public class MemberInfo {

    @org.jetbrains.annotations.NotNull
    private java.lang.String memberID;

    /* JADX WARN: Multi-variable type inference failed */
    public MemberInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMemberID() {
        return this.memberID;
    }

    public final void setMemberID(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.memberID = str;
    }

    public MemberInfo(@org.jetbrains.annotations.NotNull java.lang.String memberID) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(memberID, "memberID");
        this.memberID = memberID;
    }

    public /* synthetic */ MemberInfo(java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str);
    }
}
