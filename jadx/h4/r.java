package h4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class r implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final Application f19212a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f19213b = false;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1572s f19214c;

    /* synthetic */ r(C1572s c1572s, Application application, AbstractC1567p abstractC1567p) {
        this.f19214c = c1572s;
        this.f19212a = application;
    }

    static /* bridge */ /* synthetic */ void a(r rVar) {
        if (rVar.f19213b) {
            return;
        }
        rVar.f19212a.registerActivityLifecycleCallbacks(rVar);
        rVar.f19213b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f19212a.unregisterActivityLifecycleCallbacks(this);
        if (this.f19213b) {
            this.f19213b = false;
            AbstractC1579v0.a("AutomaticGamesAuthenticator", "Automatic connection attempt triggered");
            this.f19214c.f19221b.zza();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
