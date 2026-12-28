package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDFakeLogEngine implements com.vk.id.logger.LogEngine {
    @Override // com.vk.id.logger.LogEngine
    public void log(@org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine.LogLevel logLevel, @org.jetbrains.annotations.NotNull java.lang.String tag, @org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
    }
}
