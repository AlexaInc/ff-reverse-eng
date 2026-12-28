package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class r implements android.app.Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Application f24469a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24470b = false;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ h4.C2066s f24471c;

    /* synthetic */ r(h4.C2066s c2066s, android.app.Application application, h4.AbstractC2061p abstractC2061p) {
        this.f24471c = c2066s;
        this.f24469a = application;
    }

    static /* bridge */ /* synthetic */ void a(h4.r rVar) {
        if (rVar.f24470b) {
            return;
        }
        rVar.f24469a.registerActivityLifecycleCallbacks(rVar);
        rVar.f24470b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        this.f24469a.unregisterActivityLifecycleCallbacks(this);
        if (this.f24470b) {
            this.f24470b = false;
            h4.AbstractC2073v0.a("AutomaticGamesAuthenticator", "Automatic connection attempt triggered");
            this.f24471c.f24478b.zza();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
    }
}
