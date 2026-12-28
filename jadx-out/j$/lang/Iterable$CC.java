package j$.lang;

/* renamed from: j$.lang.Iterable$-CC, reason: invalid class name */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class Iterable$CC {
    public static void $default$forEach(java.lang.Iterable iterable, java.util.function.Consumer consumer) {
        j$.util.Objects.requireNonNull(consumer);
        java.util.Iterator it = iterable.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }
}
