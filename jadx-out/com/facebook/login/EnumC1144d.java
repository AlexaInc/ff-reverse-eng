package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.facebook.login.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC1144d {

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.login.EnumC1144d f14407b = new com.facebook.login.EnumC1144d("NONE", 0, null);

    /* renamed from: c, reason: collision with root package name */
    public static final com.facebook.login.EnumC1144d f14408c = new com.facebook.login.EnumC1144d("ONLY_ME", 1, "only_me");

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.login.EnumC1144d f14409d = new com.facebook.login.EnumC1144d("FRIENDS", 2, "friends");

    /* renamed from: e, reason: collision with root package name */
    public static final com.facebook.login.EnumC1144d f14410e = new com.facebook.login.EnumC1144d("EVERYONE", 3, "everyone");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ com.facebook.login.EnumC1144d[] f14411f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f14412g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14413a;

    static {
        com.facebook.login.EnumC1144d[] a9 = a();
        f14411f = a9;
        f14412g = y7.AbstractC3489b.a(a9);
    }

    private EnumC1144d(java.lang.String str, int i9, java.lang.String str2) {
        this.f14413a = str2;
    }

    private static final /* synthetic */ com.facebook.login.EnumC1144d[] a() {
        return new com.facebook.login.EnumC1144d[]{f14407b, f14408c, f14409d, f14410e};
    }

    public static com.facebook.login.EnumC1144d valueOf(java.lang.String str) {
        return (com.facebook.login.EnumC1144d) java.lang.Enum.valueOf(com.facebook.login.EnumC1144d.class, str);
    }

    public static com.facebook.login.EnumC1144d[] values() {
        return (com.facebook.login.EnumC1144d[]) f14411f.clone();
    }

    public final java.lang.String b() {
        return this.f14413a;
    }
}
