package z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC3497a implements n2.InterfaceC2995h {

    /* renamed from: b, reason: collision with root package name */
    public static final z2.EnumC3497a f33003b = new z2.EnumC3497a("SHARE_CAMERA_EFFECT", 0, 20170417);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ z2.EnumC3497a[] f33004c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f33005d;

    /* renamed from: a, reason: collision with root package name */
    private final int f33006a;

    static {
        z2.EnumC3497a[] c9 = c();
        f33004c = c9;
        f33005d = y7.AbstractC3489b.a(c9);
    }

    private EnumC3497a(java.lang.String str, int i9, int i10) {
        this.f33006a = i10;
    }

    private static final /* synthetic */ z2.EnumC3497a[] c() {
        return new z2.EnumC3497a[]{f33003b};
    }

    public static z2.EnumC3497a valueOf(java.lang.String str) {
        return (z2.EnumC3497a) java.lang.Enum.valueOf(z2.EnumC3497a.class, str);
    }

    public static z2.EnumC3497a[] values() {
        return (z2.EnumC3497a[]) f33004c.clone();
    }

    @Override // n2.InterfaceC2995h
    public int a() {
        return this.f33006a;
    }

    @Override // n2.InterfaceC2995h
    public java.lang.String b() {
        return "com.facebook.platform.action.request.CAMERA_EFFECT";
    }
}
