package j$.util.stream;

/* renamed from: j$.util.stream.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public interface InterfaceC2184g extends java.lang.AutoCloseable {
    boolean isParallel();

    java.util.Iterator iterator();

    j$.util.stream.InterfaceC2184g onClose(java.lang.Runnable runnable);

    j$.util.stream.InterfaceC2184g parallel();

    j$.util.stream.InterfaceC2184g sequential();

    j$.util.Spliterator spliterator();

    j$.util.stream.InterfaceC2184g unordered();
}
