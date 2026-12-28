package V7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class m extends O7.E {

    /* renamed from: c, reason: collision with root package name */
    public static final V7.m f5166c = new V7.m();

    private m() {
    }

    @Override // O7.E
    public O7.E P(int i9) {
        T7.AbstractC0649o.a(i9);
        return i9 >= V7.l.f5161d ? this : super.P(i9);
    }

    @Override // O7.E
    public void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        V7.c.f5147i.V(runnable, V7.l.f5165h, false);
    }

    @Override // O7.E
    public void s(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        V7.c.f5147i.V(runnable, V7.l.f5165h, true);
    }
}
