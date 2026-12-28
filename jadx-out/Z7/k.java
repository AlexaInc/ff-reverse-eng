package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final e8.g f6302a;

    public k(e8.g delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f6302a = delegate;
    }

    public final e8.g a() {
        return this.f6302a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i9, long j9, java.util.concurrent.TimeUnit timeUnit) {
        this(new e8.g(d8.e.f23413i, i9, j9, timeUnit));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
    }

    public k() {
        this(5, 5L, java.util.concurrent.TimeUnit.MINUTES);
    }
}
