package z2;

import n2.InterfaceC2221h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC2524a implements InterfaceC2221h {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2524a f24085b = new EnumC2524a("SHARE_CAMERA_EFFECT", 0, 20170417);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ EnumC2524a[] f24086c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.a f24087d;

    /* renamed from: a, reason: collision with root package name */
    private final int f24088a;

    static {
        EnumC2524a[] c5 = c();
        f24086c = c5;
        f24087d = y7.b.a(c5);
    }

    private EnumC2524a(String str, int i5, int i6) {
        this.f24088a = i6;
    }

    private static final /* synthetic */ EnumC2524a[] c() {
        return new EnumC2524a[]{f24085b};
    }

    public static EnumC2524a valueOf(String str) {
        return (EnumC2524a) Enum.valueOf(EnumC2524a.class, str);
    }

    public static EnumC2524a[] values() {
        return (EnumC2524a[]) f24086c.clone();
    }

    @Override // n2.InterfaceC2221h
    public int a() {
        return this.f24088a;
    }

    @Override // n2.InterfaceC2221h
    public String b() {
        return "com.facebook.platform.action.request.CAMERA_EFFECT";
    }
}
