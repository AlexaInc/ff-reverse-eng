package h4;

import z3.C2540e;

/* renamed from: h4.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1579v0 {

    /* renamed from: a, reason: collision with root package name */
    private static final C2540e f19225a = new C2540e("Games");

    public static void a(String str, String str2) {
        f19225a.b(h(str), str2);
    }

    public static void b(String str, String str2, Throwable th) {
        f19225a.c(h("GamesApiManager"), "Authentication task failed", th);
    }

    public static void c(String str, String str2) {
        f19225a.d(h(str), str2);
    }

    public static void d(String str, String str2, Throwable th) {
        f19225a.e(h(str), str2, th);
    }

    public static void e(String str, String str2) {
        f19225a.f(h(str), str2);
    }

    public static void f(String str, String str2) {
        f19225a.g(h(str), str2);
    }

    public static void g(String str, String str2, Throwable th) {
        f19225a.h(h(str), str2, th);
    }

    private static String h(String str) {
        return String.format("%s[%s]", "PlayGamesServices", str);
    }
}
