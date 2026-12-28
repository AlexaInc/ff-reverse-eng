package j4;

/* renamed from: j4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2341d extends j4.W {

    /* renamed from: c, reason: collision with root package name */
    private final j4.AbstractC2343f f26034c;

    C2341d(j4.AbstractC2343f abstractC2343f, int i9) {
        super(abstractC2343f.size(), i9);
        this.f26034c = abstractC2343f;
    }

    @Override // j4.W
    protected final java.lang.Object a(int i9) {
        return this.f26034c.get(i9);
    }
}
