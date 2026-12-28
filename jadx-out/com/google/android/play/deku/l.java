package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.deku.DekuLifecycleManager f21330a;

    /* synthetic */ l(com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager, byte[] bArr) {
        j$.util.Objects.requireNonNull(dekuLifecycleManager);
        this.f21330a = dekuLifecycleManager;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(android.content.ComponentName componentName) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21330a;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzf();
            } catch (java.lang.Throwable th) {
                android.util.Log.w("DekuLifecycleManager", "onBindingDied failed.", th);
            }
            if (dekuLifecycleManager.zzt() >= 5) {
                android.util.Log.w("DekuLifecycleManager", "Bind attempts exceeded, not rebinding.");
            } else {
                dekuLifecycleManager.zze();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(android.content.ComponentName componentName) {
        this.f21330a.zzf();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21330a;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzr(true);
                dekuLifecycleManager.zzo(com.google.android.play.deku.q.g(iBinder));
            } catch (java.lang.Throwable th) {
                android.util.Log.w("DekuLifecycleManager", "onServiceConnected failed.", th);
            }
            if (dekuLifecycleManager.zzn() == null) {
                android.util.Log.w("DekuLifecycleManager", "Null service returned.");
            } else {
                dekuLifecycleManager.zzn().r(dekuLifecycleManager.zzl(), dekuLifecycleManager.zzx().getPackageName(), 16, android.os.Bundle.EMPTY);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        this.f21330a.zzg();
    }
}
