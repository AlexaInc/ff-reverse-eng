package W;

/* loaded from: /home/user/ff_apk/classes.dex */
class V {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f5191a = new float[20];

    /* renamed from: b, reason: collision with root package name */
    private final long[] f5192b = new long[20];

    /* renamed from: c, reason: collision with root package name */
    private float f5193c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    private int f5194d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f5195e = 0;

    V() {
    }

    private void b() {
        this.f5194d = 0;
        this.f5193c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j9;
        int i9 = this.f5194d;
        if (i9 < 2) {
            return 0.0f;
        }
        int i10 = this.f5195e;
        int i11 = ((i10 + 20) - (i9 - 1)) % 20;
        long j10 = this.f5192b[i10];
        while (true) {
            jArr = this.f5192b;
            j9 = jArr[i11];
            if (j10 - j9 <= 100) {
                break;
            }
            this.f5194d--;
            i11 = (i11 + 1) % 20;
        }
        int i12 = this.f5194d;
        if (i12 < 2) {
            return 0.0f;
        }
        if (i12 == 2) {
            int i13 = (i11 + 1) % 20;
            if (j9 == jArr[i13]) {
                return 0.0f;
            }
            return this.f5191a[i13] / (r2 - j9);
        }
        int i14 = 0;
        float f9 = 0.0f;
        for (int i15 = 0; i15 < this.f5194d - 1; i15++) {
            int i16 = i15 + i11;
            long[] jArr2 = this.f5192b;
            long j11 = jArr2[i16 % 20];
            int i17 = (i16 + 1) % 20;
            if (jArr2[i17] != j11) {
                i14++;
                float f10 = f(f9);
                float f11 = this.f5191a[i17] / (this.f5192b[i17] - j11);
                f9 += (f11 - f10) * java.lang.Math.abs(f11);
                if (i14 == 1) {
                    f9 *= 0.5f;
                }
            }
        }
        return f(f9);
    }

    private static float f(float f9) {
        return (f9 < 0.0f ? -1.0f : 1.0f) * ((float) java.lang.Math.sqrt(java.lang.Math.abs(f9) * 2.0f));
    }

    void a(android.view.MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f5194d != 0 && eventTime - this.f5192b[this.f5195e] > 40) {
            b();
        }
        int i9 = (this.f5195e + 1) % 20;
        this.f5195e = i9;
        int i10 = this.f5194d;
        if (i10 != 20) {
            this.f5194d = i10 + 1;
        }
        this.f5191a[i9] = motionEvent.getAxisValue(26);
        this.f5192b[this.f5195e] = eventTime;
    }

    void c(int i9, float f9) {
        float e9 = e() * i9;
        this.f5193c = e9;
        if (e9 < (-java.lang.Math.abs(f9))) {
            this.f5193c = -java.lang.Math.abs(f9);
        } else if (this.f5193c > java.lang.Math.abs(f9)) {
            this.f5193c = java.lang.Math.abs(f9);
        }
    }

    float d(int i9) {
        if (i9 != 26) {
            return 0.0f;
        }
        return this.f5193c;
    }
}
