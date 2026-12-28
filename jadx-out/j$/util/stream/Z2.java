package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Z2 extends j$.util.stream.AbstractC2158a3 implements java.util.function.LongConsumer {

    /* renamed from: c, reason: collision with root package name */
    public final long[] f25696c;

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    public Z2(int i9) {
        this.f25696c = new long[i9];
    }

    @Override // j$.util.stream.AbstractC2158a3
    public final void b(java.lang.Object obj, long j9) {
        java.util.function.LongConsumer longConsumer = (java.util.function.LongConsumer) obj;
        for (int i9 = 0; i9 < j9; i9++) {
            longConsumer.accept(this.f25696c[i9]);
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j9) {
        int i9 = this.f25711b;
        this.f25711b = i9 + 1;
        this.f25696c[i9] = j9;
    }
}
