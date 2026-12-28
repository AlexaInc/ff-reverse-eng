package T4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f2595b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ t f2596c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, TaskCompletionSource taskCompletionSource, j jVar) {
        super(taskCompletionSource);
        this.f2596c = tVar;
        this.f2595b = jVar;
    }

    @Override // T4.j
    public final void a() {
        t.m(this.f2596c, this.f2595b);
    }
}
