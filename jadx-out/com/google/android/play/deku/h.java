package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h extends com.google.android.play.deku.s {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.deku.DekuLifecycleManager f21324g;

    /* synthetic */ h(com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager, byte[] bArr) {
        j$.util.Objects.requireNonNull(dekuLifecycleManager);
        this.f21324g = dekuLifecycleManager;
    }

    @Override // com.google.android.play.deku.t
    public final void A1(int i9, android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
        synchronized (dekuLifecycleManager) {
            android.util.Log.i("DekuLifecycleManager", "sendPlayTreatmentInfo() received");
            try {
                dekuLifecycleManager.zzz().a(i9);
            } catch (java.lang.Throwable th) {
                android.util.Log.w("DekuLifecycleManager", "sendPlayTreatmentInfo failed.", th);
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void F(int i9, android.os.Bundle bundle) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i9).length() + 26);
        sb.append("Controller returned error ");
        sb.append(i9);
        android.util.Log.w("DekuLifecycleManager", sb.toString());
        this.f21324g.zzf();
    }

    @Override // com.google.android.play.deku.t
    public final void d(android.os.Bundle bundle) {
        boolean isScreenCaptureSupported;
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
        synchronized (dekuLifecycleManager) {
            try {
                if (dekuLifecycleManager.zzy() != null) {
                    isScreenCaptureSupported = com.google.android.play.deku.DekuLifecycleManager.isScreenCaptureSupported();
                    if (isScreenCaptureSupported) {
                        dekuLifecycleManager.zzy().c(bundle);
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void d1(boolean z9, android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
        synchronized (dekuLifecycleManager) {
            android.util.Log.i("DekuLifecycleManager", "sendSidekickRenderedInfo() received");
            try {
                dekuLifecycleManager.zzz().b(z9);
            } catch (java.lang.Throwable th) {
                android.util.Log.w("DekuLifecycleManager", "sendSidekickRenderedInfo failed.", th);
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void f0(com.google.android.play.deku.v vVar, android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
        synchronized (dekuLifecycleManager) {
            try {
                dekuLifecycleManager.zzq(vVar);
                dekuLifecycleManager.zzs(true);
                if (bundle == null || bundle.isEmpty()) {
                    dekuLifecycleManager.zzv(-1);
                    com.google.android.play.deku.config.DekuFeatureFlags.setFeatureFlagsBundle(null);
                } else {
                    dekuLifecycleManager.zzv(bundle.getInt("dekuPlayVersion", -1));
                    com.google.android.play.deku.config.DekuFeatureFlags.setFeatureFlagsBundle(bundle.getBundle("dekuClientFeatureFlags"));
                }
                dekuLifecycleManager.zzd();
                dekuLifecycleManager.zzk();
                android.util.Log.i("DekuLifecycleManager", java.lang.String.format("Controller connected (Client version: %d; Play version: %d)", 16, java.lang.Integer.valueOf(dekuLifecycleManager.zzu())));
            } finally {
            }
        }
    }

    @Override // com.google.android.play.deku.t
    public final void h0(final android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
        synchronized (dekuLifecycleManager) {
            dekuLifecycleManager.zzw().post(new java.lang.Runnable() { // from class: com.google.android.play.deku.g
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    boolean isScreenCaptureSupported;
                    android.os.Bundle bundle2 = bundle;
                    com.google.android.play.deku.h hVar = com.google.android.play.deku.h.this;
                    try {
                        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager2 = hVar.f21324g;
                        if (dekuLifecycleManager2.zzy() != null) {
                            isScreenCaptureSupported = com.google.android.play.deku.DekuLifecycleManager.isScreenCaptureSupported();
                            if (isScreenCaptureSupported) {
                                dekuLifecycleManager2.zzy().b(bundle2);
                            }
                        }
                    } catch (java.lang.Throwable th) {
                        android.util.Log.w("DekuLifecycleManager", "onConfigureCapture failed.", th);
                        hVar.f21324g.logToServer(9, th);
                    }
                }
            });
        }
    }

    @Override // com.google.android.play.deku.t
    public final void n(com.google.android.play.deku.w wVar, java.lang.String str, android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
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
    public final void x(com.google.android.play.deku.w wVar, java.lang.String str, android.os.Bundle bundle) {
        com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.f21324g;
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
