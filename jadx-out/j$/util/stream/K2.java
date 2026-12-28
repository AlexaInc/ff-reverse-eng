package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class K2 extends j$.util.stream.Q2 implements java.util.function.DoubleConsumer {
    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        return j$.util.function.a.c(this, doubleConsumer);
    }

    @Override // j$.util.stream.Q2
    public final void s(java.lang.Object obj, int i9, int i10, java.lang.Object obj2) {
        double[] dArr = (double[]) obj;
        java.util.function.DoubleConsumer doubleConsumer = (java.util.function.DoubleConsumer) obj2;
        while (i9 < i10) {
            doubleConsumer.accept(dArr[i9]);
            i9++;
        }
    }

    @Override // j$.util.stream.Q2
    public final int t(java.lang.Object obj) {
        return ((double[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.DoubleConsumer) {
            e((java.util.function.DoubleConsumer) consumer);
        } else {
            if (j$.util.stream.C3.f25498a) {
                j$.util.stream.C3.a(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
                throw null;
            }
            j$.com.android.tools.r8.a.g((j$.util.stream.J2) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object[] w() {
        return new double[8][];
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object c(int i9) {
        return new double[i9];
    }

    @Override // java.util.function.DoubleConsumer
    public void accept(double d9) {
        x();
        double[] dArr = (double[]) this.f25610e;
        int i9 = this.f25717b;
        this.f25717b = i9 + 1;
        dArr[i9] = d9;
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
        j$.util.T spliterator = spliterator();
        j$.util.Objects.requireNonNull(spliterator);
        return new j$.util.h0(spliterator);
    }

    @Override // j$.util.stream.Q2, java.lang.Iterable
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public j$.util.T spliterator() {
        return new j$.util.stream.J2(this, 0, this.f25718c, 0, this.f25717b);
    }

    public final java.lang.String toString() {
        double[] dArr = (double[]) d();
        if (dArr.length < 200) {
            return java.lang.String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), java.lang.Integer.valueOf(dArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(dArr));
        }
        return java.lang.String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), java.lang.Integer.valueOf(dArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(java.util.Arrays.copyOf(dArr, 200)));
    }
}
