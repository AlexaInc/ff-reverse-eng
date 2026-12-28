package z2;

import n2.InterfaceC2221h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z2.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC2532i implements InterfaceC2221h {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2532i f24107b = new EnumC2532i("SHARE_DIALOG", 0, 20130618);

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2532i f24108c = new EnumC2532i("PHOTOS", 1, 20140204);

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC2532i f24109d = new EnumC2532i("VIDEO", 2, 20141028);

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC2532i f24110e = new EnumC2532i("MULTIMEDIA", 3, 20160327);

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC2532i f24111f = new EnumC2532i("HASHTAG", 4, 20160327);

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC2532i f24112g = new EnumC2532i("LINK_SHARE_QUOTES", 5, 20160327);

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumC2532i[] f24113h;

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ y7.a f24114i;

    /* renamed from: a, reason: collision with root package name */
    private final int f24115a;

    static {
        EnumC2532i[] c5 = c();
        f24113h = c5;
        f24114i = y7.b.a(c5);
    }

    private EnumC2532i(String str, int i5, int i6) {
        this.f24115a = i6;
    }

    private static final /* synthetic */ EnumC2532i[] c() {
        return new EnumC2532i[]{f24107b, f24108c, f24109d, f24110e, f24111f, f24112g};
    }

    public static EnumC2532i valueOf(String str) {
        return (EnumC2532i) Enum.valueOf(EnumC2532i.class, str);
    }

    public static EnumC2532i[] values() {
        return (EnumC2532i[]) f24113h.clone();
    }

    @Override // n2.InterfaceC2221h
    public int a() {
        return this.f24115a;
    }

    @Override // n2.InterfaceC2221h
    public String b() {
        return "com.facebook.platform.action.request.FEED_DIALOG";
    }
}
