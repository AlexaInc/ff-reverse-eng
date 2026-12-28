package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Y2 extends j$.util.stream.AbstractC2158a3 implements java.util.function.IntConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final int[] f25692c;

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    public Y2(int i9) {
        this.f25692c = new int[i9];
    }

    @Override // j$.util.stream.AbstractC2158a3
    public final void b(java.lang.Object obj, long j9) {
        java.util.function.IntConsumer intConsumer = (java.util.function.IntConsumer) obj;
        for (int i9 = 0; i9 < j9; i9++) {
            intConsumer.accept(this.f25692c[i9]);
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i9) {
        int i10 = this.f25711b;
        this.f25711b = i10 + 1;
        this.f25692c[i10] = i9;
    }
}
