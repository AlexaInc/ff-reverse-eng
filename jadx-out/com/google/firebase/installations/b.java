package com.google.firebase.installations;

/* loaded from: /home/user/ff_apk/classes3.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private final java.nio.channels.FileChannel f22234a;

    /* renamed from: b, reason: collision with root package name */
    private final java.nio.channels.FileLock f22235b;

    private b(java.nio.channels.FileChannel fileChannel, java.nio.channels.FileLock fileLock) {
        this.f22234a = fileChannel;
        this.f22235b = fileLock;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.firebase.installations.b a(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            java.io.File r4 = r4.getFilesDir()     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            r1.<init>(r4, r5)     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            java.lang.String r5 = "rw"
            r4.<init>(r1, r5)     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            java.nio.channels.FileChannel r4 = r4.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L2c java.lang.Error -> L30 java.io.IOException -> L32
            java.nio.channels.FileLock r5 = r4.lock()     // Catch: java.nio.channels.OverlappingFileLockException -> L25 java.lang.Error -> L28 java.io.IOException -> L2a
            com.google.firebase.installations.b r1 = new com.google.firebase.installations.b     // Catch: java.nio.channels.OverlappingFileLockException -> L1f java.lang.Error -> L21 java.io.IOException -> L23
            r1.<init>(r4, r5)     // Catch: java.nio.channels.OverlappingFileLockException -> L1f java.lang.Error -> L21 java.io.IOException -> L23
            return r1
        L1f:
            r1 = move-exception
            goto L34
        L21:
            r1 = move-exception
            goto L34
        L23:
            r1 = move-exception
            goto L34
        L25:
            r1 = move-exception
        L26:
            r5 = r0
            goto L34
        L28:
            r1 = move-exception
            goto L26
        L2a:
            r1 = move-exception
            goto L26
        L2c:
            r1 = move-exception
        L2d:
            r4 = r0
            r5 = r4
            goto L34
        L30:
            r1 = move-exception
            goto L2d
        L32:
            r1 = move-exception
            goto L2d
        L34:
            java.lang.String r2 = "CrossProcessLock"
            java.lang.String r3 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r2, r3, r1)
            if (r5 == 0) goto L42
            r5.release()     // Catch: java.io.IOException -> L41
            goto L42
        L41:
        L42:
            if (r4 == 0) goto L47
            r4.close()     // Catch: java.io.IOException -> L47
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.b.a(android.content.Context, java.lang.String):com.google.firebase.installations.b");
    }

    void b() {
        try {
            this.f22235b.release();
            this.f22234a.close();
        } catch (java.io.IOException e9) {
            android.util.Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e9);
        }
    }
}
