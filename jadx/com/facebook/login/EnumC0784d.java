package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.facebook.login.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC0784d {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0784d f11324b = new EnumC0784d("NONE", 0, null);

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0784d f11325c = new EnumC0784d("ONLY_ME", 1, "only_me");

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0784d f11326d = new EnumC0784d("FRIENDS", 2, "friends");

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0784d f11327e = new EnumC0784d("EVERYONE", 3, "everyone");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumC0784d[] f11328f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.a f11329g;

    /* renamed from: a, reason: collision with root package name */
    private final String f11330a;

    static {
        EnumC0784d[] a5 = a();
        f11328f = a5;
        f11329g = y7.b.a(a5);
    }

    private EnumC0784d(String str, int i5, String str2) {
        this.f11330a = str2;
    }

    private static final /* synthetic */ EnumC0784d[] a() {
        return new EnumC0784d[]{f11324b, f11325c, f11326d, f11327e};
    }

    public static EnumC0784d valueOf(String str) {
        return (EnumC0784d) Enum.valueOf(EnumC0784d.class, str);
    }

    public static EnumC0784d[] values() {
        return (EnumC0784d[]) f11328f.clone();
    }

    public final String b() {
        return this.f11330a;
    }
}
