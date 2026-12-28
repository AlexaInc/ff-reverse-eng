package com.vk.id.captcha.c.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final com.vk.id.captcha.c.a.b f23071a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.vk.id.captcha.c.a.b f23072b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.vk.id.captcha.c.a.b f23073c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ com.vk.id.captcha.c.a.b[] f23074d;

    static {
        com.vk.id.captcha.c.a.b bVar = new com.vk.id.captcha.c.a.b("ACCELEROMETER", 0);
        f23071a = bVar;
        com.vk.id.captcha.c.a.b bVar2 = new com.vk.id.captcha.c.a.b("GYROSCOPE", 1);
        f23072b = bVar2;
        com.vk.id.captcha.c.a.b bVar3 = new com.vk.id.captcha.c.a.b("MOTION", 2);
        f23073c = bVar3;
        com.vk.id.captcha.c.a.b[] bVarArr = {bVar, bVar2, bVar3};
        f23074d = bVarArr;
        y7.AbstractC3489b.a(bVarArr);
    }

    private b(java.lang.String str, int i9) {
    }

    public static com.vk.id.captcha.c.a.b[] a() {
        return (com.vk.id.captcha.c.a.b[]) f23074d.clone();
    }
}
