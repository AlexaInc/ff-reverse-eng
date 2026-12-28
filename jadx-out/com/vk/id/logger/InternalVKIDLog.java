package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDLog implements com.vk.id.logger.LogEngine {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.logger.InternalVKIDLog INSTANCE = new com.vk.id.logger.InternalVKIDLog();

    @org.jetbrains.annotations.NotNull
    private static com.vk.id.logger.LogEngine logEngine = new com.vk.id.logger.InternalVKIDFakeLogEngine();

    private InternalVKIDLog() {
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.logger.InternalVKIDLogger createLoggerForTag(@org.jetbrains.annotations.NotNull java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        return new com.vk.id.logger.InternalVKIDLoggerWithTag(tag, this);
    }

    @Override // com.vk.id.logger.LogEngine
    public void log(@org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine.LogLevel logLevel, @org.jetbrains.annotations.NotNull java.lang.String tag, @org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        logEngine.log(logLevel, tag, message, th);
    }

    public final void setLogEngine(@org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine logEngine2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logEngine2, "logEngine");
        logEngine = logEngine2;
    }
}
