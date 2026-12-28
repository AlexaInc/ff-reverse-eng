package j$.util;

/* renamed from: j$.util.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2285w implements java.util.function.IntConsumer {
    private long count;
    private long sum;
    private int min = com.google.protobuf.Reader.READ_DONE;
    private int max = Integer.MIN_VALUE;

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        return j$.util.function.a.d(this, intConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i9) {
        this.count++;
        this.sum += i9;
        this.min = java.lang.Math.min(this.min, i9);
        this.max = java.lang.Math.max(this.max, i9);
    }

    public final void b(j$.util.C2285w c2285w) {
        this.count += c2285w.count;
        this.sum += c2285w.sum;
        this.min = java.lang.Math.min(this.min, c2285w.min);
        this.max = java.lang.Math.max(this.max, c2285w.max);
    }

    public final java.lang.String toString() {
        java.lang.String simpleName = j$.util.C2285w.class.getSimpleName();
        java.lang.Long valueOf = java.lang.Long.valueOf(this.count);
        java.lang.Long valueOf2 = java.lang.Long.valueOf(this.sum);
        java.lang.Integer valueOf3 = java.lang.Integer.valueOf(this.min);
        long j9 = this.count;
        return java.lang.String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, valueOf, valueOf2, valueOf3, java.lang.Double.valueOf(j9 > 0 ? this.sum / j9 : 0.0d), java.lang.Integer.valueOf(this.max));
    }
}
