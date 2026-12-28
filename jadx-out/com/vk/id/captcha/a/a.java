package com.vk.id.captcha.a;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> f23031a = new j$.util.concurrent.ConcurrentHashMap<>();

    public final void a(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        this.f23031a.put(str, str2);
    }

    public final java.lang.String a(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        return this.f23031a.get(str);
    }
}
