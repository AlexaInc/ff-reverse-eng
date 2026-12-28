package com.vk.id.captcha.api.data;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKCaptchaError {
    private final java.lang.Throwable error;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String message;

    @kotlin.Metadata
    public static final class Cancelled extends com.vk.id.captcha.api.data.VKCaptchaError {
        /* JADX WARN: Multi-variable type inference failed */
        public Cancelled() {
            super("You've cancelled the captcha flow", null, 0 == true ? 1 : 0);
        }
    }

    @kotlin.Metadata
    public static final class NetworkError extends com.vk.id.captcha.api.data.VKCaptchaError {
        public /* synthetic */ NetworkError(java.lang.String str, java.lang.Throwable th, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i9 & 2) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkError(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.Throwable th) {
            super(str, th, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        }
    }

    @kotlin.Metadata
    public static final class WebviewIsUpdatingError extends com.vk.id.captcha.api.data.VKCaptchaError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebviewIsUpdatingError(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.Throwable th) {
            super(str, th, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        }
    }

    public /* synthetic */ VKCaptchaError(java.lang.String str, java.lang.Throwable th, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    public final java.lang.Throwable getError() {
        return this.error;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMessage() {
        return this.message;
    }

    private VKCaptchaError(java.lang.String str, java.lang.Throwable th) {
        this.message = str;
        this.error = th;
    }
}
