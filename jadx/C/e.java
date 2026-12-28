package C;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private int f132a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f133b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    private int[] f134c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    private int[] f135d;

    /* renamed from: e, reason: collision with root package name */
    private int f136e;

    public e() {
        int[] iArr = new int[16];
        int i5 = 0;
        while (i5 < 16) {
            int i6 = i5 + 1;
            iArr[i5] = i6;
            i5 = i6;
        }
        this.f135d = iArr;
    }

    private final int b() {
        int length = this.f135d.length;
        if (this.f136e >= length) {
            int i5 = length * 2;
            int[] iArr = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr[i6] = i7;
                i6 = i7;
            }
            kotlin.collections.j.k(this.f135d, iArr, 0, 0, 0, 14, (Object) null);
            this.f135d = iArr;
        }
        int i8 = this.f136e;
        this.f136e = this.f135d[i8];
        return i8;
    }

    private final void c(int i5) {
        int[] iArr = this.f133b;
        int length = iArr.length;
        if (i5 <= length) {
            return;
        }
        int i6 = length * 2;
        int[] iArr2 = new int[i6];
        int[] iArr3 = new int[i6];
        kotlin.collections.j.k(iArr, iArr2, 0, 0, 0, 14, (Object) null);
        kotlin.collections.j.k(this.f134c, iArr3, 0, 0, 0, 14, (Object) null);
        this.f133b = iArr2;
        this.f134c = iArr3;
    }

    private final void d(int i5) {
        int[] iArr = this.f133b;
        int i6 = iArr[i5];
        while (i5 > 0) {
            int i7 = ((i5 + 1) >> 1) - 1;
            if (iArr[i7] <= i6) {
                return;
            }
            e(i7, i5);
            i5 = i7;
        }
    }

    private final void e(int i5, int i6) {
        int[] iArr = this.f133b;
        int[] iArr2 = this.f134c;
        int[] iArr3 = this.f135d;
        int i7 = iArr[i5];
        iArr[i5] = iArr[i6];
        iArr[i6] = i7;
        int i8 = iArr2[i5];
        iArr2[i5] = iArr2[i6];
        iArr2[i6] = i8;
        iArr3[iArr2[i5]] = i5;
        iArr3[iArr2[i6]] = i6;
    }

    public final int a(int i5) {
        c(this.f132a + 1);
        int i6 = this.f132a;
        this.f132a = i6 + 1;
        int b5 = b();
        this.f133b[i6] = i5;
        this.f134c[i6] = b5;
        this.f135d[b5] = i6;
        d(i6);
        return b5;
    }
}
