package com.garena.opsysext.qrcode;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.measurement.l;
import com.garena.opsysext.IOpSysExtCallback;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.unity3d.player.UnityPlayer;
import f6.b;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class QRCodeMgr_MLKit {
    private static final int MIN_ANDROID_API_LEVEL = 23;
    private static final String TAG = "QRCodeMgr_MLKit";
    private static IDecodeAbilityCallback sCallback = null;
    private static long sOneShotDecodeTimeoutMs = 2000;
    private static f6.a sScanner;
    private static ByteBuffer sSessionARGB32;
    private static final DecodeBuffer sSessionDecodeBuffer = new DecodeBuffer();
    private static int sSessionHeight;
    private static ByteBuffer sSessionRGB;
    private static int sSessionWidth;

    private static final class DecodeBuffer {
        private int[] argbBuffer;
        private Bitmap bitmap;
        private int matHeight;
        private int matWidth;

        /* JADX INFO: Access modifiers changed from: private */
        public void ensure(int i5, int i6, int i7, boolean z5) {
            int[] iArr;
            if (z5 && ((iArr = this.argbBuffer) == null || iArr.length != i7)) {
                this.argbBuffer = new int[i7];
            }
            if (!z5) {
                this.argbBuffer = null;
            }
            Bitmap bitmap = this.bitmap;
            if (bitmap != null && this.matWidth == i5 && this.matHeight == i6) {
                return;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.bitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
            this.matWidth = i5;
            this.matHeight = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                bitmap.recycle();
                this.bitmap = null;
            }
            this.matWidth = 0;
            this.matHeight = 0;
            this.argbBuffer = null;
        }

        private DecodeBuffer() {
        }
    }

    public interface IDecodeAbilityCallback extends IOpSysExtCallback {
        void onCanDecodeResult(boolean z5);

        void onFixDecodingAbilityResult(boolean z5, String str);
    }

    private QRCodeMgr_MLKit() {
    }

    private static boolean awaitDecodeTask(CountDownLatch countDownLatch) throws InterruptedException {
        countDownLatch.await();
        return true;
    }

    public static /* synthetic */ void b(Exception exc) {
        Log.w(TAG, "installModules failed", exc);
        notifyFixDecodingAbility(false, "MODEL_INSTALL_FAILED");
    }

    public static synchronized void clearCallback() {
        synchronized (QRCodeMgr_MLKit.class) {
            sCallback = null;
        }
    }

    private static void copyRGB24ToARGB(ByteBuffer byteBuffer, int[] iArr, int i5) {
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            iArr[i6] = ((byteBuffer.get(i7) & 255) << 16) | (-16777216) | ((byteBuffer.get(i7 + 1) & 255) << 8) | (byteBuffer.get(i7 + 2) & 255);
            i6++;
            i7 += 3;
        }
    }

    public static /* synthetic */ void d(Exception exc) {
        Log.w(TAG, "areModulesAvailable failed", exc);
        notifyCanDecode(false);
    }

    public static synchronized String decode() {
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                if (Build.VERSION.SDK_INT < 23) {
                    return "";
                }
                if (isValidARGB32Buffer(sSessionARGB32, sSessionWidth, sSessionHeight)) {
                    return decodeARGB32BufferLocked(sSessionARGB32, sSessionWidth, sSessionHeight, sSessionDecodeBuffer, 0L);
                }
                if (!isValidRGB24Buffer(sSessionRGB, sSessionWidth, sSessionHeight)) {
                    return "";
                }
                return decodeRGB24BufferLocked(sSessionRGB, sSessionWidth, sSessionHeight, sSessionDecodeBuffer, 0L);
            } catch (Throwable th) {
                Log.w(TAG, "decode failed", th);
                return "";
            }
        }
    }

    private static String decodeARGB32BufferLocked(ByteBuffer byteBuffer, int i5, int i6, DecodeBuffer decodeBuffer, long j5) throws InterruptedException {
        int pixelCount = getPixelCount(i5, i6);
        if (pixelCount <= 0) {
            return "";
        }
        decodeBuffer.ensure(i5, i6, pixelCount, false);
        byteBuffer.position(0);
        decodeBuffer.bitmap.copyPixelsFromBuffer(byteBuffer);
        return processBitmap(getScannerLocked(), decodeBuffer.bitmap, j5);
    }

    private static String decodeARGBBuffer(f6.a aVar, DecodeBuffer decodeBuffer, long j5, String str) throws InterruptedException {
        decodeBuffer.bitmap.setPixels(decodeBuffer.argbBuffer, 0, decodeBuffer.matWidth, 0, 0, decodeBuffer.matWidth, decodeBuffer.matHeight);
        return processBitmap(aVar, decodeBuffer.bitmap, j5);
    }

    public static synchronized String decodeRGB24Buffer(ByteBuffer byteBuffer, int i5, int i6) {
        synchronized (QRCodeMgr_MLKit.class) {
            DecodeBuffer decodeBuffer = new DecodeBuffer();
            try {
                if (Build.VERSION.SDK_INT >= 23 && isValidRGB24Buffer(byteBuffer, i5, i6)) {
                    getScannerLocked();
                    String decodeRGB24BufferLocked = decodeRGB24BufferLocked(byteBuffer, i5, i6, decodeBuffer, sOneShotDecodeTimeoutMs);
                    decodeBuffer.release();
                    releaseScannerLocked();
                    return decodeRGB24BufferLocked;
                }
                return "";
            } catch (Throwable th) {
                try {
                    Log.w(TAG, "one-shot decode failed", th);
                    decodeBuffer.release();
                    releaseScannerLocked();
                    return "";
                } finally {
                    decodeBuffer.release();
                    releaseScannerLocked();
                }
            }
        }
    }

    private static String decodeRGB24BufferLocked(ByteBuffer byteBuffer, int i5, int i6, DecodeBuffer decodeBuffer, long j5) throws InterruptedException {
        int pixelCount = getPixelCount(i5, i6);
        if (pixelCount <= 0) {
            return "";
        }
        decodeBuffer.ensure(i5, i6, pixelCount, true);
        copyRGB24ToARGB(byteBuffer, decodeBuffer.argbBuffer, pixelCount);
        return decodeARGBBuffer(getScannerLocked(), decodeBuffer, j5, "rgb24");
    }

    public static /* synthetic */ void e(Exception exc) {
        Log.w(TAG, "areModulesAvailable after install failed", exc);
        notifyFixDecodingAbility(false, "MODEL_CHECK_FAILED");
    }

    private static Context getApplicationContext() {
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            return null;
        }
        Context applicationContext = activity.getApplicationContext();
        return applicationContext != null ? applicationContext : UnityPlayer.currentActivity;
    }

    private static synchronized IDecodeAbilityCallback getCallback() {
        IDecodeAbilityCallback iDecodeAbilityCallback;
        synchronized (QRCodeMgr_MLKit.class) {
            iDecodeAbilityCallback = sCallback;
        }
        return iDecodeAbilityCallback;
    }

    private static String getFirstRawValue(List<g6.a> list) {
        String c5;
        if (list != null && !list.isEmpty()) {
            for (g6.a aVar : list) {
                if (aVar != null && (c5 = aVar.c()) != null && c5.length() > 0) {
                    return c5;
                }
            }
        }
        return "";
    }

    private static int getPixelCount(int i5, int i6) {
        long j5 = i5 * i6;
        if (j5 <= 0 || j5 > 2147483647L) {
            return 0;
        }
        return (int) j5;
    }

    private static synchronized f6.a getScannerLocked() {
        f6.a aVar;
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                if (sScanner == null) {
                    sScanner = f6.c.a(new b.a().b(256, new int[0]).a());
                }
                aVar = sScanner;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private static boolean isValidARGB32Buffer(ByteBuffer byteBuffer, int i5, int i6) {
        int pixelCount;
        if (byteBuffer == null || i5 <= 0 || i6 <= 0 || (pixelCount = getPixelCount(i5, i6)) <= 0) {
            return false;
        }
        long j5 = pixelCount * 4;
        return j5 <= 2147483647L && byteBuffer.capacity() >= ((int) j5);
    }

    private static boolean isValidRGB24Buffer(ByteBuffer byteBuffer, int i5, int i6) {
        int pixelCount;
        if (byteBuffer == null || i5 <= 0 || i6 <= 0 || (pixelCount = getPixelCount(i5, i6)) <= 0) {
            return false;
        }
        long j5 = pixelCount * 3;
        return j5 <= 2147483647L && byteBuffer.capacity() >= ((int) j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyCanDecode(boolean z5) {
        IDecodeAbilityCallback callback = getCallback();
        if (callback == null) {
            return;
        }
        try {
            callback.onCanDecodeResult(z5);
        } catch (Throwable th) {
            Log.w(TAG, "CanDecode callback failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyFixDecodingAbility(boolean z5, String str) {
        IDecodeAbilityCallback callback = getCallback();
        if (callback == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        try {
            callback.onFixDecodingAbilityResult(z5, str);
        } catch (Throwable th) {
            Log.w(TAG, "FixDecodingAbility callback failed", th);
        }
    }

    public static synchronized boolean prepareARGB32Buffer(ByteBuffer byteBuffer, int i5, int i6) {
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                if (Build.VERSION.SDK_INT >= 23 && isValidARGB32Buffer(byteBuffer, i5, i6)) {
                    getScannerLocked();
                    stopSessionLocked();
                    sSessionDecodeBuffer.ensure(i5, i6, getPixelCount(i5, i6), false);
                    sSessionARGB32 = byteBuffer;
                    sSessionWidth = i5;
                    sSessionHeight = i6;
                    return true;
                }
                stopSessionLocked();
                return false;
            } catch (Throwable th) {
                Log.w(TAG, "prepare ARGB32 failed", th);
                stopSessionLocked();
                return false;
            }
        }
    }

    public static synchronized boolean prepareRGB24Buffer(ByteBuffer byteBuffer, int i5, int i6) {
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                if (Build.VERSION.SDK_INT >= 23 && isValidRGB24Buffer(byteBuffer, i5, i6)) {
                    getScannerLocked();
                    stopSessionLocked();
                    sSessionDecodeBuffer.ensure(i5, i6, getPixelCount(i5, i6), true);
                    sSessionRGB = byteBuffer;
                    sSessionWidth = i5;
                    sSessionHeight = i6;
                    return true;
                }
                stopSessionLocked();
                return false;
            } catch (Throwable th) {
                Log.w(TAG, "start failed", th);
                stopSessionLocked();
                return false;
            }
        }
    }

    private static String processBitmap(f6.a aVar, Bitmap bitmap, long j5) throws InterruptedException {
        j6.a a5 = j6.a.a(bitmap, 0);
        final AtomicReference atomicReference = new AtomicReference("");
        final AtomicReference atomicReference2 = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        aVar.U1(a5).addOnSuccessListener(new l(), new OnSuccessListener() { // from class: com.garena.opsysext.qrcode.e
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                atomicReference.set(QRCodeMgr_MLKit.getFirstRawValue((List) obj));
            }
        }).addOnFailureListener(new l(), new OnFailureListener() { // from class: com.garena.opsysext.qrcode.f
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                atomicReference2.set(exc);
            }
        }).addOnCompleteListener(new l(), new OnCompleteListener() { // from class: com.garena.opsysext.qrcode.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                countDownLatch.countDown();
            }
        });
        if (!(j5 > 0 ? countDownLatch.await(j5, TimeUnit.MILLISECONDS) : awaitDecodeTask(countDownLatch))) {
            Log.w(TAG, "decode timed out");
            return "";
        }
        Exception exc = (Exception) atomicReference2.get();
        if (exc != null) {
            Log.w(TAG, "decode task failed", exc);
            return "";
        }
        String str = (String) atomicReference.get();
        return str != null ? str : "";
    }

    public static void refreshCanDecode() {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null || Build.VERSION.SDK_INT < 23) {
            notifyCanDecode(false);
            return;
        }
        try {
            try {
                D3.b.a(applicationContext).a(getScannerLocked()).addOnSuccessListener(new OnSuccessListener() { // from class: com.garena.opsysext.qrcode.c
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        QRCodeMgr_MLKit.notifyCanDecode(((ModuleAvailabilityResponse) obj).I2());
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.opsysext.qrcode.d
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        QRCodeMgr_MLKit.d(exc);
                    }
                });
            } catch (Throwable th) {
                Log.w(TAG, "refreshCanDecode failed", th);
                notifyCanDecode(false);
            }
        } catch (Throwable th2) {
            Log.w(TAG, "refreshCanDecode init failed", th2);
            notifyCanDecode(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void refreshCanDecodeAfterFix(Context context) {
        try {
            D3.b.a(context).a(getScannerLocked()).addOnSuccessListener(new OnSuccessListener() { // from class: com.garena.opsysext.qrcode.a
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    QRCodeMgr_MLKit.notifyFixDecodingAbility(((ModuleAvailabilityResponse) obj).I2(), r1.I2() ? "" : "MODEL_UNAVAILABLE");
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.opsysext.qrcode.b
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    QRCodeMgr_MLKit.e(exc);
                }
            });
        } catch (Throwable th) {
            Log.w(TAG, "refreshCanDecodeAfterFix failed", th);
            notifyFixDecodingAbility(false, "MODEL_CHECK_FAILED");
        }
    }

    public static synchronized void releaseDecodeBuffer() {
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                stopSessionLocked();
                releaseScannerLocked();
            } finally {
            }
        }
    }

    private static void releaseScannerLocked() {
        f6.a aVar = sScanner;
        if (aVar != null) {
            aVar.close();
            sScanner = null;
        }
    }

    public static void requestModelDownload() {
        final Context applicationContext = getApplicationContext();
        if (applicationContext == null || Build.VERSION.SDK_INT < 23) {
            notifyFixDecodingAbility(false, "UNSUPPORTED_ANDROID_API");
            return;
        }
        try {
            try {
                D3.b.a(applicationContext).e(D3.d.d().a(getScannerLocked()).b()).addOnSuccessListener(new OnSuccessListener() { // from class: com.garena.opsysext.qrcode.h
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        QRCodeMgr_MLKit.refreshCanDecodeAfterFix(applicationContext);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.opsysext.qrcode.i
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        QRCodeMgr_MLKit.b(exc);
                    }
                });
            } catch (Throwable th) {
                Log.w(TAG, "requestModelDownload failed", th);
                notifyFixDecodingAbility(false, "REQUEST_MODEL_DOWNLOAD_FAILED");
            }
        } catch (Throwable th2) {
            Log.w(TAG, "requestModelDownload init failed", th2);
            notifyFixDecodingAbility(false, "SCANNER_INIT_FAILED");
        }
    }

    public static synchronized void setCallback(IDecodeAbilityCallback iDecodeAbilityCallback) {
        synchronized (QRCodeMgr_MLKit.class) {
            sCallback = iDecodeAbilityCallback;
        }
    }

    public static synchronized void setOneShotDecodeTimeoutMs(long j5) {
        synchronized (QRCodeMgr_MLKit.class) {
            if (j5 > 0) {
                sOneShotDecodeTimeoutMs = j5;
                return;
            }
            Log.w(TAG, "ignore invalid one-shot decode timeout: " + j5);
        }
    }

    public static synchronized void stop() {
        synchronized (QRCodeMgr_MLKit.class) {
            try {
                stopSessionLocked();
            } finally {
            }
        }
    }

    private static void stopSessionLocked() {
        sSessionRGB = null;
        sSessionARGB32 = null;
        sSessionWidth = 0;
        sSessionHeight = 0;
        sSessionDecodeBuffer.release();
    }
}
