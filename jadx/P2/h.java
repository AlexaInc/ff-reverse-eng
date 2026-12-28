package P2;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {
    public static boolean a(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    public static boolean b(Context context) {
        return androidx.core.content.b.a(context, "android.permission.RECORD_AUDIO") == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(android.content.Context r5) {
        /*
            boolean r0 = a(r5)
            r1 = 0
            java.lang.String r2 = "MicrophoneStatusChecker"
            if (r0 != 0) goto L15
            O8.a$c r5 = O8.a.f(r2)
            java.lang.String r0 = "Device has no microphone"
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r5.a(r0, r2)
            return r1
        L15:
            boolean r5 = b(r5)
            if (r5 != 0) goto L27
            O8.a$c r5 = O8.a.f(r2)
            java.lang.String r0 = "No RECORD_AUDIO permission"
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r5.a(r0, r2)
            return r1
        L27:
            r5 = 0
            android.media.MediaRecorder r0 = new android.media.MediaRecorder     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L57 java.io.IOException -> L5c
            r0.<init>()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L57 java.io.IOException -> L5c
            r5 = 1
            r0.setAudioSource(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e java.io.IOException -> L50
            r0.setOutputFormat(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e java.io.IOException -> L50
            r0.setAudioEncoder(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e java.io.IOException -> L50
            java.lang.String r3 = "/dev/null"
            r0.setOutputFile(r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e java.io.IOException -> L50
            r0.prepare()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e java.io.IOException -> L50
            r0.release()     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r0 = move-exception
            O8.a$c r1 = O8.a.f(r2)
            r1.c(r0)
            return r5
        L4c:
            r5 = move-exception
            goto L8d
        L4e:
            r5 = move-exception
            goto L61
        L50:
            r5 = move-exception
            goto L77
        L52:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L8d
        L57:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L61
        L5c:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r4
            goto L77
        L61:
            O8.a$c r3 = O8.a.f(r2)     // Catch: java.lang.Throwable -> L4c
            r3.c(r5)     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L76
            r0.release()     // Catch: java.lang.Exception -> L6e
            goto L76
        L6e:
            r5 = move-exception
            O8.a$c r0 = O8.a.f(r2)
            r0.c(r5)
        L76:
            return r1
        L77:
            O8.a$c r3 = O8.a.f(r2)     // Catch: java.lang.Throwable -> L4c
            r3.c(r5)     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L8c
            r0.release()     // Catch: java.lang.Exception -> L84
            goto L8c
        L84:
            r5 = move-exception
            O8.a$c r0 = O8.a.f(r2)
            r0.c(r5)
        L8c:
            return r1
        L8d:
            if (r0 == 0) goto L9b
            r0.release()     // Catch: java.lang.Exception -> L93
            goto L9b
        L93:
            r0 = move-exception
            O8.a$c r1 = O8.a.f(r2)
            r1.c(r0)
        L9b:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.h.c(android.content.Context):boolean");
    }
}
