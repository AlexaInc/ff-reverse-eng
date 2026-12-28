package com.unity3d.player;

/* renamed from: com.unity3d.player.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1887b implements com.google.android.play.core.assetpacks.AssetPackStateUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final java.util.HashSet f22866a;

    /* renamed from: b, reason: collision with root package name */
    public final android.os.Looper f22867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.h f22868c;

    public C1887b(com.unity3d.player.h hVar, com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, android.os.Looper looper) {
        this.f22868c = hVar;
        java.util.HashSet hashSet = new java.util.HashSet();
        this.f22866a = hashSet;
        hashSet.add(iAssetPackManagerDownloadStatusCallback);
        this.f22867b = looper;
    }

    public final synchronized void a(com.unity3d.player.IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        this.f22866a.add(iAssetPackManagerDownloadStatusCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057 A[Catch: all -> 0x0018, TRY_ENTER, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0003, B:6:0x000a, B:8:0x0011, B:11:0x004d, B:16:0x0057, B:17:0x0087, B:19:0x001b, B:20:0x001d, B:34:0x008a, B:22:0x001e, B:24:0x0033, B:27:0x0043, B:28:0x003e, B:29:0x004c), top: B:3:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateUpdate(java.lang.Object r13) {
        /*
            r12 = this;
            com.google.android.play.core.assetpacks.AssetPackState r13 = (com.google.android.play.core.assetpacks.AssetPackState) r13
            monitor-enter(r12)
            int r0 = r13.status()     // Catch: java.lang.Throwable -> L18
            r1 = 4
            if (r0 == r1) goto L1b
            int r0 = r13.status()     // Catch: java.lang.Throwable -> L18
            r1 = 5
            if (r0 == r1) goto L1b
            int r0 = r13.status()     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L4d
            goto L1b
        L18:
            r0 = move-exception
            r13 = r0
            goto L8b
        L1b:
            com.unity3d.player.h r1 = com.unity3d.player.h.f22926d     // Catch: java.lang.Throwable -> L18
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L18
            com.unity3d.player.h r0 = r12.f22868c     // Catch: java.lang.Throwable -> L49
            java.util.HashSet r0 = r0.f22928b     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = r13.name()     // Catch: java.lang.Throwable -> L49
            r0.remove(r2)     // Catch: java.lang.Throwable -> L49
            com.unity3d.player.h r0 = r12.f22868c     // Catch: java.lang.Throwable -> L49
            java.util.HashSet r0 = r0.f22928b     // Catch: java.lang.Throwable -> L49
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L4c
            com.unity3d.player.h r0 = r12.f22868c     // Catch: java.lang.Throwable -> L49
            com.unity3d.player.b r2 = r0.f22929c     // Catch: java.lang.Throwable -> L49
            boolean r3 = g.x.a(r2)     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L3e
            goto L43
        L3e:
            com.google.android.play.core.assetpacks.AssetPackManager r0 = r0.f22927a     // Catch: java.lang.Throwable -> L49
            r0.unregisterListener(r2)     // Catch: java.lang.Throwable -> L49
        L43:
            com.unity3d.player.h r0 = r12.f22868c     // Catch: java.lang.Throwable -> L49
            r2 = 0
            r0.f22929c = r2     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r0 = move-exception
            r13 = r0
            goto L89
        L4c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
        L4d:
            java.util.HashSet r0 = r12.f22866a     // Catch: java.lang.Throwable -> L18
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L57
            monitor-exit(r12)
            return
        L57:
            android.os.Handler r0 = new android.os.Handler     // Catch: java.lang.Throwable -> L18
            android.os.Looper r1 = r12.f22867b     // Catch: java.lang.Throwable -> L18
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L18
            com.unity3d.player.a r2 = new com.unity3d.player.a     // Catch: java.lang.Throwable -> L18
            java.util.HashSet r1 = r12.f22866a     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.clone()     // Catch: java.lang.Throwable -> L18
            r3 = r1
            java.util.Set r3 = (java.util.Set) r3     // Catch: java.lang.Throwable -> L18
            java.lang.String r4 = r13.name()     // Catch: java.lang.Throwable -> L18
            int r5 = r13.status()     // Catch: java.lang.Throwable -> L18
            long r6 = r13.totalBytesToDownload()     // Catch: java.lang.Throwable -> L18
            long r8 = r13.bytesDownloaded()     // Catch: java.lang.Throwable -> L18
            int r10 = r13.transferProgressPercentage()     // Catch: java.lang.Throwable -> L18
            int r11 = r13.errorCode()     // Catch: java.lang.Throwable -> L18
            r2.<init>(r3, r4, r5, r6, r8, r10, r11)     // Catch: java.lang.Throwable -> L18
            r0.post(r2)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L18
            return
        L89:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            throw r13     // Catch: java.lang.Throwable -> L18
        L8b:
            monitor-exit(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.player.C1887b.onStateUpdate(java.lang.Object):void");
    }
}
