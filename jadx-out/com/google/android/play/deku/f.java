package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.deku.DekuLifecycleManager f21321a;

    f(com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager) {
        j$.util.Objects.requireNonNull(dekuLifecycleManager);
        this.f21321a = dekuLifecycleManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            com.google.android.play.deku.DekuLifecycleManager r0 = r7.f21321a
            monitor-enter(r0)
            r1 = -1
            r2 = 0
            android.graphics.Rect r3 = r0.zzh()     // Catch: java.lang.Throwable -> L39
            int r4 = r0.zzi()     // Catch: java.lang.Throwable -> L35
            com.google.android.play.deku.v r5 = r0.zzp()     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L44
            if (r3 == 0) goto L44
            if (r4 == r1) goto L44
            android.graphics.Rect r1 = r0.zzB()     // Catch: java.lang.Throwable -> L28
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            int r1 = r0.zzD()     // Catch: java.lang.Throwable -> L28
            if (r4 == r1) goto L44
            goto L2a
        L28:
            r1 = move-exception
            goto L3d
        L2a:
            r0.zzC(r3)     // Catch: java.lang.Throwable -> L28
            r0.zzE(r4)     // Catch: java.lang.Throwable -> L28
            com.google.android.play.deku.v r2 = r0.zzp()     // Catch: java.lang.Throwable -> L28
            goto L44
        L35:
            r4 = move-exception
            r1 = r4
            r4 = -1
            goto L3d
        L39:
            r3 = move-exception
            r1 = r3
            r4 = -1
            r3 = r2
        L3d:
            java.lang.String r5 = "DekuLifecycleManager"
            java.lang.String r6 = "SDK debounced onDisplayChanged failed to read state."
            android.util.Log.w(r5, r6, r1)     // Catch: java.lang.Throwable -> L63
        L44:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            if (r2 == 0) goto L62
            android.os.Bundle r0 = android.os.Bundle.EMPTY     // Catch: java.lang.Throwable -> L4d
            r2.R(r3, r4, r0)     // Catch: java.lang.Throwable -> L4d
            goto L62
        L4d:
            r0 = move-exception
            java.lang.String r1 = "DekuLifecycleManager"
            java.lang.String r2 = "SDK debounced onDisplayChanged failed."
            android.util.Log.w(r1, r2, r0)
            com.google.android.play.deku.DekuLifecycleManager r1 = r7.f21321a
            monitor-enter(r1)
            r2 = 12
            r1.logToServer(r2, r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5f
            goto L62
        L5f:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5f
            throw r0
        L62:
            return
        L63:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.deku.f.run():void");
    }
}
