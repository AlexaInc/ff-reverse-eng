package com.google.android.play.deku;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ DekuLifecycleManager f18247a;

    /* synthetic */ l(DekuLifecycleManager dekuLifecycleManager, byte[] bArr) {
        Objects.requireNonNull(dekuLifecycleManager);
        this.f18247a = dekuLifecycleManager;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        DekuLifecycleManager dekuLifecycleManager = this.f18247a;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzf();
            } catch (Throwable th) {
                Log.w("DekuLifecycleManager", "onBindingDied failed.", th);
            }
            if (dekuLifecycleManager.zzt() >= 5) {
                Log.w("DekuLifecycleManager", "Bind attempts exceeded, not rebinding.");
            } else {
                dekuLifecycleManager.zze();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.f18247a.zzf();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        DekuLifecycleManager dekuLifecycleManager = this.f18247a;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzr(true);
                dekuLifecycleManager.zzo(q.g(iBinder));
            } catch (Throwable th) {
                Log.w("DekuLifecycleManager", "onServiceConnected failed.", th);
            }
            if (dekuLifecycleManager.zzn() == null) {
                Log.w("DekuLifecycleManager", "Null service returned.");
            } else {
                dekuLifecycleManager.zzn().r(dekuLifecycleManager.zzl(), dekuLifecycleManager.zzx().getPackageName(), 16, Bundle.EMPTY);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f18247a.zzg();
    }
}
