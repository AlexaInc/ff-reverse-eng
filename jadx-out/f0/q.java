package f0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class q extends f0.v {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Throwable f23835b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(java.lang.Throwable readException, int i9) {
        super(i9, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(readException, "readException");
        this.f23835b = readException;
    }

    public final java.lang.Throwable b() {
        return this.f23835b;
    }
}
