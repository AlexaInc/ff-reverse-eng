package C;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private int f207a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f208b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    private int[] f209c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    private int[] f210d;

    /* renamed from: e, reason: collision with root package name */
    private int f211e;

    public e() {
        int[] iArr = new int[16];
        int i9 = 0;
        while (i9 < 16) {
            int i10 = i9 + 1;
            iArr[i9] = i10;
            i9 = i10;
        }
        this.f210d = iArr;
    }

    private final int b() {
        int length = this.f210d.length;
        if (this.f211e >= length) {
            int i9 = length * 2;
            int[] iArr = new int[i9];
            int i10 = 0;
            while (i10 < i9) {
                int i11 = i10 + 1;
                iArr[i10] = i11;
                i10 = i11;
            }
            kotlin.collections.AbstractC2701j.k(this.f210d, iArr, 0, 0, 0, 14, null);
            this.f210d = iArr;
        }
        int i12 = this.f211e;
        this.f211e = this.f210d[i12];
        return i12;
    }

    private final void c(int i9) {
        int[] iArr = this.f208b;
        int length = iArr.length;
        if (i9 <= length) {
            return;
        }
        int i10 = length * 2;
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        kotlin.collections.AbstractC2701j.k(iArr, iArr2, 0, 0, 0, 14, null);
        kotlin.collections.AbstractC2701j.k(this.f209c, iArr3, 0, 0, 0, 14, null);
        this.f208b = iArr2;
        this.f209c = iArr3;
    }

    private final void d(int i9) {
        int[] iArr = this.f208b;
        int i10 = iArr[i9];
        while (i9 > 0) {
            int i11 = ((i9 + 1) >> 1) - 1;
            if (iArr[i11] <= i10) {
                return;
            }
            e(i11, i9);
            i9 = i11;
        }
    }

    private final void e(int i9, int i10) {
        int[] iArr = this.f208b;
        int[] iArr2 = this.f209c;
        int[] iArr3 = this.f210d;
        int i11 = iArr[i9];
        iArr[i9] = iArr[i10];
        iArr[i10] = i11;
        int i12 = iArr2[i9];
        iArr2[i9] = iArr2[i10];
        iArr2[i10] = i12;
        iArr3[iArr2[i9]] = i9;
        iArr3[iArr2[i10]] = i10;
    }

    public final int a(int i9) {
        c(this.f207a + 1);
        int i10 = this.f207a;
        this.f207a = i10 + 1;
        int b9 = b();
        this.f208b[i10] = i9;
        this.f209c[i10] = b9;
        this.f210d[b9] = i10;
        d(i10);
        return b9;
    }
}
