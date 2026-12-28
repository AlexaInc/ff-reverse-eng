package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface W extends j$.util.c0 {
    void forEachRemaining(java.util.function.IntConsumer intConsumer);

    boolean tryAdvance(java.util.function.IntConsumer intConsumer);

    @Override // j$.util.c0, j$.util.Spliterator
    j$.util.W trySplit();
}
