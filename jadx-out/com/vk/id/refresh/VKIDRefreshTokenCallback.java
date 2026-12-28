package com.vk.id.refresh;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface VKIDRefreshTokenCallback {
    void onFail(@org.jetbrains.annotations.NotNull com.vk.id.refresh.VKIDRefreshTokenFail vKIDRefreshTokenFail);

    void onSuccess(@org.jetbrains.annotations.NotNull com.vk.id.AccessToken accessToken);
}
