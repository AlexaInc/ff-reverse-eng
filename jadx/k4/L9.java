package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class L9 extends N9 {

    /* renamed from: a, reason: collision with root package name */
    private final float f19930a;

    /* renamed from: b, reason: collision with root package name */
    private final float f19931b;

    /* renamed from: c, reason: collision with root package name */
    private final float f19932c;

    /* renamed from: d, reason: collision with root package name */
    private final float f19933d;

    L9(float f5, float f6, float f7, float f8, float f9) {
        this.f19930a = f5;
        this.f19931b = f6;
        this.f19932c = f7;
        this.f19933d = f8;
    }

    @Override // k4.N9
    final float a() {
        return 0.0f;
    }

    @Override // k4.N9
    final float b() {
        return this.f19932c;
    }

    @Override // k4.N9
    final float c() {
        return this.f19930a;
    }

    @Override // k4.N9
    final float d() {
        return this.f19933d;
    }

    @Override // k4.N9
    final float e() {
        return this.f19931b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof N9) {
            N9 n9 = (N9) obj;
            if (Float.floatToIntBits(this.f19930a) == Float.floatToIntBits(n9.c()) && Float.floatToIntBits(this.f19931b) == Float.floatToIntBits(n9.e()) && Float.floatToIntBits(this.f19932c) == Float.floatToIntBits(n9.b()) && Float.floatToIntBits(this.f19933d) == Float.floatToIntBits(n9.d())) {
                int floatToIntBits = Float.floatToIntBits(0.0f);
                n9.a();
                if (floatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f19930a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f19931b)) * 1000003) ^ Float.floatToIntBits(this.f19932c)) * 1000003) ^ Float.floatToIntBits(this.f19933d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f19930a + ", yMin=" + this.f19931b + ", xMax=" + this.f19932c + ", yMax=" + this.f19933d + ", confidenceScore=0.0}";
    }
}
