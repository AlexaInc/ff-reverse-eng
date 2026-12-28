package h4;

import android.app.Activity;
import android.app.Application;
import com.google.android.gms.internal.games_v2.zzaa;
import com.google.android.gms.internal.games_v2.zzy;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N implements K {

    /* renamed from: a, reason: collision with root package name */
    private final Application f19135a;

    /* renamed from: b, reason: collision with root package name */
    private final U3.p f19136b;

    /* renamed from: c, reason: collision with root package name */
    private final C1576u f19137c;

    N(Application application, U3.p pVar, C1576u c1576u) {
        this.f19135a = application;
        this.f19136b = pVar;
        this.f19137c = c1576u;
    }

    private final h1 c() {
        Activity a5 = this.f19136b.a();
        if (a5 != null) {
            return g1.a(a5, this.f19137c.f19223b);
        }
        C1576u c1576u = this.f19137c;
        return g1.a(c1576u.f19222a, c1576u.f19223b);
    }

    @Override // h4.K
    public final Task a(final zzy zzyVar) {
        final boolean z5 = false;
        if (zzyVar.zza() == 0 && !I3.b.a(this.f19135a)) {
            z5 = true;
        }
        Task c5 = c().c(zzyVar, z5);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c5.continueWithTask(U0.a(), new Continuation() { // from class: h4.L
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return N.this.b(zzyVar, z5, task);
            }
        }).addOnCompleteListener(U0.a(), new OnCompleteListener() { // from class: h4.M
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                TaskCompletionSource taskCompletionSource2 = TaskCompletionSource.this;
                if (task.isSuccessful()) {
                    taskCompletionSource2.e(O.c(((zzaa) task.getResult()).zza()));
                    return;
                }
                Exception exception = task.getException();
                if (exception instanceof C2438a) {
                    taskCompletionSource2.e(O.b(((C2438a) exception).a()));
                } else {
                    F0.a(exception);
                    taskCompletionSource2.d(exception);
                }
            }
        });
        return taskCompletionSource.a();
    }

    final /* synthetic */ Task b(zzy zzyVar, boolean z5, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if ((exception instanceof C2438a) && ((C2438a) exception).b() == 20) {
                AbstractC1579v0.a("GamesAuthenticator", "Service connection suspended during the first sign-in attempt. Trying again.");
                return c().c(zzyVar, z5);
            }
        }
        return task;
    }
}
