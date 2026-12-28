package o8;

/* renamed from: o8.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3073m implements o8.Z, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final o8.Z f29996a;

    public AbstractC3073m(o8.Z delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f29996a = delegate;
    }

    public final o8.Z a() {
        return this.f29996a;
    }

    @Override // o8.Z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29996a.close();
    }

    @Override // o8.Z
    public long d2(o8.C3065e sink, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        return this.f29996a.d2(sink, j9);
    }

    @Override // o8.Z
    public o8.a0 q() {
        return this.f29996a.q();
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + '(' + this.f29996a + ')';
    }
}
