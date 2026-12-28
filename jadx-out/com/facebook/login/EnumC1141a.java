package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.facebook.login.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC1141a {

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.login.EnumC1141a f14396a = new com.facebook.login.EnumC1141a("S256", 0, "S256");

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.login.EnumC1141a f14397b = new com.facebook.login.EnumC1141a("PLAIN", 1, "plain");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ com.facebook.login.EnumC1141a[] f14398c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f14399d;

    static {
        com.facebook.login.EnumC1141a[] a9 = a();
        f14398c = a9;
        f14399d = y7.AbstractC3489b.a(a9);
    }

    private EnumC1141a(java.lang.String str, int i9, java.lang.String str2) {
    }

    private static final /* synthetic */ com.facebook.login.EnumC1141a[] a() {
        return new com.facebook.login.EnumC1141a[]{f14396a, f14397b};
    }

    public static com.facebook.login.EnumC1141a valueOf(java.lang.String str) {
        return (com.facebook.login.EnumC1141a) java.lang.Enum.valueOf(com.facebook.login.EnumC1141a.class, str);
    }

    public static com.facebook.login.EnumC1141a[] values() {
        return (com.facebook.login.EnumC1141a[]) f14398c.clone();
    }
}
