package X7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class f extends T7.D {

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f5662e;

    public f(long j9, X7.f fVar, int i9) {
        super(j9, fVar, i9);
        int i10;
        i10 = X7.e.f5661f;
        this.f5662e = new java.util.concurrent.atomic.AtomicReferenceArray(i10);
    }

    @Override // T7.D
    public int r() {
        int i9;
        i9 = X7.e.f5661f;
        return i9;
    }

    @Override // T7.D
    public void s(int i9, java.lang.Throwable th, kotlin.coroutines.CoroutineContext coroutineContext) {
        T7.G g9;
        g9 = X7.e.f5660e;
        v().set(i9, g9);
        t();
    }

    public java.lang.String toString() {
        return "SemaphoreSegment[id=" + this.f4615c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray v() {
        return this.f5662e;
    }
}
