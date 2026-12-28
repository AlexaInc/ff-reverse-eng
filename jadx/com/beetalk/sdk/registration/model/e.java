package com.beetalk.sdk.registration.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y1.C2510c;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    @SerializedName("game_requirement")
    @NotNull
    private d gameRequirement;

    @SerializedName("prefill_mobile")
    @NotNull
    private String prefillMobile;

    @SerializedName("user_requirement")
    @NotNull
    private C2510c userRequirement;

    public e(@NotNull d dVar, @NotNull C2510c c2510c, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dVar, "gameRequirement");
        Intrinsics.checkNotNullParameter(c2510c, "userRequirement");
        Intrinsics.checkNotNullParameter(str, "prefillMobile");
        this.gameRequirement = dVar;
        this.userRequirement = c2510c;
        this.prefillMobile = str;
    }
}
