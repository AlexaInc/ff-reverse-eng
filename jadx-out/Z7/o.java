package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final Z7.o f6335a = new Z7.o();

    private o() {
    }

    public static final java.lang.String a(java.lang.String username, java.lang.String password, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(username, "username");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(password, "password");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        return "Basic " + o8.C3068h.f29968d.c(username + ':' + password, charset).a();
    }
}
