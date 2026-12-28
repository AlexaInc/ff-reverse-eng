package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class C {

    /* renamed from: d, reason: collision with root package name */
    private static androidx.appcompat.app.C f7226d;

    /* renamed from: a, reason: collision with root package name */
    public long f7227a;

    /* renamed from: b, reason: collision with root package name */
    public long f7228b;

    /* renamed from: c, reason: collision with root package name */
    public int f7229c;

    C() {
    }

    static androidx.appcompat.app.C b() {
        if (f7226d == null) {
            f7226d = new androidx.appcompat.app.C();
        }
        return f7226d;
    }

    public void a(long j9, double d9, double d10) {
        double d11 = (0.01720197f * ((j9 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double sin = (java.lang.Math.sin(d11) * 0.03341960161924362d) + d11 + (java.lang.Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (java.lang.Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = java.lang.Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d10) / 360.0d) + (java.lang.Math.sin(d11) * 0.0053d) + (java.lang.Math.sin(2.0d * sin) * (-0.0069d));
        double asin = java.lang.Math.asin(java.lang.Math.sin(sin) * java.lang.Math.sin(0.4092797040939331d));
        double d12 = 0.01745329238474369d * d9;
        double sin2 = (java.lang.Math.sin(-0.10471975803375244d) - (java.lang.Math.sin(d12) * java.lang.Math.sin(asin))) / (java.lang.Math.cos(d12) * java.lang.Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f7229c = 1;
            this.f7227a = -1L;
            this.f7228b = -1L;
        } else {
            if (sin2 <= -1.0d) {
                this.f7229c = 0;
                this.f7227a = -1L;
                this.f7228b = -1L;
                return;
            }
            double acos = (float) (java.lang.Math.acos(sin2) / 6.283185307179586d);
            this.f7227a = java.lang.Math.round((round + acos) * 8.64E7d) + 946728000000L;
            long round2 = java.lang.Math.round((round - acos) * 8.64E7d) + 946728000000L;
            this.f7228b = round2;
            if (round2 >= j9 || this.f7227a <= j9) {
                this.f7229c = 1;
            } else {
                this.f7229c = 0;
            }
        }
    }
}
