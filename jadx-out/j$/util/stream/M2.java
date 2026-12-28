package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class M2 extends j$.util.stream.Q2 implements java.util.function.IntConsumer {
    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    @Override // j$.util.stream.Q2
    public final void s(java.lang.Object obj, int i9, int i10, java.lang.Object obj2) {
        int[] iArr = (int[]) obj;
        java.util.function.IntConsumer intConsumer = (java.util.function.IntConsumer) obj2;
        while (i9 < i10) {
            intConsumer.accept(iArr[i9]);
            i9++;
        }
    }

    @Override // j$.util.stream.Q2
    public final int t(java.lang.Object obj) {
        return ((int[]) obj).length;
    }

    @Override // java.lang.Iterable
    public final void forEach(java.util.function.Consumer consumer) {
        if (consumer instanceof java.util.function.IntConsumer) {
            e((java.util.function.IntConsumer) consumer);
        } else {
            if (j$.util.stream.C3.f25498a) {
                j$.util.stream.C3.a(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
                throw null;
            }
            j$.com.android.tools.r8.a.h((j$.util.stream.L2) spliterator(), consumer);
        }
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object[] w() {
        return new int[8][];
    }

    @Override // j$.util.stream.Q2
    public final java.lang.Object c(int i9) {
        return new int[i9];
    }

    @Override // java.util.function.IntConsumer
    public void accept(int i9) {
        x();
        int[] iArr = (int[]) this.f25610e;
        int i10 = this.f25717b;
        this.f25717b = i10 + 1;
        iArr[i10] = i9;
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
        j$.util.W spliterator = spliterator();
        j$.util.Objects.requireNonNull(spliterator);
        return new j$.util.f0(spliterator);
    }

    @Override // j$.util.stream.Q2, java.lang.Iterable
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public j$.util.W spliterator() {
        return new j$.util.stream.L2(this, 0, this.f25718c, 0, this.f25717b);
    }

    public final java.lang.String toString() {
        int[] iArr = (int[]) d();
        if (iArr.length < 200) {
            return java.lang.String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), java.lang.Integer.valueOf(iArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(iArr));
        }
        return java.lang.String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), java.lang.Integer.valueOf(iArr.length), java.lang.Integer.valueOf(this.f25718c), java.util.Arrays.toString(java.util.Arrays.copyOf(iArr, 200)));
    }
}
