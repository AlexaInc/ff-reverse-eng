package l6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    byte[] f28736a;

    /* renamed from: b, reason: collision with root package name */
    int f28737b;

    /* renamed from: c, reason: collision with root package name */
    int f28738c;

    /* renamed from: d, reason: collision with root package name */
    private int f28739d;

    /* renamed from: e, reason: collision with root package name */
    int[] f28740e;

    /* renamed from: f, reason: collision with root package name */
    long[] f28741f;

    /* renamed from: g, reason: collision with root package name */
    int f28742g;

    /* renamed from: h, reason: collision with root package name */
    int f28743h;

    /* renamed from: i, reason: collision with root package name */
    byte[] f28744i = new byte[282];

    /* renamed from: j, reason: collision with root package name */
    int f28745j;

    /* renamed from: k, reason: collision with root package name */
    public int f28746k;

    /* renamed from: l, reason: collision with root package name */
    int f28747l;

    /* renamed from: m, reason: collision with root package name */
    int f28748m;

    /* renamed from: n, reason: collision with root package name */
    int f28749n;

    /* renamed from: o, reason: collision with root package name */
    long f28750o;

    /* renamed from: p, reason: collision with root package name */
    long f28751p;

    public c() {
        d();
    }

    void a(int i9) {
        int i10 = this.f28737b;
        if (i10 <= this.f28738c + i9) {
            int i11 = i10 + i9 + 1024;
            this.f28737b = i11;
            byte[] bArr = new byte[i11];
            byte[] bArr2 = this.f28736a;
            java.lang.System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            this.f28736a = bArr;
        }
    }

    public void b() {
        this.f28736a = null;
        this.f28740e = null;
        this.f28741f = null;
    }

    public int c(l6.C2922b c2922b) {
        int i9;
        int i10;
        int i11;
        int i12 = this.f28743h;
        if (i12 > 255) {
            i12 = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        }
        long j9 = this.f28741f[0];
        if (i12 == 0) {
            return 0;
        }
        if (this.f28747l == 0) {
            i9 = 0;
            while (true) {
                j9 = 0;
                if (i9 >= i12) {
                    break;
                }
                if ((this.f28740e[i9] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) < 255) {
                    i9++;
                    break;
                }
                i9++;
            }
        } else {
            i9 = 0;
            int i13 = 0;
            while (i9 < i12 && i13 <= 4096) {
                i13 += this.f28740e[i9] & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
                long j10 = this.f28741f[i9];
                i9++;
                j9 = j10;
            }
        }
        java.lang.System.arraycopy("OggS".getBytes(), 0, this.f28744i, 0, 4);
        byte[] bArr = this.f28744i;
        bArr[4] = 0;
        bArr[5] = 0;
        if ((this.f28740e[0] & 256) == 0) {
            bArr[5] = (byte) 1;
        }
        if (this.f28747l == 0) {
            bArr[5] = (byte) (bArr[5] | 2);
        }
        if (this.f28746k != 0 && this.f28743h == i9) {
            bArr[5] = (byte) (bArr[5] | 4);
        }
        this.f28747l = 1;
        int i14 = 6;
        while (true) {
            i10 = 14;
            if (i14 >= 14) {
                break;
            }
            this.f28744i[i14] = (byte) j9;
            j9 >>>= 8;
            i14++;
        }
        int i15 = this.f28748m;
        while (true) {
            if (i10 >= 18) {
                break;
            }
            this.f28744i[i10] = (byte) i15;
            i15 >>>= 8;
            i10++;
        }
        if (this.f28749n == -1) {
            this.f28749n = 0;
        }
        int i16 = this.f28749n;
        this.f28749n = i16 + 1;
        for (i11 = 18; i11 < 22; i11++) {
            this.f28744i[i11] = (byte) i16;
            i16 >>>= 8;
        }
        byte[] bArr2 = this.f28744i;
        bArr2[22] = 0;
        bArr2[23] = 0;
        bArr2[24] = 0;
        bArr2[25] = 0;
        bArr2[26] = (byte) i9;
        int i17 = 0;
        for (int i18 = 0; i18 < i9; i18++) {
            byte b9 = (byte) this.f28740e[i18];
            this.f28744i[i18 + 27] = b9;
            i17 += b9 & 255;
        }
        c2922b.f28730a = this.f28744i;
        c2922b.f28731b = 0;
        int i19 = i9 + 27;
        this.f28745j = i19;
        c2922b.f28732c = i19;
        c2922b.f28733d = this.f28736a;
        c2922b.f28734e = this.f28739d;
        c2922b.f28735f = i17;
        int i20 = this.f28743h - i9;
        this.f28743h = i20;
        int[] iArr = this.f28740e;
        java.lang.System.arraycopy(iArr, i9, iArr, 0, i20 * 4);
        long[] jArr = this.f28741f;
        java.lang.System.arraycopy(jArr, i9, jArr, 0, this.f28743h * 8);
        this.f28739d += i17;
        c2922b.a();
        return 1;
    }

    void d() {
        this.f28737b = 16384;
        this.f28736a = new byte[16384];
        this.f28742g = 1024;
        this.f28740e = new int[1024];
        this.f28741f = new long[1024];
    }

    public void e(int i9) {
        if (this.f28736a != null) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                byte[] bArr = this.f28736a;
                if (i11 >= bArr.length) {
                    break;
                }
                bArr[i11] = 0;
                i11++;
            }
            int i12 = 0;
            while (true) {
                int[] iArr = this.f28740e;
                if (i12 >= iArr.length) {
                    break;
                }
                iArr[i12] = 0;
                i12++;
            }
            while (true) {
                long[] jArr = this.f28741f;
                if (i10 >= jArr.length) {
                    break;
                }
                jArr[i10] = 0;
                i10++;
            }
        } else {
            d();
        }
        this.f28748m = i9;
    }

    void f(int i9) {
        int i10 = this.f28742g;
        if (i10 <= this.f28743h + i9) {
            int i11 = i10 + i9 + 32;
            this.f28742g = i11;
            int[] iArr = new int[i11];
            int[] iArr2 = this.f28740e;
            java.lang.System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.f28740e = iArr;
            long[] jArr = new long[this.f28742g];
            long[] jArr2 = this.f28741f;
            java.lang.System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            this.f28741f = jArr;
        }
    }

    public int g(l6.C2921a c2921a) {
        int i9 = c2921a.f28724c / com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int i10 = i9 + 1;
        int i11 = this.f28739d;
        if (i11 != 0) {
            int i12 = this.f28738c - i11;
            this.f28738c = i12;
            if (i12 != 0) {
                byte[] bArr = this.f28736a;
                java.lang.System.arraycopy(bArr, i11, bArr, 0, i12);
            }
            this.f28739d = 0;
        }
        a(c2921a.f28724c);
        f(i10);
        java.lang.System.arraycopy(c2921a.f28722a, c2921a.f28723b, this.f28736a, this.f28738c, c2921a.f28724c);
        this.f28738c += c2921a.f28724c;
        int i13 = 0;
        while (i13 < i9) {
            int[] iArr = this.f28740e;
            int i14 = this.f28743h;
            iArr[i14 + i13] = 255;
            this.f28741f[i14 + i13] = this.f28751p;
            i13++;
        }
        int[] iArr2 = this.f28740e;
        int i15 = this.f28743h;
        iArr2[i15 + i13] = c2921a.f28724c % com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        long j9 = c2921a.f28727f;
        this.f28741f[i13 + i15] = j9;
        this.f28751p = j9;
        iArr2[i15] = iArr2[i15] | 256;
        this.f28743h = i15 + i10;
        this.f28750o++;
        if (c2921a.f28726e != 0) {
            this.f28746k = 1;
        }
        return 0;
    }

    public int h(l6.C2922b c2922b) {
        int i9;
        if ((this.f28746k == 0 || this.f28743h == 0) && this.f28738c - this.f28739d <= 4096 && (i9 = this.f28743h) < 255 && (i9 == 0 || this.f28747l != 0)) {
            return 0;
        }
        return c(c2922b);
    }
}
