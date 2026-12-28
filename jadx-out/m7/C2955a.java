package m7;

/* renamed from: m7.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2955a {

    /* renamed from: a, reason: collision with root package name */
    private float[] f28898a = new float[8192];

    /* renamed from: b, reason: collision with root package name */
    private int f28899b;

    public int a(byte[] bArr, int i9) {
        if (this.f28898a == null) {
            android.util.Log.d("AacEncode", "datas is null");
            return 0;
        }
        int min = java.lang.Math.min(bArr.length / 2, this.f28899b);
        int i10 = 0;
        for (int i11 = 0; i11 < min; i11++) {
            float f9 = this.f28898a[i11];
            i10 = p7.AbstractC3125d.c(bArr, i10 + i9, f9 > 0.999999f ? Short.MAX_VALUE : f9 < -0.999999f ? Short.MIN_VALUE : (short) (f9 * 32767.0f), true);
        }
        return i10;
    }

    public int b(byte[] bArr, int i9) {
        if (this.f28898a == null) {
            android.util.Log.d("AacEncode", "datas is null");
            return 0;
        }
        android.util.Log.d("AacEncode", java.lang.String.format("input length %d", java.lang.Integer.valueOf(this.f28899b)));
        int min = java.lang.Math.min(bArr.length / 4, this.f28899b);
        int i10 = 0;
        for (int i11 = 0; i11 < min; i11++) {
            i10 = p7.AbstractC3125d.a(bArr, i10 + i9, this.f28898a[i11], true);
        }
        return i10;
    }

    public void c() {
        this.f28899b = 0;
    }

    public int d(float[] fArr, int i9, int i10) {
        int min = java.lang.Math.min(i10, 8192 - this.f28899b);
        java.lang.System.arraycopy(fArr, i9, this.f28898a, this.f28899b, min);
        this.f28899b += min;
        return min;
    }
}
