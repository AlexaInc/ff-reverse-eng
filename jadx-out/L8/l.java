package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class l extends java.lang.RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final int f2153a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f2154b;

    /* renamed from: c, reason: collision with root package name */
    private final transient L8.x f2155c;

    public l(L8.x xVar) {
        super(a(xVar));
        this.f2153a = xVar.b();
        this.f2154b = xVar.g();
        this.f2155c = xVar;
    }

    private static java.lang.String a(L8.x xVar) {
        j$.util.Objects.requireNonNull(xVar, "response == null");
        return "HTTP " + xVar.b() + " " + xVar.g();
    }
}
