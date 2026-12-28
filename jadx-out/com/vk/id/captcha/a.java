package com.vk.id.captcha;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.a$a, reason: collision with other inner class name */
    public static final class C0283a extends com.vk.id.captcha.a {

        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.captcha.a.C0283a INSTANCE = new com.vk.id.captcha.a.C0283a();

        private C0283a() {
            super(null);
        }
    }

    public static final class b extends com.vk.id.captcha.a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        private final com.vk.id.captcha.api.data.VKCaptchaError f23032a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f23033b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@org.jetbrains.annotations.NotNull com.vk.id.captcha.api.data.VKCaptchaError vKCaptchaError, java.lang.String str) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vKCaptchaError, "");
            this.f23032a = vKCaptchaError;
            this.f23033b = str;
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.captcha.api.data.VKCaptchaError a() {
            return this.f23032a;
        }

        public final java.lang.String b() {
            return this.f23033b;
        }
    }

    @kotlin.Metadata
    public static final class c extends com.vk.id.captcha.a {

        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.captcha.a.c INSTANCE = new com.vk.id.captcha.a.c();

        private c() {
            super(null);
        }
    }

    public static final class d extends com.vk.id.captcha.a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        private final java.lang.String f23034a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f23035b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.String str2) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
            this.f23034a = str;
            this.f23035b = str2;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String a() {
            return this.f23034a;
        }

        public final java.lang.String b() {
            return this.f23035b;
        }
    }

    private a() {
    }

    public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
