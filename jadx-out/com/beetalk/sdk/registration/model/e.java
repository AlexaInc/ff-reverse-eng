package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    @com.google.gson.annotations.SerializedName("game_requirement")
    @org.jetbrains.annotations.NotNull
    private com.beetalk.sdk.registration.model.d gameRequirement;

    @com.google.gson.annotations.SerializedName("prefill_mobile")
    @org.jetbrains.annotations.NotNull
    private java.lang.String prefillMobile;

    @com.google.gson.annotations.SerializedName("user_requirement")
    @org.jetbrains.annotations.NotNull
    private y1.C3471c userRequirement;

    public e(@org.jetbrains.annotations.NotNull com.beetalk.sdk.registration.model.d gameRequirement, @org.jetbrains.annotations.NotNull y1.C3471c userRequirement, @org.jetbrains.annotations.NotNull java.lang.String prefillMobile) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gameRequirement, "gameRequirement");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userRequirement, "userRequirement");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefillMobile, "prefillMobile");
        this.gameRequirement = gameRequirement;
        this.userRequirement = userRequirement;
        this.prefillMobile = prefillMobile;
    }
}
