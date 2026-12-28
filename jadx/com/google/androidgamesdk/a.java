package com.google.androidgamesdk;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwappyDisplayManager f18281b;

    public a(SwappyDisplayManager swappyDisplayManager, int i5) {
        this.f18281b = swappyDisplayManager;
        this.f18280a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        activity = this.f18281b.mActivity;
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.preferredDisplayModeId = this.f18280a;
        window.setAttributes(attributes);
    }
}
