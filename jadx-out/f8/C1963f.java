package f8;

/* renamed from: f8.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1963f {

    /* renamed from: a, reason: collision with root package name */
    public static final f8.C1963f f23917a = new f8.C1963f();

    private C1963f() {
    }

    public static final boolean b(java.lang.String method) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return (kotlin.jvm.internal.Intrinsics.a(method, "GET") || kotlin.jvm.internal.Intrinsics.a(method, "HEAD")) ? false : true;
    }

    public static final boolean e(java.lang.String method) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return kotlin.jvm.internal.Intrinsics.a(method, "POST") || kotlin.jvm.internal.Intrinsics.a(method, "PUT") || kotlin.jvm.internal.Intrinsics.a(method, "PATCH") || kotlin.jvm.internal.Intrinsics.a(method, "PROPPATCH") || kotlin.jvm.internal.Intrinsics.a(method, "REPORT");
    }

    public final boolean a(java.lang.String method) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return kotlin.jvm.internal.Intrinsics.a(method, "POST") || kotlin.jvm.internal.Intrinsics.a(method, "PATCH") || kotlin.jvm.internal.Intrinsics.a(method, "PUT") || kotlin.jvm.internal.Intrinsics.a(method, "DELETE") || kotlin.jvm.internal.Intrinsics.a(method, "MOVE");
    }

    public final boolean c(java.lang.String method) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return !kotlin.jvm.internal.Intrinsics.a(method, "PROPFIND");
    }

    public final boolean d(java.lang.String method) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return kotlin.jvm.internal.Intrinsics.a(method, "PROPFIND");
    }
}
