package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface T extends j$.util.c0 {
    void forEachRemaining(java.util.function.DoubleConsumer doubleConsumer);

    boolean tryAdvance(java.util.function.DoubleConsumer doubleConsumer);

    @Override // j$.util.c0, j$.util.Spliterator
    j$.util.T trySplit();
}
