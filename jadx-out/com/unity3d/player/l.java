package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IPermissionRequestCallbacks f22944a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f22945b;

    /* renamed from: c, reason: collision with root package name */
    public final int f22946c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22947d;

    public l(com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks, java.lang.String str, int i9, boolean z9) {
        this.f22944a = iPermissionRequestCallbacks;
        this.f22945b = str;
        this.f22946c = i9;
        this.f22947d = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f22946c;
        if (i9 != -1) {
            if (i9 == 0) {
                this.f22944a.onPermissionGranted(this.f22945b);
            }
        } else if (android.os.Build.VERSION.SDK_INT >= 30 || this.f22947d) {
            this.f22944a.onPermissionDenied(this.f22945b);
        } else {
            this.f22944a.onPermissionDeniedAndDontAskAgain(this.f22945b);
        }
    }
}
