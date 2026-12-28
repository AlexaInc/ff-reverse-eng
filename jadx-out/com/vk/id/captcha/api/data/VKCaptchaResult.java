package com.vk.id.captcha.api.data;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKCaptchaResult {

    @kotlin.Metadata
    public static final class Error extends com.vk.id.captcha.api.data.VKCaptchaResult {
        private final java.lang.String domain;

        @org.jetbrains.annotations.NotNull
        private final com.vk.id.captcha.api.data.VKCaptchaError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@org.jetbrains.annotations.NotNull com.vk.id.captcha.api.data.VKCaptchaError vKCaptchaError, java.lang.String str) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vKCaptchaError, "");
            this.error = vKCaptchaError;
            this.domain = str;
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.captcha.api.data.VKCaptchaError getError() {
            return this.error;
        }
    }

    @kotlin.Metadata
    public static final class Success extends com.vk.id.captcha.api.data.VKCaptchaResult {
        private final java.lang.String domain;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.String str2) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
            this.token = str;
            this.domain = str2;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getToken() {
            return this.token;
        }
    }

    private VKCaptchaResult() {
    }

    public /* synthetic */ VKCaptchaResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
