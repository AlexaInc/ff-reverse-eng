package com.garena.android.vodka.model.unity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MemberInfo {

    @NotNull
    private String memberID;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MemberInfo() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.android.vodka.model.unity.MemberInfo.<init>():void");
    }

    @NotNull
    public final String getMemberID() {
        return this.memberID;
    }

    public final void setMemberID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.memberID = str;
    }

    public MemberInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "memberID");
        this.memberID = str;
    }

    public /* synthetic */ MemberInfo(String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str);
    }
}
