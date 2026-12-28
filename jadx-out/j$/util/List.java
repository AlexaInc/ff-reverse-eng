package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface List<E> extends j$.util.Collection<E> {
    void replaceAll(java.util.function.UnaryOperator<E> unaryOperator);

    void sort(java.util.Comparator<? super E> comparator);

    /* renamed from: j$.util.List$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$replaceAll(java.util.List list, java.util.function.UnaryOperator unaryOperator) {
            j$.util.Objects.requireNonNull(unaryOperator);
            java.util.ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                listIterator.set(unaryOperator.apply(listIterator.next()));
            }
        }

        public static void $default$sort(java.util.List list, java.util.Comparator comparator) {
            java.lang.Object[] array = list.toArray();
            java.util.Arrays.sort(array, comparator);
            java.util.ListIterator<E> listIterator = list.listIterator();
            for (java.lang.Object obj : array) {
                listIterator.next();
                listIterator.set(obj);
            }
        }
    }
}
