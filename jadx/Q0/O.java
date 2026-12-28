package Q0;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O implements M {

    /* renamed from: a, reason: collision with root package name */
    private final C0319t f1986a;

    /* renamed from: b, reason: collision with root package name */
    private final a1.c f1987b;

    public O(C0319t c0319t, a1.c cVar) {
        Intrinsics.checkNotNullParameter(c0319t, "processor");
        Intrinsics.checkNotNullParameter(cVar, "workTaskExecutor");
        this.f1986a = c0319t;
        this.f1987b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(O o5, C0324y c0324y, WorkerParameters.a aVar) {
        o5.f1986a.p(c0324y, aVar);
    }

    @Override // Q0.M
    public /* synthetic */ void a(C0324y c0324y) {
        L.a(this, c0324y);
    }

    @Override // Q0.M
    public /* synthetic */ void b(C0324y c0324y) {
        L.b(this, c0324y);
    }

    @Override // Q0.M
    public void c(C0324y c0324y, int i5) {
        Intrinsics.checkNotNullParameter(c0324y, "workSpecId");
        this.f1987b.d(new Z0.D(this.f1986a, c0324y, false, i5));
    }

    @Override // Q0.M
    public void d(final C0324y c0324y, final WorkerParameters.a aVar) {
        Intrinsics.checkNotNullParameter(c0324y, "workSpecId");
        this.f1987b.d(new Runnable() { // from class: Q0.N
            @Override // java.lang.Runnable
            public final void run() {
                O.g(O.this, c0324y, aVar);
            }
        });
    }

    @Override // Q0.M
    public /* synthetic */ void e(C0324y c0324y, int i5) {
        L.c(this, c0324y, i5);
    }
}
