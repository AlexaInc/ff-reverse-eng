package w7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: w7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class EnumC3384a {

    /* renamed from: a, reason: collision with root package name */
    public static final w7.EnumC3384a f32005a = new w7.EnumC3384a("COROUTINE_SUSPENDED", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final w7.EnumC3384a f32006b = new w7.EnumC3384a("UNDECIDED", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final w7.EnumC3384a f32007c = new w7.EnumC3384a("RESUMED", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ w7.EnumC3384a[] f32008d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f32009e;

    static {
        w7.EnumC3384a[] a9 = a();
        f32008d = a9;
        f32009e = y7.AbstractC3489b.a(a9);
    }

    private EnumC3384a(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ w7.EnumC3384a[] a() {
        return new w7.EnumC3384a[]{f32005a, f32006b, f32007c};
    }

    public static w7.EnumC3384a valueOf(java.lang.String str) {
        return (w7.EnumC3384a) java.lang.Enum.valueOf(w7.EnumC3384a.class, str);
    }

    public static w7.EnumC3384a[] values() {
        return (w7.EnumC3384a[]) f32008d.clone();
    }
}
