package com.google.android.play.deku;

import android.os.Bundle;
import android.util.Log;
import com.google.android.play.deku.config.DekuFeatureFlags;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends s {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ DekuLifecycleManager f18241g;

    /* synthetic */ h(DekuLifecycleManager dekuLifecycleManager, byte[] bArr) {
        Objects.requireNonNull(dekuLifecycleManager);
        this.f18241g = dekuLifecycleManager;
    }

    @Override // com.google.android.play.deku.t
    public final void A1(int i5, Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            Log.i("DekuLifecycleManager", "sendPlayTreatmentInfo() received");
            try {
                dekuLifecycleManager.zzz().a(i5);
            } catch (Throwable th) {
                Log.w("DekuLifecycleManager", "sendPlayTreatmentInfo failed.", th);
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void F(int i5, Bundle bundle) {
        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 26);
        sb.append("Controller returned error ");
        sb.append(i5);
        Log.w("DekuLifecycleManager", sb.toString());
        this.f18241g.zzf();
    }

    @Override // com.google.android.play.deku.t
    public final void d(Bundle bundle) {
        boolean isScreenCaptureSupported;
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            try {
                if (dekuLifecycleManager.zzy() != null) {
                    isScreenCaptureSupported = DekuLifecycleManager.isScreenCaptureSupported();
                    if (isScreenCaptureSupported) {
                        dekuLifecycleManager.zzy().c(bundle);
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void d1(boolean z5, Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            Log.i("DekuLifecycleManager", "sendSidekickRenderedInfo() received");
            try {
                dekuLifecycleManager.zzz().b(z5);
            } catch (Throwable th) {
                Log.w("DekuLifecycleManager", "sendSidekickRenderedInfo failed.", th);
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void f0(v vVar, Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzq(vVar);
                dekuLifecycleManager.zzs(true);
                if (bundle == null || bundle.isEmpty()) {
                    dekuLifecycleManager.zzv(-1);
                    DekuFeatureFlags.setFeatureFlagsBundle(null);
                } else {
                    dekuLifecycleManager.zzv(bundle.getInt("dekuPlayVersion", -1));
                    DekuFeatureFlags.setFeatureFlagsBundle(bundle.getBundle("dekuClientFeatureFlags"));
                }
                dekuLifecycleManager.zzd();
                dekuLifecycleManager.zzk();
                Log.i("DekuLifecycleManager", String.format("Controller connected (Client version: %d; Play version: %d)", 16, Integer.valueOf(dekuLifecycleManager.zzu())));
            } finally {
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void h0(final Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            dekuLifecycleManager.zzw().post(new Runnable() { // from class: com.google.android.play.deku.g
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    boolean isScreenCaptureSupported;
                    Bundle bundle2 = bundle;
                    h hVar = h.this;
                    try {
                        DekuLifecycleManager dekuLifecycleManager2 = hVar.f18241g;
                        if (dekuLifecycleManager2.zzy() != null) {
                            isScreenCaptureSupported = DekuLifecycleManager.isScreenCaptureSupported();
                            if (isScreenCaptureSupported) {
                                dekuLifecycleManager2.zzy().b(bundle2);
                            }
                        }
                    } catch (Throwable th) {
                        Log.w("DekuLifecycleManager", "onConfigureCapture failed.", th);
                        hVar.f18241g.logToServer(9, th);
                    }
                }
            });
        }
    }

    @Override // com.google.android.play.deku.t
    public final void n(w wVar, String str, Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            try {
                if (dekuLifecycleManager.zzA() != null) {
                    dekuLifecycleManager.zzA().d(wVar, str, bundle);
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void x(w wVar, String str, Bundle bundle) {
        DekuLifecycleManager dekuLifecycleManager = this.f18241g;
        synchronized (dekuLifecycleManager) {
            try {
                if (dekuLifecycleManager.zzA() != null && dekuLifecycleManager.zzm()) {
                    dekuLifecycleManager.zzA().c(wVar, str, bundle);
                }
            } finally {
            }
        }
    }
}
