package p1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final p1.f f30120c = new p1.f("Code", 0, "code", "code");

    /* renamed from: d, reason: collision with root package name */
    public static final p1.f f30121d = new p1.f("Token", 1, "token", "access_token");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ p1.f[] f30122e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f30123f;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30124a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30125b;

    static {
        p1.f[] a9 = a();
        f30122e = a9;
        f30123f = y7.AbstractC3489b.a(a9);
    }

    private f(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3) {
        this.f30124a = str2;
        this.f30125b = str3;
    }

    private static final /* synthetic */ p1.f[] a() {
        return new p1.f[]{f30120c, f30121d};
    }

    public static p1.f valueOf(java.lang.String str) {
        return (p1.f) java.lang.Enum.valueOf(p1.f.class, str);
    }

    public static p1.f[] values() {
        return (p1.f[]) f30122e.clone();
    }

    public final java.lang.String b() {
        return this.f30125b;
    }

    public final java.lang.String c() {
        return this.f30124a;
    }
}
