package h1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* renamed from: h1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC2022b {

    /* renamed from: b, reason: collision with root package name */
    public static final h1.EnumC2022b f24299b = new h1.EnumC2022b("BIND", 0, "bind");

    /* renamed from: c, reason: collision with root package name */
    public static final h1.EnumC2022b f24300c = new h1.EnumC2022b("REBIND", 1, "rebind");

    /* renamed from: d, reason: collision with root package name */
    public static final h1.EnumC2022b f24301d = new h1.EnumC2022b("VERIFY", 2, "verify");

    /* renamed from: e, reason: collision with root package name */
    public static final h1.EnumC2022b f24302e = new h1.EnumC2022b("UNBIND", 3, "unbind");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ h1.EnumC2022b[] f24303f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f24304g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f24305a;

    static {
        h1.EnumC2022b[] a9 = a();
        f24303f = a9;
        f24304g = y7.AbstractC3489b.a(a9);
    }

    private EnumC2022b(java.lang.String str, int i9, java.lang.String str2) {
        this.f24305a = str2;
    }

    private static final /* synthetic */ h1.EnumC2022b[] a() {
        return new h1.EnumC2022b[]{f24299b, f24300c, f24301d, f24302e};
    }

    public static h1.EnumC2022b valueOf(java.lang.String str) {
        return (h1.EnumC2022b) java.lang.Enum.valueOf(h1.EnumC2022b.class, str);
    }

    public static h1.EnumC2022b[] values() {
        return (h1.EnumC2022b[]) f24303f.clone();
    }

    public final java.lang.String b() {
        return this.f24305a;
    }
}
