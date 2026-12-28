package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Q0.C0601t f5888a;

    /* renamed from: b, reason: collision with root package name */
    private final Q0.C0606y f5889b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f5890c;

    /* renamed from: d, reason: collision with root package name */
    private final int f5891d;

    public D(Q0.C0601t processor, Q0.C0606y token, boolean z9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(processor, "processor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        this.f5888a = processor;
        this.f5889b = token;
        this.f5890c = z9;
        this.f5891d = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean s9 = this.f5890c ? this.f5888a.s(this.f5889b, this.f5891d) : this.f5888a.t(this.f5889b, this.f5891d);
        P0.AbstractC0581u.e().a(P0.AbstractC0581u.i("StopWorkRunnable"), "StopWorkRunnable for " + this.f5889b.a().b() + "; Processor.stopWork = " + s9);
    }
}
