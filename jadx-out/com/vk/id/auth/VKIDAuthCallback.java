package com.vk.id.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface VKIDAuthCallback {

    @kotlin.Metadata
    public static final class DefaultImpls {
        public static void onAuthCode(@org.jetbrains.annotations.NotNull com.vk.id.auth.VKIDAuthCallback vKIDAuthCallback, @org.jetbrains.annotations.NotNull com.vk.id.auth.AuthCodeData data, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    void onAuth(@org.jetbrains.annotations.NotNull com.vk.id.AccessToken accessToken);

    void onAuthCode(@org.jetbrains.annotations.NotNull com.vk.id.auth.AuthCodeData authCodeData, boolean z9);

    void onFail(@org.jetbrains.annotations.NotNull com.vk.id.VKIDAuthFail vKIDAuthFail);
}
