package androidx.work.impl.background.systemalarm;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SystemAlarmService extends androidx.lifecycle.AbstractServiceC0863v implements androidx.work.impl.background.systemalarm.e.c {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f11724d = P0.AbstractC0581u.i("SystemAlarmService");

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.impl.background.systemalarm.e f11725b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11726c;

    private void f() {
        androidx.work.impl.background.systemalarm.e eVar = new androidx.work.impl.background.systemalarm.e(this);
        this.f11725b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void a() {
        this.f11726c = true;
        P0.AbstractC0581u.e().a(f11724d, "All commands completed in dispatcher");
        Z0.E.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public void onCreate() {
        super.onCreate();
        f();
        this.f11726c = false;
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f11726c = true;
        this.f11725b.k();
    }

    @Override // androidx.lifecycle.AbstractServiceC0863v, android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        super.onStartCommand(intent, i9, i10);
        if (this.f11726c) {
            P0.AbstractC0581u.e().f(f11724d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f11725b.k();
            f();
            this.f11726c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f11725b.b(intent, i10);
        return 3;
    }
}
