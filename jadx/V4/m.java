package V4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m implements l {

    /* renamed from: b, reason: collision with root package name */
    private static final m f3022b = new m(null);

    /* renamed from: a, reason: collision with root package name */
    private final Object f3023a;

    private m(Object obj) {
        this.f3023a = obj;
    }

    public static l b(Object obj) {
        if (obj != null) {
            return new m(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // V4.o
    public final Object a() {
        return this.f3023a;
    }
}
