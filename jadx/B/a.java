package B;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f75a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f76b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f77c;

    public a(int i5, long[] jArr, Object[] objArr) {
        this.f75a = i5;
        this.f76b = jArr;
        this.f77c = objArr;
    }

    private final int a(long j5) {
        int i5 = this.f75a - 1;
        if (i5 != -1) {
            int i6 = 0;
            if (i5 != 0) {
                while (i6 <= i5) {
                    int i7 = (i6 + i5) >>> 1;
                    long j6 = this.f76b[i7] - j5;
                    if (j6 < 0) {
                        i6 = i7 + 1;
                    } else {
                        if (j6 <= 0) {
                            return i7;
                        }
                        i5 = i7 - 1;
                    }
                }
                return -(i6 + 1);
            }
            long j7 = this.f76b[0];
            if (j7 == j5) {
                return 0;
            }
            if (j7 > j5) {
                return -2;
            }
        }
        return -1;
    }

    public final Object b(long j5) {
        int a5 = a(j5);
        if (a5 >= 0) {
            return this.f77c[a5];
        }
        return null;
    }
}
