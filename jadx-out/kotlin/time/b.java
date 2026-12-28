package kotlin.time;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j9, int i9) {
        return kotlin.time.a.f((j9 << 1) + i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j9) {
        return kotlin.time.a.f((j9 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j9) {
        return (-4611686018426L > j9 || j9 >= 4611686018427L) ? i(kotlin.ranges.d.g(j9, -4611686018427387903L, 4611686018427387903L)) : k(m(j9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j9) {
        return kotlin.time.a.f(j9 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j9) {
        return (-4611686018426999999L > j9 || j9 >= 4611686018427000000L) ? i(n(j9)) : k(j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j9) {
        return j9 * 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j9) {
        return j9 / 1000000;
    }

    public static final long o(int i9, N7.b unit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(N7.b.f2910e) <= 0 ? k(kotlin.time.c.b(i9, unit, N7.b.f2907b)) : p(i9, unit);
    }

    public static final long p(long j9, N7.b unit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
        N7.b bVar = N7.b.f2907b;
        long b9 = kotlin.time.c.b(4611686018426999999L, bVar, unit);
        return ((-b9) > j9 || j9 > b9) ? i(kotlin.ranges.d.g(kotlin.time.c.a(j9, unit, N7.b.f2909d), -4611686018427387903L, 4611686018427387903L)) : k(kotlin.time.c.b(j9, unit, bVar));
    }
}
