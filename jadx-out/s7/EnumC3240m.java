package s7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s7.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class EnumC3240m {

    /* renamed from: a, reason: collision with root package name */
    public static final s7.EnumC3240m f30725a = new s7.EnumC3240m("SYNCHRONIZED", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final s7.EnumC3240m f30726b = new s7.EnumC3240m("PUBLICATION", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final s7.EnumC3240m f30727c = new s7.EnumC3240m("NONE", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ s7.EnumC3240m[] f30728d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f30729e;

    static {
        s7.EnumC3240m[] a9 = a();
        f30728d = a9;
        f30729e = y7.AbstractC3489b.a(a9);
    }

    private EnumC3240m(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ s7.EnumC3240m[] a() {
        return new s7.EnumC3240m[]{f30725a, f30726b, f30727c};
    }

    public static s7.EnumC3240m valueOf(java.lang.String str) {
        return (s7.EnumC3240m) java.lang.Enum.valueOf(s7.EnumC3240m.class, str);
    }

    public static s7.EnumC3240m[] values() {
        return (s7.EnumC3240m[]) f30728d.clone();
    }
}
