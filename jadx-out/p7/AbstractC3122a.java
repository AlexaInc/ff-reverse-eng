package p7;

/* renamed from: p7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3122a {

    /* renamed from: a, reason: collision with root package name */
    private static java.util.ArrayList f30170a = new java.util.ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private static final float[] f30171b = new float[2048];

    public static m7.C2955a a() {
        m7.C2955a c2955a;
        if (f30170a.isEmpty()) {
            return new m7.C2955a();
        }
        synchronized (f30170a) {
            c2955a = (m7.C2955a) f30170a.remove(r1.size() - 1);
        }
        return c2955a;
    }

    public static void b(m7.C2955a c2955a) {
        c2955a.c();
        synchronized (f30170a) {
            f30170a.add(c2955a);
        }
    }

    public static java.util.ArrayList c(long j9, int i9, int i10) {
        long j10 = (2048000000 / i10) / i9;
        long j11 = j9 / j10;
        if (j9 % j10 >= j10 / 2) {
            j11++;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i11 = 0; i11 < j11; i11++) {
            m7.C2955a a9 = a();
            a9.d(f30171b, 0, 2048);
            arrayList.add(a9);
        }
        return arrayList;
    }

    public static long d(long j9, int i9, int i10) {
        return (j9 * 1000) / ((2048000000 / i10) / i9);
    }
}
