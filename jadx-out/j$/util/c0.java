package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface c0 extends j$.util.Spliterator {
    void forEachRemaining(java.lang.Object obj);

    boolean tryAdvance(java.lang.Object obj);

    @Override // j$.util.Spliterator
    j$.util.c0 trySplit();
}
