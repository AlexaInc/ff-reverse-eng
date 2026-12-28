package com.google.firebase.installations;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final long f22261b = java.util.concurrent.TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.regex.Pattern f22262c = java.util.regex.Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    private static com.google.firebase.installations.i f22263d;

    /* renamed from: a, reason: collision with root package name */
    private final P5.a f22264a;

    private i(P5.a aVar) {
        this.f22264a = aVar;
    }

    public static com.google.firebase.installations.i c() {
        return d(P5.b.b());
    }

    public static com.google.firebase.installations.i d(P5.a aVar) {
        if (f22263d == null) {
            f22263d = new com.google.firebase.installations.i(aVar);
        }
        return f22263d;
    }

    static boolean g(java.lang.String str) {
        return f22262c.matcher(str).matches();
    }

    static boolean h(java.lang.String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f22264a.a();
    }

    public long b() {
        return java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (java.lang.Math.random() * 1000.0d);
    }

    public boolean f(N5.d dVar) {
        return android.text.TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + f22261b;
    }
}
