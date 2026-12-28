package h4;

/* renamed from: h4.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2073v0 {

    /* renamed from: a, reason: collision with root package name */
    private static final z3.C3513e f24482a = new z3.C3513e("Games");

    public static void a(java.lang.String str, java.lang.String str2) {
        f24482a.b(h(str), str2);
    }

    public static void b(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        f24482a.c(h("GamesApiManager"), "Authentication task failed", th);
    }

    public static void c(java.lang.String str, java.lang.String str2) {
        f24482a.d(h(str), str2);
    }

    public static void d(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        f24482a.e(h(str), str2, th);
    }

    public static void e(java.lang.String str, java.lang.String str2) {
        f24482a.f(h(str), str2);
    }

    public static void f(java.lang.String str, java.lang.String str2) {
        f24482a.g(h(str), str2);
    }

    public static void g(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        f24482a.h(h(str), str2, th);
    }

    private static java.lang.String h(java.lang.String str) {
        return java.lang.String.format("%s[%s]", "PlayGamesServices", str);
    }
}
