package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AppAuthProvider implements com.vk.id.internal.auth.VKIDAuthProvider {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String appPackage;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.context.InternalVKIDActivityStarter starter;

    public AppAuthProvider(@org.jetbrains.annotations.NotNull com.vk.id.internal.context.InternalVKIDActivityStarter starter, @org.jetbrains.annotations.NotNull java.lang.String appPackage) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(starter, "starter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.starter = starter;
        this.appPackage = appPackage;
    }

    @Override // com.vk.id.internal.auth.VKIDAuthProvider
    public void auth(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.AuthOptions authOptions) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authOptions, "authOptions");
        this.starter.startActivity(new android.content.Intent("android.intent.action.VIEW", com.vk.id.internal.auth.AuthOptionsKt.toAuthUriCodeFlow(authOptions, this.appPackage)));
    }
}
