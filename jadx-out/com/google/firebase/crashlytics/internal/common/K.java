package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class K {
    private static void a(java.io.InputStream inputStream, java.io.File file) {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        java.util.zip.GZIPOutputStream gZIPOutputStream = null;
        try {
            java.util.zip.GZIPOutputStream gZIPOutputStream2 = new java.util.zip.GZIPOutputStream(new java.io.FileOutputStream(file));
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        gZIPOutputStream2.finish();
                        com.google.firebase.crashlytics.internal.common.AbstractC1843h.g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, read);
                } catch (java.lang.Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    com.google.firebase.crashlytics.internal.common.AbstractC1843h.g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
        }
    }

    static void b(java.io.File file, java.util.List list) {
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.firebase.crashlytics.internal.common.J j9 = (com.google.firebase.crashlytics.internal.common.J) it.next();
            java.io.InputStream inputStream = null;
            try {
                inputStream = j9.b();
                if (inputStream != null) {
                    a(inputStream, new java.io.File(file, j9.a()));
                }
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.g(null);
                throw th;
            }
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.g(inputStream);
        }
    }
}
