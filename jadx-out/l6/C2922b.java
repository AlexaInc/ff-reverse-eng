package l6;

/* renamed from: l6.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2922b {

    /* renamed from: g, reason: collision with root package name */
    private static int[] f28729g = new int[256];

    /* renamed from: a, reason: collision with root package name */
    public byte[] f28730a;

    /* renamed from: b, reason: collision with root package name */
    public int f28731b;

    /* renamed from: c, reason: collision with root package name */
    public int f28732c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f28733d;

    /* renamed from: e, reason: collision with root package name */
    public int f28734e;

    /* renamed from: f, reason: collision with root package name */
    public int f28735f;

    static {
        int i9 = 0;
        while (true) {
            int[] iArr = f28729g;
            if (i9 >= iArr.length) {
                return;
            }
            iArr[i9] = b(i9);
            i9++;
        }
    }

    private static int b(int i9) {
        int i10 = i9 << 24;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 = (Integer.MIN_VALUE & i10) != 0 ? (i10 << 1) ^ 79764919 : i10 << 1;
        }
        return i10;
    }

    void a() {
        int i9 = 0;
        for (int i10 = 0; i10 < this.f28732c; i10++) {
            i9 = f28729g[((i9 >>> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) ^ (this.f28730a[this.f28731b + i10] & 255)] ^ (i9 << 8);
        }
        for (int i11 = 0; i11 < this.f28735f; i11++) {
            i9 = f28729g[((i9 >>> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) ^ (this.f28733d[this.f28734e + i11] & 255)] ^ (i9 << 8);
        }
        byte[] bArr = this.f28730a;
        int i12 = this.f28731b;
        bArr[i12 + 22] = (byte) i9;
        bArr[i12 + 23] = (byte) (i9 >>> 8);
        bArr[i12 + 24] = (byte) (i9 >>> 16);
        bArr[i12 + 25] = (byte) (i9 >>> 24);
    }
}
