package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface Collection<E> {
    void forEach(java.util.function.Consumer<? super E> consumer);

    j$.util.stream.Stream<E> parallelStream();

    boolean removeIf(java.util.function.Predicate<? super E> predicate);

    j$.util.Spliterator<E> spliterator();

    j$.util.stream.Stream<E> stream();

    <T> T[] toArray(java.util.function.IntFunction<T[]> intFunction);

    /* renamed from: j$.util.Collection$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$removeIf(java.util.Collection collection, java.util.function.Predicate predicate) {
            j$.util.Objects.requireNonNull(predicate);
            java.util.Iterator<E> it = collection.iterator();
            boolean z9 = false;
            while (it.hasNext()) {
                if (predicate.test(it.next())) {
                    it.remove();
                    z9 = true;
                }
            }
            return z9;
        }

        public static j$.util.stream.Stream $default$stream(java.util.Collection collection) {
            j$.util.Spliterator c02 = j$.com.android.tools.r8.a.c0(collection);
            j$.util.Objects.requireNonNull(c02);
            return new j$.util.stream.X1(c02, j$.util.stream.U2.p(c02), false);
        }

        public static j$.util.stream.Stream $default$parallelStream(java.util.Collection collection) {
            j$.util.Spliterator c02 = j$.com.android.tools.r8.a.c0(collection);
            j$.util.Objects.requireNonNull(c02);
            return new j$.util.stream.X1(c02, j$.util.stream.U2.p(c02), true);
        }
    }
}
