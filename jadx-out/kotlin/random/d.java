package kotlin.random;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {
    public static final java.lang.String a(java.lang.Object from, java.lang.Object until) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(from, "from");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static final void b(int i9, int i10) {
        if (i10 <= i9) {
            throw new java.lang.IllegalArgumentException(a(java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)).toString());
        }
    }

    public static final int c(int i9) {
        return 31 - java.lang.Integer.numberOfLeadingZeros(i9);
    }

    public static final int d(kotlin.random.c cVar, kotlin.ranges.IntRange range) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cVar, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            return range.c() < Integer.MAX_VALUE ? cVar.e(range.b(), range.c() + 1) : range.b() > Integer.MIN_VALUE ? cVar.e(range.b() - 1, range.c()) + 1 : cVar.c();
        }
        throw new java.lang.IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    public static final int e(int i9, int i10) {
        return (i9 >>> (32 - i10)) & ((-i10) >> 31);
    }
}
