package j$.util;

/* renamed from: j$.util.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2284v implements java.util.function.DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public double f25889a;

    /* renamed from: b, reason: collision with root package name */
    public double f25890b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d9) {
        this.count++;
        this.f25890b += d9;
        c(d9);
        this.min = java.lang.Math.min(this.min, d9);
        this.max = java.lang.Math.max(this.max, d9);
    }

    public final void b(j$.util.C2284v c2284v) {
        this.count += c2284v.count;
        this.f25890b += c2284v.f25890b;
        c(c2284v.sum);
        c(c2284v.f25889a);
        this.min = java.lang.Math.min(this.min, c2284v.min);
        this.max = java.lang.Math.max(this.max, c2284v.max);
    }

    public final void c(double d9) {
        double d10 = d9 - this.f25889a;
        double d11 = this.sum;
        double d12 = d11 + d10;
        this.f25889a = (d12 - d11) - d10;
        this.sum = d12;
    }

    public final java.lang.String toString() {
        double d9;
        java.lang.String simpleName = j$.util.C2284v.class.getSimpleName();
        java.lang.Long valueOf = java.lang.Long.valueOf(this.count);
        double d10 = this.sum + this.f25889a;
        if (java.lang.Double.isNaN(d10) && java.lang.Double.isInfinite(this.f25890b)) {
            d10 = this.f25890b;
        }
        java.lang.Double valueOf2 = java.lang.Double.valueOf(d10);
        java.lang.Double valueOf3 = java.lang.Double.valueOf(this.min);
        if (this.count > 0) {
            double d11 = this.sum + this.f25889a;
            if (java.lang.Double.isNaN(d11) && java.lang.Double.isInfinite(this.f25890b)) {
                d11 = this.f25890b;
            }
            d9 = d11 / this.count;
        } else {
            d9 = 0.0d;
        }
        return java.lang.String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, valueOf, valueOf2, valueOf3, java.lang.Double.valueOf(d9), java.lang.Double.valueOf(this.max));
    }
}
