package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements G0.h.c {

    /* renamed from: a, reason: collision with root package name */
    private final G0.h.c f283a;

    /* renamed from: b, reason: collision with root package name */
    private final C0.c f284b;

    public e(G0.h.c delegate, C0.c autoCloser) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f283a = delegate;
        this.f284b = autoCloser;
    }

    @Override // G0.h.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0.d a(G0.h.b configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C0.d(this.f283a.a(configuration), this.f284b);
    }
}
