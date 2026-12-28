package n2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: n2.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC2201B {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2201B f22382b = new EnumC2201B("ContextChoose", 0, "context_choose");

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2201B f22383c = new EnumC2201B("JoinTournament", 1, "join_tournament");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumC2201B[] f22384d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.a f22385e;

    /* renamed from: a, reason: collision with root package name */
    private final String f22386a;

    static {
        EnumC2201B[] a5 = a();
        f22384d = a5;
        f22385e = y7.b.a(a5);
    }

    private EnumC2201B(String str, int i5, String str2) {
        this.f22386a = str2;
    }

    private static final /* synthetic */ EnumC2201B[] a() {
        return new EnumC2201B[]{f22382b, f22383c};
    }

    public static EnumC2201B valueOf(String str) {
        return (EnumC2201B) Enum.valueOf(EnumC2201B.class, str);
    }

    public static EnumC2201B[] values() {
        return (EnumC2201B[]) f22384d.clone();
    }

    public final String b() {
        return this.f22386a;
    }
}
