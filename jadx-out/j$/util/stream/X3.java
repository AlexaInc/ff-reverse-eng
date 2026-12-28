package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class X3 implements j$.util.Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.Spliterator f25685a;

    /* renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f25686b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25687c;

    /* renamed from: d, reason: collision with root package name */
    public int f25688d;

    public abstract j$.util.Spliterator c(j$.util.Spliterator spliterator);

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i9) {
        return j$.com.android.tools.r8.a.n(this, i9);
    }

    @Override // j$.util.Spliterator
    public void forEachRemaining(java.util.function.Consumer consumer) {
        while (tryAdvance(consumer)) {
        }
    }

    public X3(j$.util.Spliterator spliterator) {
        this.f25687c = true;
        this.f25685a = spliterator;
        this.f25686b = new java.util.concurrent.atomic.AtomicBoolean();
    }

    public X3(j$.util.Spliterator spliterator, j$.util.stream.X3 x32) {
        this.f25687c = true;
        this.f25685a = spliterator;
        x32.getClass();
        this.f25686b = x32.f25686b;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f25685a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f25685a.characteristics() & (-16449);
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        return this.f25685a.getComparator();
    }

    @Override // j$.util.Spliterator
    public j$.util.Spliterator trySplit() {
        j$.util.Spliterator trySplit = this.f25685a.trySplit();
        if (trySplit != null) {
            return c(trySplit);
        }
        return null;
    }

    public final boolean b() {
        return (this.f25688d == 0 && this.f25686b.get()) ? false : true;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.W trySplit() {
        return (j$.util.W) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.Z trySplit() {
        return (j$.util.Z) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.T trySplit() {
        return (j$.util.T) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.c0 trySplit() {
        return (j$.util.c0) trySplit();
    }
}
