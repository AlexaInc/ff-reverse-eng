package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public class CollectionsKt___CollectionsKt extends kotlin.collections.y {

    public static final class a implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Iterable f27335a;

        public a(java.lang.Iterable iterable) {
            this.f27335a = iterable;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            return this.f27335a.iterator();
        }
    }

    public static kotlin.sequences.Sequence E(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return new kotlin.collections.CollectionsKt___CollectionsKt.a(iterable);
    }

    public static boolean F(java.lang.Iterable iterable, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof java.util.Collection ? ((java.util.Collection) iterable).contains(obj) : R(iterable, obj) >= 0;
    }

    public static java.util.List G(java.lang.Iterable iterable, int i9) {
        java.util.ArrayList arrayList;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return m0(iterable);
        }
        if (iterable instanceof java.util.Collection) {
            int size = ((java.util.Collection) iterable).size() - i9;
            if (size <= 0) {
                return kotlin.collections.r.k();
            }
            if (size == 1) {
                return kotlin.collections.q.e(W(iterable));
            }
            arrayList = new java.util.ArrayList(size);
            if (iterable instanceof java.util.List) {
                if (iterable instanceof java.util.RandomAccess) {
                    java.util.List list = (java.util.List) iterable;
                    int size2 = list.size();
                    while (i9 < size2) {
                        arrayList.add(list.get(i9));
                        i9++;
                    }
                } else {
                    java.util.ListIterator listIterator = ((java.util.List) iterable).listIterator(i9);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new java.util.ArrayList();
        }
        int i10 = 0;
        for (java.lang.Object obj : iterable) {
            if (i10 >= i9) {
                arrayList.add(obj);
            } else {
                i10++;
            }
        }
        return kotlin.collections.r.r(arrayList);
    }

    public static java.util.List H(java.util.List list, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (i9 >= 0) {
            return j0(list, kotlin.ranges.d.b(list.size() - i9, 0));
        }
        throw new java.lang.IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
    }

    public static final java.lang.Object I(java.lang.Iterable iterable, final int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof java.util.List ? ((java.util.List) iterable).get(i9) : K(iterable, i9, new kotlin.jvm.functions.Function1() { // from class: kotlin.collections.z
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.Object J9;
                J9 = kotlin.collections.CollectionsKt___CollectionsKt.J(i9, ((java.lang.Integer) obj).intValue());
                return J9;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object J(int i9, int i10) {
        throw new java.lang.IndexOutOfBoundsException("Collection doesn't contain element at index " + i9 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
    }

    public static final java.lang.Object K(java.lang.Iterable iterable, int i9, kotlin.jvm.functions.Function1 defaultValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (iterable instanceof java.util.List) {
            java.util.List list = (java.util.List) iterable;
            return (i9 < 0 || i9 >= list.size()) ? defaultValue.invoke(java.lang.Integer.valueOf(i9)) : list.get(i9);
        }
        if (i9 < 0) {
            return defaultValue.invoke(java.lang.Integer.valueOf(i9));
        }
        int i10 = 0;
        for (java.lang.Object obj : iterable) {
            int i11 = i10 + 1;
            if (i9 == i10) {
                return obj;
            }
            i10 = i11;
        }
        return defaultValue.invoke(java.lang.Integer.valueOf(i9));
    }

    public static java.util.List L(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return (java.util.List) M(iterable, new java.util.ArrayList());
    }

    public static final java.util.Collection M(java.lang.Iterable iterable, java.util.Collection destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        for (java.lang.Object obj : iterable) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static java.lang.Object N(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof java.util.List) {
            return O((java.util.List) iterable);
        }
        java.util.Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new java.util.NoSuchElementException("Collection is empty.");
    }

    public static java.lang.Object O(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new java.util.NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static java.lang.Object P(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof java.util.List) {
            java.util.List list = (java.util.List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        java.util.Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static java.lang.Object Q(java.lang.Iterable iterable, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (java.lang.Object obj : iterable) {
            if (((java.lang.Boolean) predicate.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        return null;
    }

    public static final int R(java.lang.Iterable iterable, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof java.util.List) {
            return ((java.util.List) iterable).indexOf(obj);
        }
        int i9 = 0;
        for (java.lang.Object obj2 : iterable) {
            if (i9 < 0) {
                kotlin.collections.r.u();
            }
            if (kotlin.jvm.internal.Intrinsics.a(obj, obj2)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public static final java.lang.Appendable S(java.lang.Iterable iterable, java.lang.Appendable buffer, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (java.lang.Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            kotlin.text.StringsKt.a(buffer, obj, function1);
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final java.lang.String U(java.lang.Iterable iterable, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((java.lang.StringBuilder) S(iterable, new java.lang.StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
    }

    public static /* synthetic */ java.lang.String V(java.lang.Iterable iterable, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i10 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i10 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        java.lang.CharSequence charSequence5 = charSequence4;
        kotlin.jvm.functions.Function1 function12 = function1;
        return U(iterable, charSequence, charSequence2, charSequence3, i9, charSequence5, function12);
    }

    public static final java.lang.Object W(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof java.util.List) {
            return X((java.util.List) iterable);
        }
        java.util.Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new java.util.NoSuchElementException("Collection is empty.");
        }
        java.lang.Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static java.lang.Object X(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new java.util.NoSuchElementException("List is empty.");
        }
        return list.get(kotlin.collections.r.m(list));
    }

    public static java.lang.Comparable Y(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        java.util.Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        java.lang.Comparable comparable = (java.lang.Comparable) it.next();
        while (it.hasNext()) {
            java.lang.Comparable comparable2 = (java.lang.Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static java.util.List Z(java.lang.Iterable iterable, java.lang.Iterable elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        if (iterable instanceof java.util.Collection) {
            return a0((java.util.Collection) iterable, elements);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        kotlin.collections.w.z(arrayList, iterable);
        kotlin.collections.w.z(arrayList, elements);
        return arrayList;
    }

    public static java.util.List a0(java.util.Collection collection, java.lang.Iterable elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        if (!(elements instanceof java.util.Collection)) {
            java.util.ArrayList arrayList = new java.util.ArrayList(collection);
            kotlin.collections.w.z(arrayList, elements);
            return arrayList;
        }
        java.util.Collection collection2 = (java.util.Collection) elements;
        java.util.ArrayList arrayList2 = new java.util.ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static java.util.List b0(java.util.Collection collection, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        java.util.ArrayList arrayList = new java.util.ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static java.lang.Object c0(java.util.Collection collection, kotlin.random.c random) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(random, "random");
        if (collection.isEmpty()) {
            throw new java.util.NoSuchElementException("Collection is empty.");
        }
        return I(collection, random.d(collection.size()));
    }

    public static java.lang.Object d0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof java.util.List) {
            return e0((java.util.List) iterable);
        }
        java.util.Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new java.util.NoSuchElementException("Collection is empty.");
        }
        java.lang.Object next = it.next();
        if (it.hasNext()) {
            throw new java.lang.IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final java.lang.Object e0(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new java.util.NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new java.lang.IllegalArgumentException("List has more than one element.");
    }

    public static java.lang.Object f0(java.util.List list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T> T firstOrNull(@org.jetbrains.annotations.NotNull java.util.List<? extends T> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static java.util.List g0(java.util.List list, kotlin.ranges.IntRange indices) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? kotlin.collections.r.k() : m0(list.subList(indices.h().intValue(), indices.g().intValue() + 1));
    }

    public static java.util.List h0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof java.util.Collection)) {
            java.util.List n02 = n0(iterable);
            kotlin.collections.v.x(n02);
            return n02;
        }
        java.util.Collection collection = (java.util.Collection) iterable;
        if (collection.size() <= 1) {
            return m0(iterable);
        }
        java.lang.Object[] array = collection.toArray(new java.lang.Comparable[0]);
        kotlin.collections.C2704m.r((java.lang.Comparable[]) array);
        return kotlin.collections.C2704m.e(array);
    }

    public static java.util.List i0(java.lang.Iterable iterable, java.util.Comparator comparator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!(iterable instanceof java.util.Collection)) {
            java.util.List n02 = n0(iterable);
            kotlin.collections.v.y(n02, comparator);
            return n02;
        }
        java.util.Collection collection = (java.util.Collection) iterable;
        if (collection.size() <= 1) {
            return m0(iterable);
        }
        java.lang.Object[] array = collection.toArray(new java.lang.Object[0]);
        kotlin.collections.C2704m.s(array, comparator);
        return kotlin.collections.C2704m.e(array);
    }

    public static java.util.List j0(java.lang.Iterable iterable, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return kotlin.collections.r.k();
        }
        if (iterable instanceof java.util.Collection) {
            if (i9 >= ((java.util.Collection) iterable).size()) {
                return m0(iterable);
            }
            if (i9 == 1) {
                return kotlin.collections.q.e(N(iterable));
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i9);
        java.util.Iterator it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        return kotlin.collections.r.r(arrayList);
    }

    public static final java.util.Collection k0(java.lang.Iterable iterable, java.util.Collection destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.util.Iterator it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static int[] l0(java.util.Collection collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        int[] iArr = new int[collection.size()];
        java.util.Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = ((java.lang.Number) it.next()).intValue();
            i9++;
        }
        return iArr;
    }

    public static java.util.List m0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof java.util.Collection)) {
            return kotlin.collections.r.r(n0(iterable));
        }
        java.util.Collection collection = (java.util.Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return kotlin.collections.r.k();
        }
        if (size != 1) {
            return o0(collection);
        }
        return kotlin.collections.q.e(iterable instanceof java.util.List ? ((java.util.List) iterable).get(0) : collection.iterator().next());
    }

    public static final java.util.List n0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof java.util.Collection ? o0((java.util.Collection) iterable) : (java.util.List) k0(iterable, new java.util.ArrayList());
    }

    public static java.util.List o0(java.util.Collection collection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "<this>");
        return new java.util.ArrayList(collection);
    }

    public static java.util.Set p0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof java.util.Collection ? new java.util.LinkedHashSet((java.util.Collection) iterable) : (java.util.Set) k0(iterable, new java.util.LinkedHashSet());
    }

    public static java.util.Set q0(java.lang.Iterable iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof java.util.Collection)) {
            return kotlin.collections.N.h((java.util.Set) k0(iterable, new java.util.LinkedHashSet()));
        }
        java.util.Collection collection = (java.util.Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return kotlin.collections.N.e();
        }
        if (size != 1) {
            return (java.util.Set) k0(iterable, new java.util.LinkedHashSet(kotlin.collections.H.e(collection.size())));
        }
        return kotlin.collections.M.d(iterable instanceof java.util.List ? ((java.util.List) iterable).get(0) : collection.iterator().next());
    }

    public static java.util.List r0(java.lang.Iterable iterable, java.lang.Iterable other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        java.util.Iterator it = iterable.iterator();
        java.util.Iterator it2 = other.iterator();
        java.util.ArrayList arrayList = new java.util.ArrayList(java.lang.Math.min(kotlin.collections.s.v(iterable, 10), kotlin.collections.s.v(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(s7.AbstractC3248u.a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
