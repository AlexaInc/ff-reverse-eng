package com.vk.id.network;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InternalVKIDApiContract {
    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> getSilentAuthProviders(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> getToken(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3, @org.jetbrains.annotations.NotNull java.lang.String str4, @org.jetbrains.annotations.NotNull java.lang.String str5, @org.jetbrains.annotations.NotNull java.lang.String str6);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> getUser(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> logout(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> refreshToken(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3, @org.jetbrains.annotations.NotNull java.lang.String str4);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> sendStatEvents(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3, @org.jetbrains.annotations.NotNull java.lang.String str4, @org.jetbrains.annotations.NotNull org.json.JSONArray jSONArray, @org.jetbrains.annotations.NotNull java.lang.String str5);

    @org.jetbrains.annotations.NotNull
    com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> sendStatEventsAnonymously(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull java.lang.String str3, @org.jetbrains.annotations.NotNull org.json.JSONArray jSONArray, @org.jetbrains.annotations.NotNull java.lang.String str4);
}
