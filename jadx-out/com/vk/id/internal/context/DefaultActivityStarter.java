package com.vk.id.internal.context;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class DefaultActivityStarter implements com.vk.id.internal.context.InternalVKIDActivityStarter {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context context;

    public DefaultActivityStarter(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.vk.id.internal.context.InternalVKIDActivityStarter
    public void startActivity(@org.jetbrains.annotations.NotNull android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        com.vk.id.internal.auth.AuthActivity.Companion.startForAuth$vkid_release(this.context, intent);
    }
}
