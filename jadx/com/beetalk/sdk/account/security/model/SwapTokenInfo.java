package com.beetalk.sdk.account.security.model;

import g1.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SwapTokenInfo {

    @NotNull
    private final String openId;

    @NotNull
    private final String token;

    private SwapTokenInfo(String str, String str2) {
        this.token = str;
        this.openId = str2;
    }

    public final String a() {
        return this.openId;
    }

    public final String b() {
        return this.token;
    }

    public String toString() {
        return "SwapTokenInfo(token: " + this.token + ", openId: " + this.openId + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwapTokenInfo(@NotNull e eVar) {
        this(eVar.e(), eVar.d());
        Intrinsics.checkNotNullParameter(eVar, "response");
    }
}
