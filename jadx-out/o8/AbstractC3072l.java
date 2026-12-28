package o8;

/* renamed from: o8.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3072l implements o8.X, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final o8.X f29995a;

    public AbstractC3072l(o8.X delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f29995a = delegate;
    }

    @Override // o8.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29995a.close();
    }

    @Override // o8.X, java.io.Flushable
    public void flush() {
        this.f29995a.flush();
    }

    @Override // o8.X
    public o8.a0 q() {
        return this.f29995a.q();
    }

    @Override // o8.X
    public void q0(o8.C3065e source, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        this.f29995a.q0(source, j9);
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + '(' + this.f29995a + ')';
    }
}
