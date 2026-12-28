package x3;

/* renamed from: x3.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final /* synthetic */ class ExecutorC3441x implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Handler f32271a;

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable runnable) {
        this.f32271a.post(runnable);
    }
}
