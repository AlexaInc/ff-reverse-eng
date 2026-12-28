package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class x implements w3.AbstractC3364e.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ w3.AbstractC3364e f33089a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f33090b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ z3.AbstractC3518j.a f33091c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ z3.z f33092d;

    x(w3.AbstractC3364e abstractC3364e, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, z3.AbstractC3518j.a aVar, z3.z zVar) {
        this.f33089a = abstractC3364e;
        this.f33090b = taskCompletionSource;
        this.f33091c = aVar;
        this.f33092d = zVar;
    }

    @Override // w3.AbstractC3364e.a
    public final void a(com.google.android.gms.common.api.Status status) {
        if (!status.N2()) {
            this.f33090b.b(z3.AbstractC3509a.a(status));
        } else {
            this.f33090b.c(this.f33091c.a(this.f33089a.d(0L, java.util.concurrent.TimeUnit.MILLISECONDS)));
        }
    }
}
