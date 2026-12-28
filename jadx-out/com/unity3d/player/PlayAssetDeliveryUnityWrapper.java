package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
class PlayAssetDeliveryUnityWrapper {

    /* renamed from: b, reason: collision with root package name */
    private static com.unity3d.player.PlayAssetDeliveryUnityWrapper f22851b;

    /* renamed from: a, reason: collision with root package name */
    private final com.unity3d.player.h f22852a;

    private PlayAssetDeliveryUnityWrapper(android.content.Context context) {
        this.f22852a = null;
        if (f22851b != null) {
            throw new java.lang.RuntimeException("PlayAssetDeliveryUnityWrapper should be created only once. Use getInstance() instead.");
        }
        try {
            if (getClass().getClassLoader().loadClass("com.google.android.play.core.assetpacks.AssetPackManager").getMethod("getPackStates", java.util.List.class).getReturnType().getName().equals("com.google.android.gms.tasks.Task")) {
                this.f22852a = a(context);
            }
        } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException | java.lang.SecurityException unused) {
        }
    }

    private static com.unity3d.player.h a(android.content.Context context) {
        if (com.unity3d.player.h.f22926d == null) {
            com.unity3d.player.h.f22926d = new com.unity3d.player.h(context);
        }
        return com.unity3d.player.h.f22926d;
    }

    public static synchronized com.unity3d.player.PlayAssetDeliveryUnityWrapper getInstance() {
        com.unity3d.player.PlayAssetDeliveryUnityWrapper playAssetDeliveryUnityWrapper;
        synchronized (com.unity3d.player.PlayAssetDeliveryUnityWrapper.class) {
            while (true) {
                playAssetDeliveryUnityWrapper = f22851b;
                if (playAssetDeliveryUnityWrapper == null) {
                    try {
                        com.unity3d.player.PlayAssetDeliveryUnityWrapper.class.wait(3000L);
                    } catch (java.lang.InterruptedException e9) {
                        G6.w.a(6, e9.getMessage());
                    }
                }
            }
        }
        return playAssetDeliveryUnityWrapper;
    }

    public static synchronized com.unity3d.player.PlayAssetDeliveryUnityWrapper init(android.content.Context context) {
        com.unity3d.player.PlayAssetDeliveryUnityWrapper playAssetDeliveryUnityWrapper;
        synchronized (com.unity3d.player.PlayAssetDeliveryUnityWrapper.class) {
            if (f22851b != null) {
                throw new java.lang.RuntimeException("PlayAssetDeliveryUnityWrapper.init() should be called only once. Use getInstance() instead.");
            }
            f22851b = new com.unity3d.player.PlayAssetDeliveryUnityWrapper(context);
            com.unity3d.player.PlayAssetDeliveryUnityWrapper.class.notifyAll();
            playAssetDeliveryUnityWrapper = f22851b;
        }
        return playAssetDeliveryUnityWrapper;
    }

    public void cancelAssetPackDownload(java.lang.String str) {
        cancelAssetPackDownloads(new java.lang.String[]{str});
    }

    public void cancelAssetPackDownloads(java.lang.String[] strArr) {
        a();
        this.f22852a.f22927a.cancel(java.util.Arrays.asList(strArr));
    }

    public void downloadAssetPack(java.lang.String str, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        downloadAssetPacks(new java.lang.String[]{str}, iAssetPackManagerDownloadStatusCallback);
    }

    public void downloadAssetPacks(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        a();
        com.unity3d.player.h hVar = this.f22852a;
        hVar.getClass();
        for (java.lang.String str : strArr) {
            hVar.f22927a.getPackStates(java.util.Collections.singletonList(str)).addOnCompleteListener(new com.unity3d.player.e(str, iAssetPackManagerDownloadStatusCallback));
        }
    }

    public java.lang.String getAssetPackPath(java.lang.String str) {
        a();
        com.google.android.play.core.assetpacks.AssetPackLocation packLocation = this.f22852a.f22927a.getPackLocation(str);
        return packLocation == null ? "" : packLocation.assetsPath();
    }

    public void getAssetPackState(java.lang.String str, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        getAssetPackStates(new java.lang.String[]{str}, iAssetPackManagerStatusQueryCallback);
    }

    public void getAssetPackStates(java.lang.String[] strArr, com.unity3d.player.IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        a();
        this.f22852a.f22927a.getPackStates(java.util.Arrays.asList(strArr)).addOnCompleteListener(new com.unity3d.player.g(strArr, iAssetPackManagerStatusQueryCallback));
    }

    public boolean playCoreApiMissing() {
        return this.f22852a == null;
    }

    public java.lang.Object registerDownloadStatusListener(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        a();
        com.unity3d.player.h hVar = this.f22852a;
        hVar.getClass();
        com.unity3d.player.C1887b c1887b = new com.unity3d.player.C1887b(hVar, iAssetPackManagerDownloadStatusCallback, android.os.Looper.myLooper());
        hVar.f22927a.registerListener(c1887b);
        return c1887b;
    }

    public void removeAssetPack(java.lang.String str) {
        a();
        this.f22852a.f22927a.removePack(str);
    }

    public void requestToUseMobileData(android.app.Activity activity, com.unity3d.player.IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        a();
        this.f22852a.f22927a.showCellularDataConfirmation(activity).addOnSuccessListener(new com.unity3d.player.d(iAssetPackManagerMobileDataConfirmationCallback));
    }

    public void unregisterDownloadStatusListener(java.lang.Object obj) {
        a();
        com.unity3d.player.h hVar = this.f22852a;
        if (obj instanceof com.unity3d.player.C1887b) {
            hVar.f22927a.unregisterListener((com.unity3d.player.C1887b) obj);
        } else {
            hVar.getClass();
        }
    }

    private void a() {
        if (playCoreApiMissing()) {
            throw new java.lang.RuntimeException("AssetPackManager API is not available! Make sure your gradle project includes 'com.google.android.play:asset-delivery' dependency.");
        }
    }
}
