package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g implements com.google.android.gms.tasks.OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IAssetPackManagerStatusQueryCallback f22920a;

    /* renamed from: b, reason: collision with root package name */
    public final android.os.Looper f22921b = android.os.Looper.myLooper();

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f22922c;

    public g(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        this.f22920a = iAssetPackManagerStatusQueryCallback;
        this.f22922c = strArr;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(com.google.android.gms.tasks.Task task) {
        if (this.f22920a == null) {
            return;
        }
        int i9 = 0;
        try {
            com.google.android.play.core.assetpacks.AssetPackStates assetPackStates = (com.google.android.play.core.assetpacks.AssetPackStates) task.getResult();
            java.util.Map packStates = assetPackStates.packStates();
            int size = packStates.size();
            java.lang.String[] strArr = new java.lang.String[size];
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (com.google.android.play.core.assetpacks.AssetPackState assetPackState : packStates.values()) {
                strArr[i9] = assetPackState.name();
                iArr[i9] = assetPackState.status();
                iArr2[i9] = assetPackState.errorCode();
                i9++;
            }
            new android.os.Handler(this.f22921b).post(new com.unity3d.player.f(this.f22920a, assetPackStates.totalBytes(), strArr, iArr, iArr2));
        } catch (v4.C3342d e9) {
            e = e9;
            java.lang.String message = e.getMessage();
            for (java.lang.String str : this.f22922c) {
                if (message.contains(str)) {
                    android.os.Handler handler = new android.os.Handler(this.f22921b);
                    com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback = this.f22920a;
                    java.lang.String[] strArr2 = {str};
                    int[] iArr3 = {0};
                    do {
                        e = e.getCause();
                    } while (e != null);
                    handler.post(new com.unity3d.player.f(iAssetPackManagerStatusQueryCallback, 0L, strArr2, iArr3, new int[]{-100}));
                    return;
                }
            }
            java.lang.String[] strArr3 = this.f22922c;
            int[] iArr4 = new int[strArr3.length];
            int[] iArr5 = new int[strArr3.length];
            for (int i10 = 0; i10 < this.f22922c.length; i10++) {
                iArr4[i10] = 0;
                java.lang.Throwable th = e;
                do {
                    th = th.getCause();
                } while (th != null);
                iArr5[i10] = -100;
            }
            new android.os.Handler(this.f22921b).post(new com.unity3d.player.f(this.f22920a, 0L, this.f22922c, iArr4, iArr5));
        }
    }
}
