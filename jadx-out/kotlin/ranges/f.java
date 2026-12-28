package kotlin.ranges;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class f extends kotlin.ranges.e {
    public static int b(int i9, int i10) {
        return i9 < i10 ? i10 : i9;
    }

    public static long c(long j9, long j10) {
        return j9 < j10 ? j10 : j9;
    }

    public static int d(int i9, int i10) {
        return i9 > i10 ? i10 : i9;
    }

    public static long e(long j9, long j10) {
        return j9 > j10 ? j10 : j9;
    }

    public static int f(int i9, int i10, int i11) {
        if (i10 <= i11) {
            return i9 < i10 ? i10 : i9 > i11 ? i11 : i9;
        }
        throw new java.lang.IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i11 + " is less than minimum " + i10 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
    }

    public static long g(long j9, long j10, long j11) {
        if (j10 <= j11) {
            return j9 < j10 ? j10 : j9 > j11 ? j11 : j9;
        }
        throw new java.lang.IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j11 + " is less than minimum " + j10 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
    }

    public static kotlin.ranges.c h(int i9, int i10) {
        return kotlin.ranges.c.f27384d.a(i9, i10, -1);
    }

    public static int i(kotlin.ranges.IntRange intRange, kotlin.random.c random) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intRange, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(random, "random");
        try {
            return kotlin.random.d.d(random, intRange);
        } catch (java.lang.IllegalArgumentException e9) {
            throw new java.util.NoSuchElementException(e9.getMessage());
        }
    }

    public static kotlin.ranges.c j(kotlin.ranges.c cVar, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cVar, "<this>");
        kotlin.ranges.e.a(i9 > 0, java.lang.Integer.valueOf(i9));
        kotlin.ranges.c.a aVar = kotlin.ranges.c.f27384d;
        int b9 = cVar.b();
        int c9 = cVar.c();
        if (cVar.d() <= 0) {
            i9 = -i9;
        }
        return aVar.a(b9, c9, i9);
    }

    public static kotlin.ranges.IntRange k(int i9, int i10) {
        return i10 <= Integer.MIN_VALUE ? kotlin.ranges.IntRange.f27376e.a() : new kotlin.ranges.IntRange(i9, i10 - 1);
    }
}
