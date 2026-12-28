package L7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final L7.k f2111a = new L7.k("INVARIANT", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final L7.k f2112b = new L7.k("IN", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final L7.k f2113c = new L7.k("OUT", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ L7.k[] f2114d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f2115e;

    static {
        L7.k[] a9 = a();
        f2114d = a9;
        f2115e = y7.AbstractC3489b.a(a9);
    }

    private k(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ L7.k[] a() {
        return new L7.k[]{f2111a, f2112b, f2113c};
    }

    public static L7.k valueOf(java.lang.String str) {
        return (L7.k) java.lang.Enum.valueOf(L7.k.class, str);
    }

    public static L7.k[] values() {
        return (L7.k[]) f2114d.clone();
    }
}
