package com.vk.id.logger;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDAndroidLogcatLogEngine implements com.vk.id.logger.LogEngine {

    @kotlin.Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.vk.id.logger.LogEngine.LogLevel.values().length];
            try {
                iArr[com.vk.id.logger.LogEngine.LogLevel.INFO.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.vk.id.logger.LogEngine.LogLevel.DEBUG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.vk.id.logger.LogEngine.LogLevel.ERROR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.vk.id.logger.LogEngine
    public void log(@org.jetbrains.annotations.NotNull com.vk.id.logger.LogEngine.LogLevel logLevel, @org.jetbrains.annotations.NotNull java.lang.String tag, @org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        int i9 = com.vk.id.logger.InternalVKIDAndroidLogcatLogEngine.WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i9 == 1) {
            android.util.Log.i(tag, message);
        } else if (i9 == 2) {
            android.util.Log.d(tag, message);
        } else {
            if (i9 != 3) {
                throw new s7.C3241n();
            }
            android.util.Log.e(tag, message, th);
        }
    }
}
