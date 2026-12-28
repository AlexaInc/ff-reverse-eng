package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d implements com.google.android.gms.tasks.OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback f22885a;

    /* renamed from: b, reason: collision with root package name */
    public final android.os.Looper f22886b = android.os.Looper.myLooper();

    public d(com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        this.f22885a = iAssetPackManagerMobileDataConfirmationCallback;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(java.lang.Object obj) {
        java.lang.Integer num = (java.lang.Integer) obj;
        if (this.f22885a != null) {
            new android.os.Handler(this.f22886b).post(new com.unity3d.player.c(this.f22885a, num.intValue() == -1));
        }
    }
}
