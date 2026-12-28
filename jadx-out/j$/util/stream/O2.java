package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class O2 extends j$.util.stream.Q2 implements java.util.function.LongConsumer {
    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    @Override // j$.util.stream.Q2
    public final void s(java.lang.Object obj, int i9, int i10, java.lang.Object obj2) {
        long[] jArr = (long[]) obj;
        java.util.function.LongConsumer longConsumer = (java.util.function.LongConsumer) obj2;
        while (i9 < i10) {
            longConsumer.accept(jArr[i9]);
            i9++;
        }
    }

    @Override // j$.util.stream.Q2
    public final int t(java.lang.Object obj) {
        return ((long[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.LongConsumer) {
            e((java.util.function.LongConsumer) consumer);
        } else {
            if (j$.util.stream.C3.f25498a) {
                j$.util.stream.C3.a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            j$.com.android.tools.r8.a.i((j$.util.stream.N2) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object[] w() {
        return new long[8][];
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object c(int i9) {
        return new long[i9];
    }

    @Override // java.util.function.LongConsumer
    public void accept(long j9) {
        x();
        long[] jArr = (long[]) this.f25610e;
        int i9 = this.f25717b;
        this.f25717b = i9 + 1;
        jArr[i9] = j9;
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
        j$.util.Z spliterator = spliterator();
        j$.util.Objects.requireNonNull(spliterator);
        return new j$.util.g0(spliterator);
    }

    @Override // j$.util.stream.Q2, java.lang.Iterable
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public j$.util.Z spliterator() {
        return new j$.util.stream.N2(this, 0, this.f25718c, 0, this.f25717b);
    }

    public final java.lang.String toString() {
        long[] jArr = (long[]) d();
        if (jArr.length < 200) {
            return java.lang.String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), java.lang.Integer.valueOf(jArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(jArr));
        }
        return java.lang.String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), java.lang.Integer.valueOf(jArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(java.util.Arrays.copyOf(jArr, 200)));
    }
}
