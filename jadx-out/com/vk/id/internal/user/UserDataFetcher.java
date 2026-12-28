package com.vk.id.internal.user;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UserDataFetcher {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.user.UserDataFetcher.Companion Companion = new com.vk.id.internal.user.UserDataFetcher.Companion(null);

    @org.jetbrains.annotations.NotNull
    private static final X7.a fetchUserMutex = X7.c.b(false, 1, null);

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.ServiceCredentials serviceCredentials;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.ipc.SilentAuthInfoProvider vkSilentAuthInfoProvider;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public UserDataFetcher(@org.jetbrains.annotations.NotNull com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.ServiceCredentials serviceCredentials, @org.jetbrains.annotations.NotNull com.vk.id.internal.ipc.SilentAuthInfoProvider vkSilentAuthInfoProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vkSilentAuthInfoProvider, "vkSilentAuthInfoProvider");
        this.dispatchers = dispatchers;
        this.serviceCredentials = serviceCredentials;
        this.vkSilentAuthInfoProvider = vkSilentAuthInfoProvider;
    }
}
