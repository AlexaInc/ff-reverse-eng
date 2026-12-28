package z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z2.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC3505i implements n2.InterfaceC2995h {

    /* renamed from: b, reason: collision with root package name */
    public static final z2.EnumC3505i f33025b = new z2.EnumC3505i("SHARE_DIALOG", 0, 20130618);

    /* renamed from: c, reason: collision with root package name */
    public static final z2.EnumC3505i f33026c = new z2.EnumC3505i("PHOTOS", 1, 20140204);

    /* renamed from: d, reason: collision with root package name */
    public static final z2.EnumC3505i f33027d = new z2.EnumC3505i("VIDEO", 2, 20141028);

    /* renamed from: e, reason: collision with root package name */
    public static final z2.EnumC3505i f33028e = new z2.EnumC3505i("MULTIMEDIA", 3, 20160327);

    /* renamed from: f, reason: collision with root package name */
    public static final z2.EnumC3505i f33029f = new z2.EnumC3505i("HASHTAG", 4, 20160327);

    /* renamed from: g, reason: collision with root package name */
    public static final z2.EnumC3505i f33030g = new z2.EnumC3505i("LINK_SHARE_QUOTES", 5, 20160327);

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ z2.EnumC3505i[] f33031h;

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f33032i;

    /* renamed from: a, reason: collision with root package name */
    private final int f33033a;

    static {
        z2.EnumC3505i[] c9 = c();
        f33031h = c9;
        f33032i = y7.AbstractC3489b.a(c9);
    }

    private EnumC3505i(java.lang.String str, int i9, int i10) {
        this.f33033a = i10;
    }

    private static final /* synthetic */ z2.EnumC3505i[] c() {
        return new z2.EnumC3505i[]{f33025b, f33026c, f33027d, f33028e, f33029f, f33030g};
    }

    public static z2.EnumC3505i valueOf(java.lang.String str) {
        return (z2.EnumC3505i) java.lang.Enum.valueOf(z2.EnumC3505i.class, str);
    }

    public static z2.EnumC3505i[] values() {
        return (z2.EnumC3505i[]) f33031h.clone();
    }

    @Override // n2.InterfaceC2995h
    public int a() {
        return this.f33033a;
    }

    @Override // n2.InterfaceC2995h
    public java.lang.String b() {
        return "com.facebook.platform.action.request.FEED_DIALOG";
    }
}
