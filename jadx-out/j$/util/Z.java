package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface Z extends j$.util.c0 {
    void forEachRemaining(java.util.function.LongConsumer longConsumer);

    boolean tryAdvance(java.util.function.LongConsumer longConsumer);

    @Override // j$.util.c0, j$.util.Spliterator
    j$.util.Z trySplit();
}
