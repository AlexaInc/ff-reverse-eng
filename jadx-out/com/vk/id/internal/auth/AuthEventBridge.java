package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AuthEventBridge {
    private static com.vk.id.internal.auth.AuthEventBridge.Listener listener;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.AuthEventBridge INSTANCE = new com.vk.id.internal.auth.AuthEventBridge();
    public static final int $stable = 8;

    @kotlin.Metadata
    public interface Listener {
        void onAuthResult(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.AuthResult authResult);
    }

    private AuthEventBridge() {
    }

    public final void onAuthResult$vkid_release(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.AuthResult authResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authResult, "authResult");
        com.vk.id.internal.auth.AuthEventBridge.Listener listener2 = listener;
        if (listener2 != null) {
            listener2.onAuthResult(authResult);
        }
    }

    public final void setListener$vkid_release(com.vk.id.internal.auth.AuthEventBridge.Listener listener2) {
        listener = listener2;
    }
}
