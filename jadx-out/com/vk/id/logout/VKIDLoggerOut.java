package com.vk.id.logout;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDLoggerOut {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.api.VKIDApiService api;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.ServiceCredentials serviceCredentials;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.storage.InternalVKIDTokenStorage tokenStorage;

    public VKIDLoggerOut(@org.jetbrains.annotations.NotNull com.vk.id.internal.api.VKIDApiService api, @org.jetbrains.annotations.NotNull com.vk.id.storage.InternalVKIDTokenStorage tokenStorage, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.ServiceCredentials serviceCredentials, @org.jetbrains.annotations.NotNull com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(api, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tokenStorage, "tokenStorage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.api = api;
        this.tokenStorage = tokenStorage;
        this.deviceIdProvider = deviceIdProvider;
        this.serviceCredentials = serviceCredentials;
        this.dispatchers = dispatchers;
    }

    public static /* synthetic */ java.lang.Object logout$default(com.vk.id.logout.VKIDLoggerOut vKIDLoggerOut, com.vk.id.logout.VKIDLogoutCallback vKIDLogoutCallback, java.lang.String str, boolean z9, com.vk.id.logout.VKIDLogoutParams vKIDLogoutParams, v7.InterfaceC3351c interfaceC3351c, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str = null;
        }
        java.lang.String str2 = str;
        boolean z10 = (i9 & 4) != 0 ? true : z9;
        if ((i9 & 8) != 0) {
            vKIDLogoutParams = new com.vk.id.logout.VKIDLogoutParams.Builder().build();
        }
        return vKIDLoggerOut.logout(vKIDLogoutCallback, str2, z10, vKIDLogoutParams, interfaceC3351c);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object logout(@org.jetbrains.annotations.NotNull com.vk.id.logout.VKIDLogoutCallback r20, java.lang.String r21, boolean r22, @org.jetbrains.annotations.NotNull com.vk.id.logout.VKIDLogoutParams r23, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.logout.VKIDLoggerOut.logout(com.vk.id.logout.VKIDLogoutCallback, java.lang.String, boolean, com.vk.id.logout.VKIDLogoutParams, v7.c):java.lang.Object");
    }
}
