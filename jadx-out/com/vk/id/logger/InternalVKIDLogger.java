package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InternalVKIDLogger {
    void debug(@org.jetbrains.annotations.NotNull java.lang.String str);

    void error(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.Throwable th);

    void info(@org.jetbrains.annotations.NotNull java.lang.String str);
}
