package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Interceptor {

    @kotlin.Metadata
    public interface Chain {
        java.lang.Object proceed(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest httpRequest, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> interfaceC3351c);

        @org.jetbrains.annotations.NotNull
        com.vk.id.network.http.HttpRequest request();
    }

    java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain chain, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> interfaceC3351c);
}
