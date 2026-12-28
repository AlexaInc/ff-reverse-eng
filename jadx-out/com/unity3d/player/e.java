package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e implements com.google.android.gms.tasks.OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final com.unity3d.player.IAssetPackManagerDownloadStatusCallback f22898a;

    /* renamed from: b, reason: collision with root package name */
    public final android.os.Looper f22899b = android.os.Looper.myLooper();

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f22900c;

    public e(java.lang.String str, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        this.f22898a = iAssetPackManagerDownloadStatusCallback;
        this.f22900c = str;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(com.google.android.gms.tasks.Task task) {
        try {
            com.google.android.play.core.assetpacks.AssetPackStates assetPackStates = (com.google.android.play.core.assetpacks.AssetPackStates) task.getResult();
            java.util.Map packStates = assetPackStates.packStates();
            if (packStates.size() == 0) {
                return;
            }
            for (com.google.android.play.core.assetpacks.AssetPackState assetPackState : packStates.values()) {
                if (assetPackState.errorCode() != 0 || assetPackState.status() == 4 || assetPackState.status() == 5 || assetPackState.status() == 0) {
                    java.lang.String name = assetPackState.name();
                    int status = assetPackState.status();
                    int errorCode = assetPackState.errorCode();
                    long j9 = assetPackStates.totalBytes();
                    new android.os.Handler(this.f22899b).post(new com.unity3d.player.RunnableC1886a(java.util.Collections.singleton(this.f22898a), name, status, j9, status == 4 ? j9 : 0L, 0, errorCode));
                } else {
                    com.unity3d.player.h hVar = com.unity3d.player.h.f22926d;
                    java.lang.String name2 = assetPackState.name();
                    com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback = this.f22898a;
                    android.os.Looper looper = this.f22899b;
                    hVar.getClass();
                    synchronized (com.unity3d.player.h.f22926d) {
                        try {
                            com.unity3d.player.C1887b c1887b = hVar.f22929c;
                            if (c1887b == null) {
                                com.unity3d.player.C1887b c1887b2 = new com.unity3d.player.C1887b(hVar, iAssetPackManagerDownloadStatusCallback, looper);
                                hVar.f22927a.registerListener(c1887b2);
                                hVar.f22929c = c1887b2;
                            } else {
                                c1887b.a(iAssetPackManagerDownloadStatusCallback);
                            }
                            hVar.f22928b.add(name2);
                            hVar.f22927a.fetch(java.util.Collections.singletonList(name2));
                        } finally {
                        }
                    }
                }
            }
        } catch (v4.C3342d e9) {
            e = e9;
            java.lang.String str = this.f22900c;
            do {
                e = e.getCause();
            } while (e != null);
            new android.os.Handler(this.f22899b).post(new com.unity3d.player.RunnableC1886a(java.util.Collections.singleton(this.f22898a), str, 0, 0L, 0L, 0, -100));
        }
    }
}
