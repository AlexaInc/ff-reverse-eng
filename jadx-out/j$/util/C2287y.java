package j$.util;

/* renamed from: j$.util.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2287y implements java.util.function.LongConsumer, java.util.function.IntConsumer {
    private long count;
    private long sum;
    private long min = Long.MAX_VALUE;
    private long max = Long.MIN_VALUE;

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        return j$.util.function.a.e(this, longConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i9) {
        accept(i9);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j9) {
        this.count++;
        this.sum += j9;
        this.min = java.lang.Math.min(this.min, j9);
        this.max = java.lang.Math.max(this.max, j9);
    }

    public final void b(j$.util.C2287y c2287y) {
        this.count += c2287y.count;
        this.sum += c2287y.sum;
        this.min = java.lang.Math.min(this.min, c2287y.min);
        this.max = java.lang.Math.max(this.max, c2287y.max);
    }

    public final java.lang.String toString() {
        java.lang.String simpleName = j$.util.C2287y.class.getSimpleName();
        java.lang.Long valueOf = java.lang.Long.valueOf(this.count);
        java.lang.Long valueOf2 = java.lang.Long.valueOf(this.sum);
        java.lang.Long valueOf3 = java.lang.Long.valueOf(this.min);
        long j9 = this.count;
        return java.lang.String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, java.lang.Double.valueOf(j9 > 0 ? this.sum / j9 : 0.0d), java.lang.Long.valueOf(this.max));
    }
}
