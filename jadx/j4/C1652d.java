package j4;

/* renamed from: j4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1652d extends W {

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1654f f19515c;

    C1652d(AbstractC1654f abstractC1654f, int i5) {
        super(abstractC1654f.size(), i5);
        this.f19515c = abstractC1654f;
    }

    @Override // j4.W
    protected final Object a(int i5) {
        return this.f19515c.get(i5);
    }
}
