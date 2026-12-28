package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
class f implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.lang.String f12975a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f12976b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.FFHapticUtils f12977c;

    f(com.appff.haptic.FFHapticUtils fFHapticUtils, java.lang.String str, int i9) {
        this.f12977c = fFHapticUtils;
        this.f12975a = str;
        this.f12976b = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.io.FileInputStream fileInputStream;
        int rTPStreamDuration;
        android.os.MemoryFile memoryFile;
        android.os.ParcelFileDescriptor parcelFileDescriptor;
        int i9;
        java.lang.Class<?> cls;
        java.lang.Class cls2;
        android.os.VibrationEffect a9;
        android.os.Vibrator vibrator;
        java.lang.Class cls3;
        android.os.MemoryFile memoryFile2;
        java.io.FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new java.io.FileInputStream(this.f12975a);
                } catch (java.lang.Exception e9) {
                    e = e9;
                }
                try {
                    try {
                        int available = fileInputStream.available();
                        byte[] bArr = new byte[available];
                        fileInputStream.read(bArr);
                        rTPStreamDuration = this.f12977c.getRTPStreamDuration(bArr);
                        android.util.Log.d("FFHapticUtils", "duration:" + rTPStreamDuration);
                        this.f12977c.freeSharedMemory();
                        this.f12977c.mf = new android.os.MemoryFile("run-act", available);
                        memoryFile = this.f12977c.mf;
                        memoryFile.writeBytes(bArr, 0, 0, available);
                        android.util.Log.d("FFHapticUtils", "memory file buffer length:" + available);
                        try {
                            java.lang.reflect.Method declaredMethod = android.os.MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                            memoryFile2 = this.f12977c.mf;
                            parcelFileDescriptor = android.os.ParcelFileDescriptor.dup((java.io.FileDescriptor) declaredMethod.invoke(memoryFile2, null));
                        } catch (java.lang.Exception e10) {
                            android.util.Log.w("FFHapticUtils", "Failed to get file descriptor.");
                            e10.printStackTrace();
                            parcelFileDescriptor = null;
                        }
                        if (parcelFileDescriptor == null) {
                            android.util.Log.e("FFHapticUtils", "Failed to get file descriptor.");
                            fileInputStream.close();
                        } else {
                            try {
                                i9 = android.os.Build.VERSION.SDK_INT;
                                cls = java.lang.Integer.TYPE;
                            } catch (java.lang.Exception e11) {
                                e11.printStackTrace();
                                android.util.Log.w("FFHapticUtils", "The system doesn't integrate FF software");
                            }
                            if (i9 >= 29) {
                                cls3 = this.f12977c.clazzVibrationEffect;
                                a9 = com.appff.haptic.a.j.a(cls3.getMethod("createStream", android.os.ParcelFileDescriptor.class, java.lang.String.class, cls).invoke(null, parcelFileDescriptor, this.f12975a, java.lang.Integer.valueOf(this.f12976b)));
                                vibrator = this.f12977c.vibrator;
                            } else if (i9 >= 26) {
                                cls2 = this.f12977c.clazzVibrationEffect;
                                a9 = com.appff.haptic.a.j.a(cls2.getMethod("createStream", java.io.FileDescriptor.class, java.lang.String.class, cls).invoke(null, parcelFileDescriptor.getFileDescriptor(), this.f12975a, java.lang.Integer.valueOf(this.f12976b)));
                                vibrator = this.f12977c.vibrator;
                            } else {
                                android.util.Log.e("FFHapticUtils", "The system is low than 26,does not support FF!!");
                                fileInputStream.close();
                            }
                            vibrator.vibrate(a9);
                            fileInputStream.close();
                        }
                    } catch (java.lang.Exception e12) {
                        e = e12;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                    }
                } catch (java.lang.Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (java.io.IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        } catch (java.io.IOException e14) {
            e14.printStackTrace();
        }
    }
}
