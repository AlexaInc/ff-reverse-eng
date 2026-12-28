package com.vk.id.refresh;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDTokenRefresher {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.api.VKIDApiService api;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.store.InternalVKIDPrefsStore prefsStore;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.ServiceCredentials serviceCredentials;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.state.StateGenerator stateGenerator;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.storage.InternalVKIDTokenStorage tokenStorage;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.TokensHandler tokensHandler;

    public VKIDTokenRefresher(@org.jetbrains.annotations.NotNull com.vk.id.internal.api.VKIDApiService api, @org.jetbrains.annotations.NotNull com.vk.id.storage.InternalVKIDTokenStorage tokenStorage, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.ServiceCredentials serviceCredentials, @org.jetbrains.annotations.NotNull com.vk.id.internal.state.StateGenerator stateGenerator, @org.jetbrains.annotations.NotNull com.vk.id.TokensHandler tokensHandler, @org.jetbrains.annotations.NotNull com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers, @org.jetbrains.annotations.NotNull com.vk.id.internal.store.InternalVKIDPrefsStore prefsStore) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(api, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tokenStorage, "tokenStorage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stateGenerator, "stateGenerator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tokensHandler, "tokensHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefsStore, "prefsStore");
        this.api = api;
        this.tokenStorage = tokenStorage;
        this.deviceIdProvider = deviceIdProvider;
        this.serviceCredentials = serviceCredentials;
        this.stateGenerator = stateGenerator;
        this.tokensHandler = tokensHandler;
        this.dispatchers = dispatchers;
        this.prefsStore = prefsStore;
    }

    private final void emitUnauthorizedFail(com.vk.id.refresh.VKIDRefreshTokenCallback vKIDRefreshTokenCallback) {
        vKIDRefreshTokenCallback.onFail(new com.vk.id.refresh.VKIDRefreshTokenFail.NotAuthenticated("You must login before refreshing token"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit refresh$lambda$2$lambda$1(com.vk.id.refresh.VKIDTokenRefresher vKIDTokenRefresher, com.vk.id.refresh.VKIDRefreshTokenCallback vKIDRefreshTokenCallback, java.lang.Throwable it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        vKIDTokenRefresher.prefsStore.clear();
        vKIDRefreshTokenCallback.onFail(new com.vk.id.refresh.VKIDRefreshTokenFail.FailedApiCall("Failed to fetch user data due to: " + it.getMessage(), it));
        return kotlin.Unit.f27331a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(@org.jetbrains.annotations.NotNull com.vk.id.refresh.VKIDRefreshTokenCallback r18, @org.jetbrains.annotations.NotNull com.vk.id.refresh.VKIDRefreshTokenParams r19, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.refresh.VKIDTokenRefresher.refresh(com.vk.id.refresh.VKIDRefreshTokenCallback, com.vk.id.refresh.VKIDRefreshTokenParams, v7.c):java.lang.Object");
    }
}
