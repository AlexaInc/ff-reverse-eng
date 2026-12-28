package M7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class p extends M7.n {

    public static final class a implements java.lang.Iterable, H7.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.Sequence f2663a;

        public a(kotlin.sequences.Sequence sequence) {
            this.f2663a = sequence;
        }

        @Override // java.lang.Iterable
        public java.util.Iterator iterator() {
            return this.f2663a.iterator();
        }
    }

    public static final class b implements kotlin.sequences.Sequence {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.Sequence f2664a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.Comparator f2665b;

        b(kotlin.sequences.Sequence sequence, java.util.Comparator comparator) {
            this.f2664a = sequence;
            this.f2665b = comparator;
        }

        @Override // kotlin.sequences.Sequence
        public java.util.Iterator iterator() {
            java.util.List y9 = M7.p.y(this.f2664a);
            kotlin.collections.CollectionsKt.y(y9, this.f2665b);
            return y9.iterator();
        }
    }

    public static java.lang.Iterable k(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        return new M7.p.a(sequence);
    }

    public static kotlin.sequences.Sequence l(kotlin.sequences.Sequence sequence, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        if (i9 >= 0) {
            return i9 == 0 ? sequence : sequence instanceof M7.c ? ((M7.c) sequence).a(i9) : new M7.b(sequence, i9);
        }
        throw new java.lang.IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
    }

    public static kotlin.sequences.Sequence m(kotlin.sequences.Sequence sequence, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new M7.e(sequence, true, predicate);
    }

    public static final kotlin.sequences.Sequence n(kotlin.sequences.Sequence sequence, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new M7.e(sequence, false, predicate);
    }

    public static final kotlin.sequences.Sequence o(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.sequences.Sequence n9 = n(sequence, new kotlin.jvm.functions.Function1() { // from class: M7.o
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                boolean p9;
                p9 = M7.p.p(obj);
                return java.lang.Boolean.valueOf(p9);
            }
        });
        kotlin.jvm.internal.Intrinsics.d(n9, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return n9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(java.lang.Object obj) {
        return obj == null;
    }

    public static final java.lang.Appendable q(kotlin.sequences.Sequence sequence, java.lang.Appendable buffer, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (java.lang.Object obj : sequence) {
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

    public static final java.lang.String r(kotlin.sequences.Sequence sequence, java.lang.CharSequence separator, java.lang.CharSequence prefix, java.lang.CharSequence postfix, int i9, java.lang.CharSequence truncated, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(separator, "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(postfix, "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((java.lang.StringBuilder) q(sequence, new java.lang.StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
    }

    public static /* synthetic */ java.lang.String s(kotlin.sequences.Sequence sequence, java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2, java.lang.CharSequence charSequence3, int i9, java.lang.CharSequence charSequence4, kotlin.jvm.functions.Function1 function1, int i10, java.lang.Object obj) {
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
        return r(sequence, charSequence, charSequence2, charSequence3, i9, charSequence5, function12);
    }

    public static kotlin.sequences.Sequence t(kotlin.sequences.Sequence sequence, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transform, "transform");
        return new M7.q(sequence, transform);
    }

    public static kotlin.sequences.Sequence u(kotlin.sequences.Sequence sequence, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transform, "transform");
        return o(new M7.q(sequence, transform));
    }

    public static kotlin.sequences.Sequence v(kotlin.sequences.Sequence sequence, java.util.Comparator comparator) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(comparator, "comparator");
        return new M7.p.b(sequence, comparator);
    }

    public static final java.util.Collection w(kotlin.sequences.Sequence sequence, java.util.Collection destination) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(destination, "destination");
        java.util.Iterator it = sequence.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static java.util.List x(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        java.util.Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return kotlin.collections.CollectionsKt.k();
        }
        java.lang.Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.CollectionsKt.e(next);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final java.util.List y(kotlin.sequences.Sequence sequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "<this>");
        return (java.util.List) w(sequence, new java.util.ArrayList());
    }
}
