package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDLoggerWithTag implements com.vk.id.logger.InternalVKIDLogger {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.LogEngine logEngine;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String tag;

    public InternalVKIDLoggerWithTag(@org.jetbrains.annotations.NotNull java.lang.String tag, @org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine logEngine) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logEngine, "logEngine");
        this.tag = tag;
        this.logEngine = logEngine;
    }

    @Override // com.vk.id.logger.InternalVKIDLogger
    public void debug(@org.jetbrains.annotations.NotNull java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.logEngine.log(com.vk.id.logger.LogEngine.LogLevel.DEBUG, this.tag, message, null);
    }

    @Override // com.vk.id.logger.InternalVKIDLogger
    public void error(@org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.logEngine.log(com.vk.id.logger.LogEngine.LogLevel.ERROR, this.tag, message, th);
    }

    @Override // com.vk.id.logger.InternalVKIDLogger
    public void info(@org.jetbrains.annotations.NotNull java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.logEngine.log(com.vk.id.logger.LogEngine.LogLevel.INFO, this.tag, message, null);
    }
}
