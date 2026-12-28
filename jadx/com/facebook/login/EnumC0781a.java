package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.facebook.login.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC0781a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0781a f11313a = new EnumC0781a("S256", 0, "S256");

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0781a f11314b = new EnumC0781a("PLAIN", 1, "plain");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ EnumC0781a[] f11315c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.a f11316d;

    static {
        EnumC0781a[] a5 = a();
        f11315c = a5;
        f11316d = y7.b.a(a5);
    }

    private EnumC0781a(String str, int i5, String str2) {
    }

    private static final /* synthetic */ EnumC0781a[] a() {
        return new EnumC0781a[]{f11313a, f11314b};
    }

    public static EnumC0781a valueOf(String str) {
        return (EnumC0781a) Enum.valueOf(EnumC0781a.class, str);
    }

    public static EnumC0781a[] values() {
        return (EnumC0781a[]) f11315c.clone();
    }
}
