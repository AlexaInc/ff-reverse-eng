package com.vk.id.vksdksupport;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDRefreshTokenFailException extends java.lang.IllegalStateException {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.refresh.VKIDRefreshTokenFail fail;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKIDRefreshTokenFailException(@org.jetbrains.annotations.NotNull com.vk.id.refresh.VKIDRefreshTokenFail fail) {
        super("Failed to refresh access token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fail, "fail");
        this.fail = fail;
    }
}
