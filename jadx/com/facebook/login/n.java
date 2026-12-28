package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: h, reason: collision with root package name */
    public static final n f11348h = new n("NATIVE_WITH_FALLBACK", 0, true, true, true, false, true, true, true);

    /* renamed from: i, reason: collision with root package name */
    public static final n f11349i = new n("NATIVE_ONLY", 1, true, true, false, false, false, true, true);

    /* renamed from: j, reason: collision with root package name */
    public static final n f11350j = new n("KATANA_ONLY", 2, false, true, false, false, false, false, false);

    /* renamed from: k, reason: collision with root package name */
    public static final n f11351k = new n("WEB_ONLY", 3, false, false, true, false, true, false, false);

    /* renamed from: l, reason: collision with root package name */
    public static final n f11352l = new n("DIALOG_ONLY", 4, false, true, true, false, true, true, true);

    /* renamed from: v, reason: collision with root package name */
    public static final n f11353v = new n("DEVICE_AUTH", 5, false, false, false, true, false, false, false);

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ n[] f11354w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ y7.a f11355x;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f11356a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f11357b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f11358c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f11359d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f11360e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f11361f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f11362g;

    static {
        n[] a5 = a();
        f11354w = a5;
        f11355x = y7.b.a(a5);
    }

    private n(String str, int i5, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f11356a = z5;
        this.f11357b = z6;
        this.f11358c = z7;
        this.f11359d = z8;
        this.f11360e = z9;
        this.f11361f = z10;
        this.f11362g = z11;
    }

    private static final /* synthetic */ n[] a() {
        return new n[]{f11348h, f11349i, f11350j, f11351k, f11352l, f11353v};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f11354w.clone();
    }

    public final boolean b() {
        return this.f11360e;
    }

    public final boolean c() {
        return this.f11359d;
    }

    public final boolean d() {
        return this.f11356a;
    }

    public final boolean e() {
        return this.f11362g;
    }

    public final boolean f() {
        return this.f11357b;
    }

    public final boolean g() {
        return this.f11358c;
    }
}
