package com.vk.id.captcha.web;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private static final s7.InterfaceC3236i f23137a = s7.AbstractC3237j.a(com.vk.id.captcha.web.f.AnonymousClass1.f23138a);

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.web.f$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements kotlin.jvm.functions.Function0<com.vk.id.captcha.c.d> {

        /* renamed from: a, reason: collision with root package name */
        public static final com.vk.id.captcha.web.f.AnonymousClass1 f23138a = new com.vk.id.captcha.web.f.AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.vk.id.captcha.c.d invoke() {
            return new com.vk.id.captcha.c.d("vk-webview-thread");
        }
    }

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.captcha.c.d a() {
        return (com.vk.id.captcha.c.d) f23137a.getValue();
    }
}
