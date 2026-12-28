package com.vk.id.fetchuser;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDUserInfoFetcher {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.api.VKIDApiService api;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.ServiceCredentials serviceCredentials;

    public VKIDUserInfoFetcher(@org.jetbrains.annotations.NotNull com.vk.id.internal.api.VKIDApiService api, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider deviceIdProvider, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.ServiceCredentials serviceCredentials, @org.jetbrains.annotations.NotNull com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(api, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.api = api;
        this.deviceIdProvider = deviceIdProvider;
        this.serviceCredentials = serviceCredentials;
        this.dispatchers = dispatchers;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0102, code lost:
    
        if (r6.invoke(r9, r2) == r3) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetch(@org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super com.vk.id.VKIDUser, ? super v7.InterfaceC3351c<? super kotlin.Unit>, ? extends java.lang.Object> r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.fetchuser.VKIDUserInfoFetcher.fetch(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, v7.c):java.lang.Object");
    }
}
