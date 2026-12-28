package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class w extends kotlin.collections.v {
    public static boolean A(java.util.Collection collection, java.lang.Object[] elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return collection.addAll(kotlin.collections.C2704m.e(elements));
    }

    public static java.lang.Object B(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new java.util.NoSuchElementException("List is empty.");
        }
        return list.remove(kotlin.collections.r.m(list));
    }

    public static java.lang.Object C(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(kotlin.collections.r.m(list));
    }

    public static boolean z(java.util.Collection collection, java.lang.Iterable elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements instanceof java.util.Collection) {
            return collection.addAll((java.util.Collection) elements);
        }
        java.util.Iterator it = elements.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z9 = true;
            }
        }
        return z9;
    }
}
