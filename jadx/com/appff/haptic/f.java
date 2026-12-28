package com.appff.haptic;

import android.os.Build;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f9892a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f9893b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ FFHapticUtils f9894c;

    f(FFHapticUtils fFHapticUtils, String str, int i5) {
        this.f9894c = fFHapticUtils;
        this.f9892a = str;
        this.f9893b = i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        FileInputStream fileInputStream;
        int rTPStreamDuration;
        MemoryFile memoryFile;
        ParcelFileDescriptor parcelFileDescriptor;
        int i5;
        Class<?> cls;
        Class cls2;
        VibrationEffect a5;
        Vibrator vibrator;
        Class cls3;
        MemoryFile memoryFile2;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(this.f9892a);
                } catch (Exception e5) {
                    e = e5;
                }
                try {
                    try {
                        int available = fileInputStream.available();
                        byte[] bArr = new byte[available];
                        fileInputStream.read(bArr);
                        rTPStreamDuration = this.f9894c.getRTPStreamDuration(bArr);
                        Log.d("FFHapticUtils", "duration:" + rTPStreamDuration);
                        this.f9894c.freeSharedMemory();
                        this.f9894c.mf = new MemoryFile("run-act", available);
                        memoryFile = this.f9894c.mf;
                        memoryFile.writeBytes(bArr, 0, 0, available);
                        Log.d("FFHapticUtils", "memory file buffer length:" + available);
                        try {
                            Method declaredMethod = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                            memoryFile2 = this.f9894c.mf;
                            parcelFileDescriptor = ParcelFileDescriptor.dup((FileDescriptor) declaredMethod.invoke(memoryFile2, null));
                        } catch (Exception e6) {
                            Log.w("FFHapticUtils", "Failed to get file descriptor.");
                            e6.printStackTrace();
                            parcelFileDescriptor = null;
                        }
                        if (parcelFileDescriptor == null) {
                            Log.e("FFHapticUtils", "Failed to get file descriptor.");
                            fileInputStream.close();
                        } else {
                            try {
                                i5 = Build.VERSION.SDK_INT;
                                cls = Integer.TYPE;
                            } catch (Exception e7) {
                                e7.printStackTrace();
                                Log.w("FFHapticUtils", "The system doesn't integrate FF software");
                            }
                            if (i5 >= 29) {
                                cls3 = this.f9894c.clazzVibrationEffect;
                                a5 = com.appff.haptic.a.j.a(cls3.getMethod("createStream", ParcelFileDescriptor.class, String.class, cls).invoke(null, parcelFileDescriptor, this.f9892a, Integer.valueOf(this.f9893b)));
                                vibrator = this.f9894c.vibrator;
                            } else if (i5 >= 26) {
                                cls2 = this.f9894c.clazzVibrationEffect;
                                a5 = com.appff.haptic.a.j.a(cls2.getMethod("createStream", FileDescriptor.class, String.class, cls).invoke(null, parcelFileDescriptor.getFileDescriptor(), this.f9892a, Integer.valueOf(this.f9893b)));
                                vibrator = this.f9894c.vibrator;
                            } else {
                                Log.e("FFHapticUtils", "The system is low than 26,does not support FF!!");
                                fileInputStream.close();
                            }
                            vibrator.vibrate(a5);
                            fileInputStream.close();
                        }
                    } catch (Exception e8) {
                        e = e8;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
