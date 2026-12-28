package com.vk.id.vksdksupport;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class WithVKIDTokenKt {
    @org.jetbrains.annotations.NotNull
    public static final <T> M6.a withVKIDToken(@org.jetbrains.annotations.NotNull M6.a aVar, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<com.vk.id.refresh.VKIDRefreshTokenParams> refreshTokenParamsProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aVar, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(refreshTokenParamsProvider, "refreshTokenParamsProvider");
        return new com.vk.id.vksdksupport.WithVKIDTokenKt$withVKIDToken$2(aVar, refreshTokenParamsProvider);
    }

    public static /* synthetic */ M6.a withVKIDToken$default(M6.a aVar, kotlin.jvm.functions.Function0 function0, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: k7.a
                @Override // kotlin.jvm.functions.Function0
                public final java.lang.Object invoke() {
                    com.vk.id.refresh.VKIDRefreshTokenParams withVKIDToken$lambda$1;
                    withVKIDToken$lambda$1 = com.vk.id.vksdksupport.WithVKIDTokenKt.withVKIDToken$lambda$1();
                    return withVKIDToken$lambda$1;
                }
            };
        }
        return withVKIDToken(aVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.vk.id.refresh.VKIDRefreshTokenParams withVKIDToken$lambda$1() {
        return new com.vk.id.refresh.VKIDRefreshTokenParams.Builder().build();
    }
}
