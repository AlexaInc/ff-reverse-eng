package p1;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f22792c = new f("Code", 0, "code", "code");

    /* renamed from: d, reason: collision with root package name */
    public static final f f22793d = new f("Token", 1, "token", "access_token");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ f[] f22794e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.a f22795f;

    /* renamed from: a, reason: collision with root package name */
    private final String f22796a;

    /* renamed from: b, reason: collision with root package name */
    private final String f22797b;

    static {
        f[] a5 = a();
        f22794e = a5;
        f22795f = y7.b.a(a5);
    }

    private f(String str, int i5, String str2, String str3) {
        this.f22796a = str2;
        this.f22797b = str3;
    }

    private static final /* synthetic */ f[] a() {
        return new f[]{f22792c, f22793d};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f22794e.clone();
    }

    public final String b() {
        return this.f22797b;
    }

    public final String c() {
        return this.f22796a;
    }
}
