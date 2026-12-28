package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback f22881a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f22882b;

    public c(com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback, boolean z9) {
        this.f22881a = iAssetPackManagerMobileDataConfirmationCallback;
        this.f22882b = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22881a.onMobileDataConfirmationResult(this.f22882b);
    }
}
