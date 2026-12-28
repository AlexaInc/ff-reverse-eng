package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface J extends j$.util.O {
    @Override // java.util.Iterator, j$.util.InterfaceC2286x
    void forEachRemaining(java.util.function.Consumer consumer);

    void forEachRemaining(java.util.function.IntConsumer intConsumer);

    @Override // java.util.Iterator
    java.lang.Integer next();

    int nextInt();
}
