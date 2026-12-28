package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AuthCallbacksHolder {
    private java.util.Set<com.vk.id.auth.VKIDAuthCallback> authCallbacks = java.util.Collections.newSetFromMap(new j$.util.concurrent.ConcurrentHashMap());

    public final void add(@org.jetbrains.annotations.NotNull com.vk.id.auth.VKIDAuthCallback callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        this.authCallbacks.add(callback);
    }

    public final void clear() {
        this.authCallbacks.clear();
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Set<com.vk.id.auth.VKIDAuthCallback> getAll() {
        java.util.Set<com.vk.id.auth.VKIDAuthCallback> authCallbacks = this.authCallbacks;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(authCallbacks, "authCallbacks");
        return authCallbacks;
    }

    public final boolean isEmpty() {
        return this.authCallbacks.isEmpty();
    }
}
