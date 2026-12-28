package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class L9 extends k4.N9 {

    /* renamed from: a, reason: collision with root package name */
    private final float f26506a;

    /* renamed from: b, reason: collision with root package name */
    private final float f26507b;

    /* renamed from: c, reason: collision with root package name */
    private final float f26508c;

    /* renamed from: d, reason: collision with root package name */
    private final float f26509d;

    L9(float f9, float f10, float f11, float f12, float f13) {
        this.f26506a = f9;
        this.f26507b = f10;
        this.f26508c = f11;
        this.f26509d = f12;
    }

    @Override // k4.N9
    final float a() {
        return 0.0f;
    }

    @Override // k4.N9
    final float b() {
        return this.f26508c;
    }

    @Override // k4.N9
    final float c() {
        return this.f26506a;
    }

    @Override // k4.N9
    final float d() {
        return this.f26509d;
    }

    @Override // k4.N9
    final float e() {
        return this.f26507b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k4.N9) {
            k4.N9 n9 = (k4.N9) obj;
            if (java.lang.Float.floatToIntBits(this.f26506a) == java.lang.Float.floatToIntBits(n9.c()) && java.lang.Float.floatToIntBits(this.f26507b) == java.lang.Float.floatToIntBits(n9.e()) && java.lang.Float.floatToIntBits(this.f26508c) == java.lang.Float.floatToIntBits(n9.b()) && java.lang.Float.floatToIntBits(this.f26509d) == java.lang.Float.floatToIntBits(n9.d())) {
                int floatToIntBits = java.lang.Float.floatToIntBits(0.0f);
                n9.a();
                if (floatToIntBits == java.lang.Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((java.lang.Float.floatToIntBits(this.f26506a) ^ 1000003) * 1000003) ^ java.lang.Float.floatToIntBits(this.f26507b)) * 1000003) ^ java.lang.Float.floatToIntBits(this.f26508c)) * 1000003) ^ java.lang.Float.floatToIntBits(this.f26509d)) * 1000003) ^ java.lang.Float.floatToIntBits(0.0f);
    }

    public final java.lang.String toString() {
        return "PredictedArea{xMin=" + this.f26506a + ", yMin=" + this.f26507b + ", xMax=" + this.f26508c + ", yMax=" + this.f26509d + ", confidenceScore=0.0}";
    }
}
