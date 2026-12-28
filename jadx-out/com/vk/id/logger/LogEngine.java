package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface LogEngine {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @kotlin.Metadata
    public static final class LogLevel {
        private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
        private static final /* synthetic */ com.vk.id.logger.LogEngine.LogLevel[] $VALUES;
        public static final com.vk.id.logger.LogEngine.LogLevel INFO = new com.vk.id.logger.LogEngine.LogLevel("INFO", 0);
        public static final com.vk.id.logger.LogEngine.LogLevel DEBUG = new com.vk.id.logger.LogEngine.LogLevel("DEBUG", 1);
        public static final com.vk.id.logger.LogEngine.LogLevel ERROR = new com.vk.id.logger.LogEngine.LogLevel("ERROR", 2);

        private static final /* synthetic */ com.vk.id.logger.LogEngine.LogLevel[] $values() {
            return new com.vk.id.logger.LogEngine.LogLevel[]{INFO, DEBUG, ERROR};
        }

        static {
            com.vk.id.logger.LogEngine.LogLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y7.AbstractC3489b.a($values);
        }

        private LogLevel(java.lang.String str, int i9) {
        }

        public static com.vk.id.logger.LogEngine.LogLevel valueOf(java.lang.String str) {
            return (com.vk.id.logger.LogEngine.LogLevel) java.lang.Enum.valueOf(com.vk.id.logger.LogEngine.LogLevel.class, str);
        }

        public static com.vk.id.logger.LogEngine.LogLevel[] values() {
            return (com.vk.id.logger.LogEngine.LogLevel[]) $VALUES.clone();
        }
    }

    void log(@org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine.LogLevel logLevel, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, java.lang.Throwable th);
}
