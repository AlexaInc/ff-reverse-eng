package f8;

/* renamed from: f8.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1965h extends Z7.E {

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f23927c;

    /* renamed from: d, reason: collision with root package name */
    private final long f23928d;

    /* renamed from: e, reason: collision with root package name */
    private final o8.InterfaceC3067g f23929e;

    public C1965h(java.lang.String str, long j9, o8.InterfaceC3067g source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        this.f23927c = str;
        this.f23928d = j9;
        this.f23929e = source;
    }

    @Override // Z7.E
    public long e() {
        return this.f23928d;
    }

    @Override // Z7.E
    public Z7.x f() {
        java.lang.String str = this.f23927c;
        if (str != null) {
            return Z7.x.f6387e.b(str);
        }
        return null;
    }

    @Override // Z7.E
    public o8.InterfaceC3067g h() {
        return this.f23929e;
    }
}
