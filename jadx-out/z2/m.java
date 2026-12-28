package z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class m implements n2.InterfaceC2995h {

    /* renamed from: b, reason: collision with root package name */
    public static final z2.m f33039b = new z2.m("SHARE_STORY_ASSET", 0, 20170417);

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ z2.m[] f33040c;

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f33041d;

    /* renamed from: a, reason: collision with root package name */
    private final int f33042a;

    static {
        z2.m[] c9 = c();
        f33040c = c9;
        f33041d = y7.AbstractC3489b.a(c9);
    }

    private m(java.lang.String str, int i9, int i10) {
        this.f33042a = i10;
    }

    private static final /* synthetic */ z2.m[] c() {
        return new z2.m[]{f33039b};
    }

    public static z2.m valueOf(java.lang.String str) {
        return (z2.m) java.lang.Enum.valueOf(z2.m.class, str);
    }

    public static z2.m[] values() {
        return (z2.m[]) f33040c.clone();
    }

    @Override // n2.InterfaceC2995h
    public int a() {
        return this.f33042a;
    }

    @Override // n2.InterfaceC2995h
    public java.lang.String b() {
        return "com.facebook.platform.action.request.SHARE_STORY";
    }
}
