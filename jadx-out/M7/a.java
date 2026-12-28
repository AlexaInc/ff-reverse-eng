package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f2638a;

    public a(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f2638a = new java.util.concurrent.atomic.AtomicReference(sequence);
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        kotlin.sequences.Sequence sequence = (kotlin.sequences.Sequence) this.f2638a.getAndSet(null);
        if (sequence != null) {
            return sequence.iterator();
        }
        throw new java.lang.IllegalStateException("This sequence can be consumed only once.");
    }
}
