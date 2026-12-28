package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class r extends kotlin.collections.q {
    public static java.util.ArrayList g(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new java.util.ArrayList() : new java.util.ArrayList(new kotlin.collections.C2699h(elements, true));
    }

    public static final java.util.Collection h(java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "<this>");
        return new kotlin.collections.C2699h(objArr, false);
    }

    public static final int i(java.util.List list, java.lang.Comparable comparable, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        s(list.size(), i9, i10);
        int i11 = i10 - 1;
        while (i9 <= i11) {
            int i12 = (i9 + i11) >>> 1;
            int a9 = u7.AbstractC3329a.a((java.lang.Comparable) list.get(i12), comparable);
            if (a9 < 0) {
                i9 = i12 + 1;
            } else {
                if (a9 <= 0) {
                    return i12;
                }
                i11 = i12 - 1;
            }
        }
        return -(i9 + 1);
    }

    public static /* synthetic */ int j(java.util.List list, java.lang.Comparable comparable, int i9, int i10, int i11, java.lang.Object obj) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = list.size();
        }
        return i(list, comparable, i9, i10);
    }

    public static java.util.List k() {
        return kotlin.collections.B.f27333a;
    }

    public static kotlin.ranges.IntRange l(java.util.Collection collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        return new kotlin.ranges.IntRange(0, collection.size() - 1);
    }

    public static int m(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    public static java.util.List n(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length > 0 ? kotlin.collections.C2704m.e(elements) : k();
    }

    public static java.util.List o(java.lang.Object obj) {
        return obj != null ? kotlin.collections.q.e(obj) : k();
    }

    public static java.util.List p(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return kotlin.collections.C2705n.x(elements);
    }

    public static java.util.List q(java.lang.Object... elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new java.util.ArrayList() : new java.util.ArrayList(new kotlin.collections.C2699h(elements, true));
    }

    public static final java.util.List r(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : kotlin.collections.q.e(list.get(0)) : k();
    }

    private static final void s(int i9, int i10, int i11) {
        if (i10 > i11) {
            throw new java.lang.IllegalArgumentException("fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
        }
        if (i10 < 0) {
            throw new java.lang.IndexOutOfBoundsException("fromIndex (" + i10 + ") is less than zero.");
        }
        if (i11 <= i9) {
            return;
        }
        throw new java.lang.IndexOutOfBoundsException("toIndex (" + i11 + ") is greater than size (" + i9 + ").");
    }

    public static void t() {
        throw new java.lang.ArithmeticException("Count overflow has happened.");
    }

    public static void u() {
        throw new java.lang.ArithmeticException("Index overflow has happened.");
    }
}
