package c8;

/* renamed from: c8.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0992e extends o8.AbstractC3072l {

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f12476b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12477c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0992e(o8.X delegate, kotlin.jvm.functions.Function1 onException) {
        super(delegate);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onException, "onException");
        this.f12476b = onException;
    }

    @Override // o8.AbstractC3072l, o8.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12477c) {
            return;
        }
        try {
            super.close();
        } catch (java.io.IOException e9) {
            this.f12477c = true;
            this.f12476b.invoke(e9);
        }
    }

    @Override // o8.AbstractC3072l, o8.X, java.io.Flushable
    public void flush() {
        if (this.f12477c) {
            return;
        }
        try {
            super.flush();
        } catch (java.io.IOException e9) {
            this.f12477c = true;
            this.f12476b.invoke(e9);
        }
    }

    @Override // o8.AbstractC3072l, o8.X
    public void q0(o8.C3065e source, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        if (this.f12477c) {
            source.skip(j9);
            return;
        }
        try {
            super.q0(source, j9);
        } catch (java.io.IOException e9) {
            this.f12477c = true;
            this.f12476b.invoke(e9);
        }
    }
}
