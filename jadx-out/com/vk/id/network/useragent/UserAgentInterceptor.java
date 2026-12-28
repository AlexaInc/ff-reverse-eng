package com.vk.id.network.useragent;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UserAgentInterceptor implements com.vk.id.network.http.Interceptor {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.useragent.UserAgentProvider userAgentProvider;

    public UserAgentInterceptor(@org.jetbrains.annotations.NotNull com.vk.id.network.useragent.UserAgentProvider userAgentProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
        this.userAgentProvider = userAgentProvider;
    }

    @Override // com.vk.id.network.http.Interceptor
    public java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain chain, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> interfaceC3351c) {
        return chain.proceed(chain.request().newBuilder().header("User-Agent", this.userAgentProvider.getUserAgent$network_release()).build(), interfaceC3351c);
    }
}
