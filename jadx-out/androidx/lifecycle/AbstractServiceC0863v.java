package androidx.lifecycle;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractServiceC0863v extends android.app.Service implements androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.S f10328a = new androidx.lifecycle.S(this);

    @Override // androidx.lifecycle.r
    public androidx.lifecycle.AbstractC0853k getLifecycle() {
        return this.f10328a.a();
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        this.f10328a.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f10328a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f10328a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(android.content.Intent intent, int i9) {
        this.f10328a.e();
        super.onStart(intent, i9);
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        return super.onStartCommand(intent, i9, i10);
    }
}
