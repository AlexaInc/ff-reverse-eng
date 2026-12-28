package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface N extends j$.util.O {
    @Override // java.util.Iterator, j$.util.InterfaceC2286x
    void forEachRemaining(java.util.function.Consumer consumer);

    void forEachRemaining(java.util.function.LongConsumer longConsumer);

    @Override // java.util.Iterator
    java.lang.Long next();

    long nextLong();
}
