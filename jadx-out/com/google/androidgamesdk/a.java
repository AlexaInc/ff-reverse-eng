package com.google.androidgamesdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21363a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.androidgamesdk.SwappyDisplayManager f21364b;

    public a(com.google.androidgamesdk.SwappyDisplayManager swappyDisplayManager, int i9) {
        this.f21364b = swappyDisplayManager;
        this.f21363a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.app.Activity activity;
        activity = this.f21364b.mActivity;
        android.view.Window window = activity.getWindow();
        android.view.WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.preferredDisplayModeId = this.f21363a;
        window.setAttributes(attributes);
    }
}
