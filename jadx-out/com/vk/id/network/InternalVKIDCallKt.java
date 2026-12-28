package com.vk.id.network;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class InternalVKIDCallKt {
    @org.jetbrains.annotations.NotNull
    public static final <T> com.vk.id.network.InternalVKIDCall<T> internalVKIDWrapToVKIDCall(@org.jetbrains.annotations.NotNull com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> internalVKIDCall, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.vk.id.network.http.HttpResponse, ? extends T> responseMapping) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(internalVKIDCall, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseMapping, "responseMapping");
        return new com.vk.id.network.VKIDCallWrapper(internalVKIDCall, responseMapping);
    }
}
