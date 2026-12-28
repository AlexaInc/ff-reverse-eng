package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class m extends T4.j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ T4.j f4386b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ T4.t f4387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(T4.t tVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, T4.j jVar) {
        super(taskCompletionSource);
        this.f4387c = tVar;
        this.f4386b = jVar;
    }

    @Override // T4.j
    public final void a() {
        T4.t.m(this.f4387c, this.f4386b);
    }
}
