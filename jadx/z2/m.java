package z2;

import n2.InterfaceC2221h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m implements InterfaceC2221h {

    /* renamed from: b, reason: collision with root package name */
    public static final m f24121b = new m("SHARE_STORY_ASSET", 0, 20170417);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ m[] f24122c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.a f24123d;

    /* renamed from: a, reason: collision with root package name */
    private final int f24124a;

    static {
        m[] c5 = c();
        f24122c = c5;
        f24123d = y7.b.a(c5);
    }

    private m(String str, int i5, int i6) {
        this.f24124a = i6;
    }

    private static final /* synthetic */ m[] c() {
        return new m[]{f24121b};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f24122c.clone();
    }

    @Override // n2.InterfaceC2221h
    public int a() {
        return this.f24124a;
    }

    @Override // n2.InterfaceC2221h
    public String b() {
        return "com.facebook.platform.action.request.SHARE_STORY";
    }
}
