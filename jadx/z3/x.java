package z3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
import w3.AbstractC2442e;
import z3.AbstractC2545j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class x implements AbstractC2442e.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2442e f24171a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f24172b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC2545j.a f24173c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ z f24174d;

    x(AbstractC2442e abstractC2442e, TaskCompletionSource taskCompletionSource, AbstractC2545j.a aVar, z zVar) {
        this.f24171a = abstractC2442e;
        this.f24172b = taskCompletionSource;
        this.f24173c = aVar;
        this.f24174d = zVar;
    }

    @Override // w3.AbstractC2442e.a
    public final void a(Status status) {
        if (!status.N2()) {
            this.f24172b.b(AbstractC2536a.a(status));
        } else {
            this.f24172b.c(this.f24173c.a(this.f24171a.d(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
