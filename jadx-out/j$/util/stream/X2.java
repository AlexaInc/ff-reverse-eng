package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class X2 extends j$.util.stream.AbstractC2158a3 implements java.util.function.DoubleConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final double[] f25684c;

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    public X2(int i9) {
        this.f25684c = new double[i9];
    }

    @Override // j$.util.stream.AbstractC2158a3
    public final void b(java.lang.Object obj, long j9) {
        java.util.function.DoubleConsumer doubleConsumer = (java.util.function.DoubleConsumer) obj;
        for (int i9 = 0; i9 < j9; i9++) {
            doubleConsumer.accept(this.f25684c[i9]);
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d9) {
        int i9 = this.f25711b;
        this.f25711b = i9 + 1;
        this.f25684c[i9] = d9;
    }
}
