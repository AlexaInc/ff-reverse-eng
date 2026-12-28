package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class O implements o8.X, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.OutputStream f29901a;

    /* renamed from: b, reason: collision with root package name */
    private final o8.a0 f29902b;

    public O(java.io.OutputStream out, o8.a0 timeout) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f29901a = out;
        this.f29902b = timeout;
    }

    @Override // o8.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29901a.close();
    }

    @Override // o8.X, java.io.Flushable
    public void flush() {
        this.f29901a.flush();
    }

    @Override // o8.X
    public o8.a0 q() {
        return this.f29902b;
    }

    @Override // o8.X
    public void q0(o8.C3065e source, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        o8.AbstractC3062b.b(source.O(), 0L, j9);
        while (j9 > 0) {
            this.f29902b.f();
            o8.U u9 = source.f29958a;
            kotlin.jvm.internal.Intrinsics.c(u9);
            int min = (int) java.lang.Math.min(j9, u9.f29917c - u9.f29916b);
            this.f29901a.write(u9.f29915a, u9.f29916b, min);
            u9.f29916b += min;
            long j10 = min;
            j9 -= j10;
            source.M(source.O() - j10);
            if (u9.f29916b == u9.f29917c) {
                source.f29958a = u9.b();
                o8.V.b(u9);
            }
        }
    }

    public java.lang.String toString() {
        return "sink(" + this.f29901a + ')';
    }
}
