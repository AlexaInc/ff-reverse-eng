package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {

    /* renamed from: h, reason: collision with root package name */
    public static final com.facebook.login.n f14431h = new com.facebook.login.n("NATIVE_WITH_FALLBACK", 0, true, true, true, false, true, true, true);

    /* renamed from: i, reason: collision with root package name */
    public static final com.facebook.login.n f14432i = new com.facebook.login.n("NATIVE_ONLY", 1, true, true, false, false, false, true, true);

    /* renamed from: j, reason: collision with root package name */
    public static final com.facebook.login.n f14433j = new com.facebook.login.n("KATANA_ONLY", 2, false, true, false, false, false, false, false);

    /* renamed from: k, reason: collision with root package name */
    public static final com.facebook.login.n f14434k = new com.facebook.login.n("WEB_ONLY", 3, false, false, true, false, true, false, false);

    /* renamed from: l, reason: collision with root package name */
    public static final com.facebook.login.n f14435l = new com.facebook.login.n("DIALOG_ONLY", 4, false, true, true, false, true, true, true);

    /* renamed from: v, reason: collision with root package name */
    public static final com.facebook.login.n f14436v = new com.facebook.login.n("DEVICE_AUTH", 5, false, false, false, true, false, false, false);

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ com.facebook.login.n[] f14437w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f14438x;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f14439a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14440b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14441c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14442d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14443e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14444f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f14445g;

    static {
        com.facebook.login.n[] a9 = a();
        f14437w = a9;
        f14438x = y7.AbstractC3489b.a(a9);
    }

    private n(java.lang.String str, int i9, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f14439a = z9;
        this.f14440b = z10;
        this.f14441c = z11;
        this.f14442d = z12;
        this.f14443e = z13;
        this.f14444f = z14;
        this.f14445g = z15;
    }

    private static final /* synthetic */ com.facebook.login.n[] a() {
        return new com.facebook.login.n[]{f14431h, f14432i, f14433j, f14434k, f14435l, f14436v};
    }

    public static com.facebook.login.n valueOf(java.lang.String str) {
        return (com.facebook.login.n) java.lang.Enum.valueOf(com.facebook.login.n.class, str);
    }

    public static com.facebook.login.n[] values() {
        return (com.facebook.login.n[]) f14437w.clone();
    }

    public final boolean b() {
        return this.f14443e;
    }

    public final boolean c() {
        return this.f14442d;
    }

    public final boolean d() {
        return this.f14439a;
    }

    public final boolean e() {
        return this.f14445g;
    }

    public final boolean f() {
        return this.f14440b;
    }

    public final boolean g() {
        return this.f14441c;
    }
}
