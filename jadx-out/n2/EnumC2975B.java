package n2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: n2.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC2975B {

    /* renamed from: b, reason: collision with root package name */
    public static final n2.EnumC2975B f29390b = new n2.EnumC2975B("ContextChoose", 0, "context_choose");

    /* renamed from: c, reason: collision with root package name */
    public static final n2.EnumC2975B f29391c = new n2.EnumC2975B("JoinTournament", 1, "join_tournament");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ n2.EnumC2975B[] f29392d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f29393e;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f29394a;

    static {
        n2.EnumC2975B[] a9 = a();
        f29392d = a9;
        f29393e = y7.AbstractC3489b.a(a9);
    }

    private EnumC2975B(java.lang.String str, int i9, java.lang.String str2) {
        this.f29394a = str2;
    }

    private static final /* synthetic */ n2.EnumC2975B[] a() {
        return new n2.EnumC2975B[]{f29390b, f29391c};
    }

    public static n2.EnumC2975B valueOf(java.lang.String str) {
        return (n2.EnumC2975B) java.lang.Enum.valueOf(n2.EnumC2975B.class, str);
    }

    public static n2.EnumC2975B[] values() {
        return (n2.EnumC2975B[]) f29392d.clone();
    }

    public final java.lang.String b() {
        return this.f29394a;
    }
}
