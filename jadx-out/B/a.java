package B;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f89a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f90b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f91c;

    public a(int i9, long[] jArr, java.lang.Object[] objArr) {
        this.f89a = i9;
        this.f90b = jArr;
        this.f91c = objArr;
    }

    private final int a(long j9) {
        int i9 = this.f89a - 1;
        if (i9 != -1) {
            int i10 = 0;
            if (i9 != 0) {
                while (i10 <= i9) {
                    int i11 = (i10 + i9) >>> 1;
                    long j10 = this.f90b[i11] - j9;
                    if (j10 < 0) {
                        i10 = i11 + 1;
                    } else {
                        if (j10 <= 0) {
                            return i11;
                        }
                        i9 = i11 - 1;
                    }
                }
                return -(i10 + 1);
            }
            long j11 = this.f90b[0];
            if (j11 == j9) {
                return 0;
            }
            if (j11 > j9) {
                return -2;
            }
        }
        return -1;
    }

    public final java.lang.Object b(long j9) {
        int a9 = a(j9);
        if (a9 >= 0) {
            return this.f91c[a9];
        }
        return null;
    }
}
