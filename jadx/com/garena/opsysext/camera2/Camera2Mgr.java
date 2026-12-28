package com.garena.opsysext.camera2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.hardware.display.DisplayManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.FF.voiceengine.FFVoiceConst;
import com.garena.opsysext.camera2.Camera2Mgr;
import com.google.android.gms.tasks.Task;
import com.unity3d.player.UnityPlayer;
import f6.b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Camera2Mgr {
    public static final int ANALYSIS_OUTPUT_DIRECT_IMAGE = 2;
    public static final int ANALYSIS_OUTPUT_NATIVE_RGB24 = 1;
    public static final int ANALYSIS_OUTPUT_NONE = 0;
    private static final int IMAGE_READER_MAX_IMAGES = 3;
    private static final int MIN_ANDROID_API_LEVEL = 23;
    private static final String TAG = "QRCodeCamera2";
    private static final Object SESSIONS_LOCK = new Object();
    private static final Map<Integer, Session> SESSIONS = new HashMap();

    public interface ICameraListCallback {
        void onCameraListResult(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class Session {
        boolean acceptingAnalysisFrames;
        String activeCameraId;
        final int analysisOutput;
        volatile boolean autofocusSupported;
        volatile CameraDevice camera;
        volatile CameraCaptureSession captureSession;
        boolean decoding;
        DisplayManager.DisplayListener displayListener;
        DisplayManager displayManager;
        volatile boolean frameAvailable;
        final int handle;
        Handler handler;
        ImageReader imageReader;
        int lensFacing;
        int oesTextureId;
        volatile boolean paused;
        Size previewSize;
        Surface previewSurface;
        volatile boolean released;
        volatile CaptureRequest.Builder requestBuilder;
        String requestedCamera;
        final float requestedFps;
        final int requestedHeight;
        final int requestedWidth;
        boolean resumeWhenDecodeCompletes;
        final f6.a scanner;
        int sensorOrientation;
        SurfaceTexture surfaceTexture;
        Range<Integer> targetFpsRange;
        HandlerThread thread;
        final Object lock = new Object();
        final AtomicReference<String> decodedText = new AtomicReference<>("");
        final AtomicLong totalDecodeElapsedNanos = new AtomicLong();
        final AtomicInteger decodeSampleCount = new AtomicInteger();
        final AtomicInteger lifecycleGeneration = new AtomicInteger();
        int reopenGenerationWhenDecodeCompletes = -1;
        int continuousAfMode = 0;
        int tapAfMode = 0;
        int previewRotationDegrees = -1;
        int analysisRotationDegrees = -1;
        final float[] previewTransform = new float[16];

        Session(int i5, String str, int i6, int i7, float f5, int i8) {
            this.handle = i5;
            this.requestedCamera = str;
            this.requestedWidth = i6;
            this.requestedHeight = i7;
            this.requestedFps = f5;
            this.analysisOutput = i8;
            this.scanner = hasAnalysisOutput(2) ? f6.c.a(new b.a().b(256, new int[0]).a()) : null;
            this.previewSize = new Size(i6, i7);
        }

        public static /* synthetic */ void a(Session session, List list) {
            session.getClass();
            String firstRawValue = firstRawValue(list);
            if (session.released || firstRawValue.isEmpty()) {
                return;
            }
            session.decodedText.set(firstRawValue);
        }

        public static /* synthetic */ void b(Session session, SurfaceTexture surfaceTexture) {
            session.frameAvailable = true;
            Camera2Mgr.nativeOnFrameAvailable(session.handle);
        }

        private static String chooseCameraId(CameraManager cameraManager, String str) throws Exception {
            String str2 = null;
            for (String str3 : cameraManager.getCameraIdList()) {
                if (str != null && str.equals(str3)) {
                    return str3;
                }
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str3).get(CameraCharacteristics.LENS_FACING);
                if (str2 == null) {
                    str2 = str3;
                }
                if (num != null && num.intValue() == 1) {
                    str2 = str3;
                }
            }
            return str2;
        }

        private static int chooseContinuousAfMode(int[] iArr) {
            if (containsMode(iArr, 4)) {
                return 4;
            }
            return containsMode(iArr, 3) ? 3 : 1;
        }

        private static Range<Integer> chooseFpsRange(Range<Integer>[] rangeArr, float f5) {
            Range<Integer> range = null;
            if (rangeArr != null && rangeArr.length != 0 && f5 > 0.0f) {
                int round = Math.round(f5);
                long j5 = Long.MAX_VALUE;
                for (Range<Integer> range2 : rangeArr) {
                    if (range2 != null) {
                        long abs = (r8 - r7) | ((round < range2.getLower().intValue() ? r7 - round : round > range2.getUpper().intValue() ? round - r8 : 0) << 32) | (Math.abs(r8 - round) << 16);
                        if (range == null || abs < j5) {
                            range = range2;
                            j5 = abs;
                        }
                    }
                }
            }
            return range;
        }

        private static Size chooseSize(Size[] sizeArr, int i5, int i6) {
            if (sizeArr == null || sizeArr.length == 0) {
                return new Size(i5, i6);
            }
            Size size = sizeArr[0];
            long j5 = Long.MAX_VALUE;
            for (Size size2 : sizeArr) {
                long abs = Math.abs(size2.getWidth() - i5) + Math.abs(size2.getHeight() - i6);
                if (abs < j5) {
                    size = size2;
                    j5 = abs;
                }
            }
            return size;
        }

        private static int chooseTapAfMode(int[] iArr, int i5) {
            if (containsMode(iArr, 1)) {
                return 1;
            }
            return i5;
        }

        private static boolean containsMode(int[] iArr, int i5) {
            if (iArr == null) {
                return false;
            }
            for (int i6 : iArr) {
                if (i6 == i5) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void f(Session session, long j5, Image image, Task task) {
            session.totalDecodeElapsedNanos.addAndGet(System.nanoTime() - j5);
            session.decodeSampleCount.incrementAndGet();
            try {
                image.close();
            } catch (Throwable unused) {
            }
            session.onDecodeCompleted();
        }

        private static String firstRawValue(List<g6.a> list) {
            if (list == null) {
                return "";
            }
            for (g6.a aVar : list) {
                if (aVar != null && aVar.c() != null && !aVar.c().isEmpty()) {
                    return aVar.c();
                }
            }
            return "";
        }

        private boolean hasAnalysisOutput(int i5) {
            return (i5 & this.analysisOutput) != 0;
        }

        public static /* synthetic */ void i(Session session, int i5) {
            synchronized (session.lock) {
                try {
                    if (!session.released && session.paused && session.lifecycleGeneration.get() == i5) {
                        session.closeCameraLocked();
                        session.closeImageReaderWhenSafeLocked();
                        session.frameAvailable = false;
                    }
                } finally {
                }
            }
        }

        boolean canSetAutoFocusPoint() {
            return (this.released || !this.autofocusSupported || this.captureSession == null || this.requestBuilder == null || this.handler == null) ? false : true;
        }

        void closeCameraLocked() {
            if (this.captureSession != null) {
                try {
                    this.captureSession.close();
                } catch (Throwable unused) {
                }
                this.captureSession = null;
            }
            if (this.camera != null) {
                try {
                    this.camera.close();
                } catch (Throwable unused2) {
                }
                this.camera = null;
            }
            this.requestBuilder = null;
        }

        void closeImageReaderLocked() {
            ImageReader imageReader = this.imageReader;
            if (imageReader != null) {
                try {
                    imageReader.close();
                } catch (Throwable unused) {
                }
                this.imageReader = null;
            }
        }

        boolean closeImageReaderWhenSafeLocked() {
            if (this.imageReader == null) {
                return true;
            }
            if (this.decoding) {
                return false;
            }
            closeImageReaderLocked();
            return true;
        }

        void createCaptureSession(final int i5) {
            try {
                if (isActiveForGeneration(i5) && this.camera != null && this.previewSurface != null && this.imageReader != null) {
                    this.requestBuilder = this.camera.createCaptureRequest(1);
                    this.requestBuilder.addTarget(this.previewSurface);
                    this.requestBuilder.addTarget(this.imageReader.getSurface());
                    if (this.targetFpsRange != null) {
                        this.requestBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.targetFpsRange);
                        Log.i(Camera2Mgr.TAG, "Camera2 target FPS: handle=" + this.handle + ", requested=" + this.requestedFps + ", selected=" + this.targetFpsRange);
                    }
                    if (this.autofocusSupported) {
                        this.requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.continuousAfMode));
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.previewSurface);
                    arrayList.add(this.imageReader.getSurface());
                    this.camera.createCaptureSession(arrayList, new CameraCaptureSession.StateCallback() { // from class: com.garena.opsysext.camera2.Camera2Mgr.Session.2
                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                            cameraCaptureSession.close();
                            Camera2Mgr.invalidateSession(Session.this, "SESSION_CONFIGURE_FAILED", i5);
                        }

                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                            try {
                                if (!Session.this.isActiveForGeneration(i5)) {
                                    cameraCaptureSession.close();
                                } else {
                                    Session.this.captureSession = cameraCaptureSession;
                                    Session.this.captureSession.setRepeatingRequest(Session.this.requestBuilder.build(), null, Session.this.handler);
                                }
                            } catch (Throwable th) {
                                Log.e(Camera2Mgr.TAG, "Camera2 repeating request failed", th);
                                Camera2Mgr.invalidateSession(Session.this, "REPEATING_REQUEST_EXCEPTION", i5);
                            }
                        }
                    }, this.handler);
                }
            } catch (Throwable th) {
                Log.e(Camera2Mgr.TAG, "Camera2 session creation failed", th);
                Camera2Mgr.invalidateSession(this, "SESSION_CREATE_EXCEPTION", i5);
            }
        }

        boolean createPreviewSurfaceLocked(int i5, int i6) {
            if (this.oesTextureId == 0) {
                return false;
            }
            releasePreviewSurfaceTextureLocked();
            try {
                SurfaceTexture surfaceTexture = new SurfaceTexture(this.oesTextureId);
                this.surfaceTexture = surfaceTexture;
                surfaceTexture.setDefaultBufferSize(Math.max(1, i5), Math.max(1, i6));
                this.surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.garena.opsysext.camera2.d
                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                        Camera2Mgr.Session.b(Camera2Mgr.Session.this, surfaceTexture2);
                    }
                });
                this.previewSurface = new Surface(this.surfaceTexture);
                return true;
            } catch (Throwable th) {
                Log.e(Camera2Mgr.TAG, "Camera2 preview SurfaceTexture creation failed", th);
                releasePreviewSurfaceTextureLocked();
                return false;
            }
        }

        boolean ensurePreviewSurfaceLocked(int i5, int i6) {
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture == null) {
                return false;
            }
            try {
                surfaceTexture.setDefaultBufferSize(Math.max(1, i5), Math.max(1, i6));
                if (this.previewSurface == null) {
                    this.previewSurface = new Surface(this.surfaceTexture);
                }
                return true;
            } catch (Throwable th) {
                Log.w(Camera2Mgr.TAG, "Camera2 preview SurfaceTexture update failed", th);
                Surface surface = this.previewSurface;
                if (surface != null) {
                    try {
                        surface.release();
                    } catch (Throwable unused) {
                    }
                    this.previewSurface = null;
                }
                return false;
            }
        }

        void finishDecodeCompletionOnCameraThread() {
            Handler handler;
            synchronized (this.lock) {
                try {
                    if (this.decoding) {
                        return;
                    }
                    if (this.paused || this.released || this.resumeWhenDecodeCompletes || this.reopenGenerationWhenDecodeCompletes >= 0) {
                        closeImageReaderLocked();
                    }
                    if (this.released) {
                        finishReleaseLocked();
                        return;
                    }
                    boolean z5 = false;
                    final int i5 = -1;
                    if (this.reopenGenerationWhenDecodeCompletes == this.lifecycleGeneration.get()) {
                        int i6 = this.reopenGenerationWhenDecodeCompletes;
                        this.reopenGenerationWhenDecodeCompletes = -1;
                        i5 = i6;
                    } else {
                        this.reopenGenerationWhenDecodeCompletes = -1;
                        if (!this.resumeWhenDecodeCompletes) {
                            return;
                        }
                        this.resumeWhenDecodeCompletes = false;
                        z5 = true;
                    }
                    if (i5 >= 0 && (handler = this.handler) != null) {
                        handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                Camera2Mgr.Session.this.openCamera(i5);
                            }
                        });
                    }
                    if (z5) {
                        Camera2Mgr.nativeRequestPreviewTextureReload(this.handle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void finishReleaseLocked() {
            closeImageReaderLocked();
            HandlerThread handlerThread = this.thread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.thread = null;
                this.handler = null;
            }
            f6.a aVar = this.scanner;
            if (aVar != null) {
                try {
                    aVar.close();
                } catch (Throwable unused) {
                }
            }
        }

        double getAverageDecodeElapsedMs() {
            int i5 = this.decodeSampleCount.get();
            if (i5 > 0) {
                return (this.totalDecodeElapsedNanos.get() / 1000000.0d) / i5;
            }
            return 0.0d;
        }

        int getDisplayRotationDegrees() {
            Context applicationContext = Camera2Mgr.getApplicationContext();
            WindowManager windowManager = applicationContext != null ? (WindowManager) applicationContext.getSystemService("window") : null;
            Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
            if (defaultDisplay == null) {
                return 0;
            }
            int rotation = defaultDisplay.getRotation();
            if (rotation == 1) {
                return 90;
            }
            if (rotation != 2) {
                return rotation != 3 ? 0 : 270;
            }
            return 180;
        }

        boolean isActiveForGeneration(int i5) {
            return (this.released || this.paused || this.lifecycleGeneration.get() != i5) ? false : true;
        }

        float[] mapPreviewPointToSensor(float f5, float f6) {
            float max = Math.max(0.0f, Math.min(1.0f, f5));
            float max2 = Math.max(0.0f, Math.min(1.0f, f6));
            int i5 = this.previewRotationDegrees;
            return i5 != 90 ? i5 != 180 ? i5 != 270 ? new float[]{max, max2} : new float[]{max2, 1.0f - max} : new float[]{1.0f - max, 1.0f - max2} : new float[]{1.0f - max2, max};
        }

        void onDecodeCompleted() {
            Handler handler;
            synchronized (this.lock) {
                this.decoding = false;
                handler = this.handler;
            }
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2Mgr.Session.this.finishDecodeCompletionOnCameraThread();
                    }
                });
            } else {
                finishDecodeCompletionOnCameraThread();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00d1 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00b6 -> B:57:0x00a4). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void onImageAvailable(android.media.ImageReader r20) {
            /*
                Method dump skipped, instructions count: 215
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.camera2.Camera2Mgr.Session.onImageAvailable(android.media.ImageReader):void");
        }

        void onNativeTextureCreated(int i5) {
            synchronized (this.lock) {
                try {
                    if (this.released) {
                        return;
                    }
                    boolean z5 = this.thread == null;
                    if (z5) {
                        start(i5);
                    } else {
                        recreatePreviewSurfaceTexture(i5);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @SuppressLint({"MissingPermission"})
        void openCamera() {
            openCamera(this.lifecycleGeneration.get());
        }

        void pause() {
            synchronized (this.lock) {
                try {
                    if (this.released) {
                        return;
                    }
                    this.paused = true;
                    this.acceptingAnalysisFrames = false;
                    final int incrementAndGet = this.lifecycleGeneration.incrementAndGet();
                    this.reopenGenerationWhenDecodeCompletes = -1;
                    Handler handler = this.handler;
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                Camera2Mgr.Session.i(Camera2Mgr.Session.this, incrementAndGet);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void recreatePreviewSurfaceTexture(int i5) {
            Handler handler;
            synchronized (this.lock) {
                try {
                    if (!this.released && !this.paused && i5 != 0) {
                        this.acceptingAnalysisFrames = false;
                        if (this.decoding) {
                            closeCameraLocked();
                            closeImageReaderWhenSafeLocked();
                            this.resumeWhenDecodeCompletes = true;
                            return;
                        }
                        final int i6 = this.lifecycleGeneration.get();
                        this.oesTextureId = i5;
                        closeCameraLocked();
                        closeImageReaderWhenSafeLocked();
                        String str = null;
                        if (createPreviewSurfaceLocked(this.previewSize.getWidth(), this.previewSize.getHeight())) {
                            this.frameAvailable = false;
                            handler = this.handler;
                        } else {
                            str = "RECREATE_PREVIEW_TEXTURE_FAILED";
                            handler = null;
                        }
                        if (str != null) {
                            Camera2Mgr.invalidateSession(this, str, i6);
                        } else if (handler != null) {
                            handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Camera2Mgr.Session.this.openCamera(i6);
                                }
                            });
                        }
                    }
                } finally {
                }
            }
        }

        void registerDisplayRotationListener() {
            Context applicationContext = Camera2Mgr.getApplicationContext();
            if (applicationContext == null || this.handler == null) {
                return;
            }
            if (this.displayListener == null) {
                this.displayManager = (DisplayManager) applicationContext.getSystemService("display");
                DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.garena.opsysext.camera2.Camera2Mgr.Session.3
                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public void onDisplayAdded(int i5) {
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public void onDisplayChanged(int i5) {
                        if (i5 == 0) {
                            Session.this.updatePreviewRotation();
                        }
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public void onDisplayRemoved(int i5) {
                    }
                };
                this.displayListener = displayListener;
                DisplayManager displayManager = this.displayManager;
                if (displayManager != null) {
                    displayManager.registerDisplayListener(displayListener, this.handler);
                }
            }
            updatePreviewRotation();
        }

        void release() {
            synchronized (this.lock) {
                releaseLocked();
            }
        }

        void releaseLocked() {
            DisplayManager.DisplayListener displayListener;
            if (this.released) {
                return;
            }
            this.released = true;
            this.acceptingAnalysisFrames = false;
            this.frameAvailable = false;
            DisplayManager displayManager = this.displayManager;
            if (displayManager != null && (displayListener = this.displayListener) != null) {
                displayManager.unregisterDisplayListener(displayListener);
            }
            this.displayManager = null;
            this.displayListener = null;
            closeCameraLocked();
            releasePreviewSurfaceTextureLocked();
            this.decodedText.set("");
            if (closeImageReaderWhenSafeLocked()) {
                finishReleaseLocked();
            }
        }

        void releasePreviewSurfaceTextureLocked() {
            Surface surface = this.previewSurface;
            if (surface != null) {
                try {
                    surface.release();
                } catch (Throwable unused) {
                }
                this.previewSurface = null;
            }
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture != null) {
                try {
                    surfaceTexture.setOnFrameAvailableListener(null);
                } catch (Throwable unused2) {
                }
                try {
                    this.surfaceTexture.release();
                } catch (Throwable unused3) {
                }
                this.surfaceTexture = null;
            }
        }

        void resume() {
            synchronized (this.lock) {
                try {
                    if (this.released) {
                        return;
                    }
                    this.paused = false;
                    this.acceptingAnalysisFrames = false;
                    this.frameAvailable = false;
                    closeCameraLocked();
                    if (closeImageReaderWhenSafeLocked()) {
                        Camera2Mgr.nativeRequestPreviewTextureReload(this.handle);
                    } else {
                        this.resumeWhenDecodeCompletes = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void setAutoFocusPoint(final float f5, final float f6) {
            Handler handler;
            if (canSetAutoFocusPoint() && (handler = this.handler) != null) {
                handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2Mgr.Session.this.setAutoFocusPointOnCameraThread(f5, f6);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void setAutoFocusPointOnCameraThread(float f5, float f6) {
            if (canSetAutoFocusPoint()) {
                try {
                    Context applicationContext = Camera2Mgr.getApplicationContext();
                    CameraManager cameraManager = applicationContext != null ? (CameraManager) applicationContext.getSystemService("camera") : null;
                    CameraCharacteristics cameraCharacteristics = cameraManager != null ? cameraManager.getCameraCharacteristics(this.activeCameraId) : null;
                    Rect rect = cameraCharacteristics != null ? (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE) : null;
                    if (rect == null) {
                        return;
                    }
                    int max = Math.max(1, Math.min(rect.width(), rect.height()) / 12);
                    float[] mapPreviewPointToSensor = mapPreviewPointToSensor(f5, f6);
                    int round = rect.left + Math.round(mapPreviewPointToSensor[0] * rect.width());
                    int round2 = rect.top + Math.round(mapPreviewPointToSensor[1] * rect.height());
                    this.requestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(new Rect(Math.max(rect.left, round - max), Math.max(rect.top, round2 - max), Math.min(rect.right, round + max), Math.min(rect.bottom, round2 + max)), FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)});
                    CaptureRequest.Builder builder = this.requestBuilder;
                    CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                    builder.set(key, Integer.valueOf(this.tapAfMode));
                    CaptureRequest.Builder builder2 = this.requestBuilder;
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_TRIGGER;
                    builder2.set(key2, 1);
                    this.captureSession.capture(this.requestBuilder.build(), null, this.handler);
                    this.requestBuilder.set(key2, 0);
                    this.requestBuilder.set(key, Integer.valueOf(this.continuousAfMode));
                    this.captureSession.setRepeatingRequest(this.requestBuilder.build(), null, this.handler);
                } catch (Throwable th) {
                    Log.w(Camera2Mgr.TAG, "Camera2 autofocus failed", th);
                }
            }
        }

        void start(int i5) {
            String str;
            synchronized (this.lock) {
                if (!this.released && this.surfaceTexture == null) {
                    if (i5 == 0) {
                        str = "START_INVALID_OES_TEXTURE";
                    } else {
                        try {
                            this.oesTextureId = i5;
                            if (!createPreviewSurfaceLocked(this.requestedWidth, this.requestedHeight)) {
                                throw new IllegalStateException("Camera preview SurfaceTexture is unavailable");
                            }
                            HandlerThread handlerThread = new HandlerThread("QRCodeCamera2-" + this.handle);
                            this.thread = handlerThread;
                            handlerThread.start();
                            Handler handler = new Handler(this.thread.getLooper());
                            this.handler = handler;
                            handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.m
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Camera2Mgr.Session.this.openCamera();
                                }
                            });
                            str = null;
                        } catch (Throwable th) {
                            Log.e(Camera2Mgr.TAG, "Camera2 start failed", th);
                            releaseLocked();
                            str = "START_EXCEPTION";
                        }
                    }
                    if (str != null) {
                        Camera2Mgr.invalidateSession(this, str);
                    }
                }
            }
        }

        void switchCamera(String str) {
            synchronized (this.lock) {
                try {
                    if (!this.released && !this.paused && (str == null || !str.equals(this.requestedCamera))) {
                        this.requestedCamera = str;
                        final int incrementAndGet = this.lifecycleGeneration.incrementAndGet();
                        this.acceptingAnalysisFrames = false;
                        this.resumeWhenDecodeCompletes = false;
                        closeCameraLocked();
                        if (!closeImageReaderWhenSafeLocked()) {
                            this.reopenGenerationWhenDecodeCompletes = incrementAndGet;
                            return;
                        }
                        Handler handler = this.handler;
                        if (handler != null) {
                            handler.post(new Runnable() { // from class: com.garena.opsysext.camera2.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Camera2Mgr.Session.this.openCamera(incrementAndGet);
                                }
                            });
                        }
                    }
                } finally {
                }
            }
        }

        void updatePreviewRotation() {
            int displayRotationDegrees = getDisplayRotationDegrees();
            int i5 = this.lensFacing == 0 ? (this.sensorOrientation + displayRotationDegrees) % 360 : ((this.sensorOrientation - displayRotationDegrees) + 360) % 360;
            if (displayRotationDegrees == this.previewRotationDegrees && i5 == this.analysisRotationDegrees) {
                return;
            }
            this.previewRotationDegrees = displayRotationDegrees;
            this.analysisRotationDegrees = i5;
            Log.i(Camera2Mgr.TAG, "Camera2 output rotation: handle=" + this.handle + ", cameraId=" + this.activeCameraId + ", facing=" + Camera2Mgr.getFacingName(Integer.valueOf(this.lensFacing)) + ", sensor=" + this.sensorOrientation + ", display=" + displayRotationDegrees + ", previewRotation=" + this.previewRotationDegrees + ", analysisRotation=" + this.analysisRotationDegrees);
            Camera2Mgr.nativeOnPreviewRotationChanged(this.handle, this.previewRotationDegrees);
            Camera2Mgr.nativeOnAnalysisRotationChanged(this.handle, this.analysisRotationDegrees);
        }

        boolean updatePreviewTexture() {
            synchronized (this.lock) {
                try {
                    if (this.released || this.paused || !this.frameAvailable || this.surfaceTexture == null) {
                        return false;
                    }
                    try {
                        this.frameAvailable = false;
                        this.surfaceTexture.updateTexImage();
                        this.surfaceTexture.getTransformMatrix(this.previewTransform);
                        return true;
                    } catch (Throwable th) {
                        Log.w(Camera2Mgr.TAG, "updatePreviewTexture failed", th);
                        return false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"MissingPermission"})
        public void openCamera(final int i5) {
            if (isActiveForGeneration(i5)) {
                try {
                    Context applicationContext = Camera2Mgr.getApplicationContext();
                    if (applicationContext == null) {
                        throw new IllegalStateException("Unity activity is unavailable");
                    }
                    CameraManager cameraManager = (CameraManager) applicationContext.getSystemService("camera");
                    String chooseCameraId = chooseCameraId(cameraManager, this.requestedCamera);
                    this.activeCameraId = chooseCameraId;
                    if (chooseCameraId == null) {
                        throw new IllegalStateException("No usable camera");
                    }
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(chooseCameraId);
                    StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                    if (streamConfigurationMap == null) {
                        throw new IllegalStateException("Camera has no stream configuration map");
                    }
                    this.previewSize = chooseSize(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), this.requestedWidth, this.requestedHeight);
                    Size chooseSize = chooseSize(streamConfigurationMap.getOutputSizes(35), this.previewSize.getWidth(), this.previewSize.getHeight());
                    this.targetFpsRange = chooseFpsRange((Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), this.requestedFps);
                    this.autofocusSupported = Camera2Mgr.hasAutofocus(cameraCharacteristics);
                    CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
                    this.continuousAfMode = chooseContinuousAfMode((int[]) cameraCharacteristics.get(key));
                    this.tapAfMode = chooseTapAfMode((int[]) cameraCharacteristics.get(key), this.continuousAfMode);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                    Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    this.sensorOrientation = num != null ? num.intValue() : 0;
                    this.lensFacing = num2 != null ? num2.intValue() : 1;
                    registerDisplayRotationListener();
                    synchronized (this.lock) {
                        try {
                            if (isActiveForGeneration(i5)) {
                                if (!ensurePreviewSurfaceLocked(this.previewSize.getWidth(), this.previewSize.getHeight())) {
                                    throw new IllegalStateException("Camera preview SurfaceTexture is unavailable");
                                }
                                ImageReader newInstance = ImageReader.newInstance(chooseSize.getWidth(), chooseSize.getHeight(), 35, 3);
                                this.imageReader = newInstance;
                                newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.garena.opsysext.camera2.b
                                    @Override // android.media.ImageReader.OnImageAvailableListener
                                    public final void onImageAvailable(ImageReader imageReader) {
                                        Camera2Mgr.Session.this.onImageAvailable(imageReader);
                                    }
                                }, this.handler);
                                this.acceptingAnalysisFrames = true;
                                cameraManager.openCamera(this.activeCameraId, new CameraDevice.StateCallback() { // from class: com.garena.opsysext.camera2.Camera2Mgr.Session.1
                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onDisconnected(CameraDevice cameraDevice) {
                                        cameraDevice.close();
                                        Camera2Mgr.invalidateSession(Session.this, "CAMERA_DISCONNECTED", i5);
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onError(CameraDevice cameraDevice, int i6) {
                                        cameraDevice.close();
                                        Camera2Mgr.invalidateSession(Session.this, "CAMERA_OPEN_ERROR_" + i6, i5);
                                    }

                                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                                    public void onOpened(CameraDevice cameraDevice) {
                                        if (!Session.this.isActiveForGeneration(i5)) {
                                            cameraDevice.close();
                                        } else {
                                            Session.this.camera = cameraDevice;
                                            Session.this.createCaptureSession(i5);
                                        }
                                    }
                                }, this.handler);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    Log.e(Camera2Mgr.TAG, "Camera2 open failed", th);
                    Camera2Mgr.invalidateSession(this, "CAMERA_OPEN_EXCEPTION", i5);
                }
            }
        }
    }

    static {
        try {
            System.loadLibrary("OpSysExtCamera2");
        } catch (Throwable th) {
            Log.e(TAG, "Camera2Mgr native library load failed", th);
        }
    }

    private Camera2Mgr() {
    }

    public static /* synthetic */ void a(ICameraListCallback iCameraListCallback, HandlerThread handlerThread) {
        String createCameraListError;
        try {
            createCameraListError = listCamerasJson();
        } catch (Throwable th) {
            Log.w(TAG, "Camera2 enumeration failed", th);
            createCameraListError = createCameraListError("CAMERA_LIST_FAILED", th);
        }
        try {
            iCameraListCallback.onCameraListResult(createCameraListError);
        } finally {
            try {
            } finally {
            }
        }
    }

    public static boolean canSetAutoFocusPoint(int i5) {
        Session session = getSession(i5);
        return session != null && session.canSetAutoFocusPoint();
    }

    public static void configure(int i5, String str, int i6, int i7, float f5) {
        configure(i5, str, i6, i7, f5, 2);
    }

    public static String consumeDecodedText(int i5) {
        Session session = getSession(i5);
        return session != null ? session.decodedText.getAndSet("") : "";
    }

    private static JSONObject createCameraInfo(String str, CameraCharacteristics cameraCharacteristics) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("id", str);
        jSONObject.put("facing", getFacingName((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)));
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
        jSONObject.put("sensorOrientation", num != null ? num.intValue() : 0);
        jSONObject.put("hasAutofocus", hasAutofocus(cameraCharacteristics));
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("left", rect.left);
            jSONObject2.put("top", rect.top);
            jSONObject2.put("width", rect.width());
            jSONObject2.put("height", rect.height());
            jSONObject.put("activeArray", jSONObject2);
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        jSONObject.put("previewSizes", sizesToJson(streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : null));
        jSONObject.put("yuvSizes", sizesToJson(streamConfigurationMap != null ? streamConfigurationMap.getOutputSizes(35) : null));
        jSONObject.put("fpsRanges", fpsRangesToJson((Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)));
        return jSONObject;
    }

    private static String createCameraListError(String str, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("error", str);
            if (th != null && th.getMessage() != null) {
                jSONObject.put("message", th.getMessage());
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "{\"success\":false,\"error\":\"CAMERA_LIST_SERIALIZATION_FAILED\"}";
        }
    }

    private static JSONArray fpsRangesToJson(Range<Integer>[] rangeArr) throws Exception {
        JSONArray jSONArray = new JSONArray();
        if (rangeArr != null) {
            for (Range<Integer> range : rangeArr) {
                if (range != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("min", range.getLower());
                    jSONObject.put("max", range.getUpper());
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Context getApplicationContext() {
        Activity activity = UnityPlayer.currentActivity;
        if (activity == null) {
            return null;
        }
        Context applicationContext = activity.getApplicationContext();
        return applicationContext != null ? applicationContext : UnityPlayer.currentActivity;
    }

    public static double getAverageDecodeElapsedMs(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            return session.getAverageDecodeElapsedMs();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFacingName(Integer num) {
        return num == null ? "unknown" : num.intValue() == 0 ? "front" : num.intValue() == 1 ? "back" : num.intValue() == 2 ? "external" : "unknown";
    }

    public static int getPreviewHeight(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            return session.previewSize.getHeight();
        }
        return 0;
    }

    public static float[] getPreviewTransform(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            return session.previewTransform;
        }
        return null;
    }

    public static int getPreviewWidth(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            return session.previewSize.getWidth();
        }
        return 0;
    }

    private static Session getSession(int i5) {
        Session session;
        synchronized (SESSIONS_LOCK) {
            session = SESSIONS.get(Integer.valueOf(i5));
        }
        return session;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasAutofocus(CameraCharacteristics cameraCharacteristics) {
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (num != null && num.intValue() > 0 && iArr != null) {
            for (int i5 : iArr) {
                if (i5 == 1 || i5 == 4 || i5 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void invalidateSession(Session session, String str) {
        if (session == null) {
            return;
        }
        synchronized (SESSIONS_LOCK) {
            try {
                Map<Integer, Session> map = SESSIONS;
                if (map.get(Integer.valueOf(session.handle)) != session) {
                    return;
                }
                map.remove(Integer.valueOf(session.handle));
                Log.e(TAG, "Camera2 session invalidated: handle=" + session.handle + ", cameraId=" + session.activeCameraId + ", reason=" + str);
                nativeOnSessionInvalidated(session.handle);
                session.release();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void listCamerasAsync(final ICameraListCallback iCameraListCallback) {
        if (iCameraListCallback == null) {
            return;
        }
        final HandlerThread handlerThread = new HandlerThread("QRCodeCamera2List");
        try {
            handlerThread.start();
            new Handler(handlerThread.getLooper()).post(new Runnable() { // from class: com.garena.opsysext.camera2.a
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2Mgr.a(Camera2Mgr.ICameraListCallback.this, handlerThread);
                }
            });
        } catch (Throwable th) {
            try {
                handlerThread.quitSafely();
            } catch (Throwable unused) {
            }
            try {
                iCameraListCallback.onCameraListResult(createCameraListError("CAMERA_LIST_THREAD_FAILED", th));
            } catch (Throwable th2) {
                Log.w(TAG, "Camera2 enumeration failure callback failed", th2);
            }
        }
    }

    private static String listCamerasJson() {
        if (Build.VERSION.SDK_INT < 23) {
            return createCameraListError("UNSUPPORTED_API", null);
        }
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            return createCameraListError("UNITY_ACTIVITY_UNAVAILABLE", null);
        }
        try {
            CameraManager cameraManager = (CameraManager) applicationContext.getSystemService("camera");
            if (cameraManager == null) {
                return createCameraListError("CAMERA_SERVICE_UNAVAILABLE", null);
            }
            JSONArray jSONArray = new JSONArray();
            for (String str : cameraManager.getCameraIdList()) {
                jSONArray.put(createCameraInfo(str, cameraManager.getCameraCharacteristics(str)));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("cameras", jSONArray);
            return jSONObject.toString();
        } catch (Throwable th) {
            return createCameraListError("CAMERA_LIST_FAILED", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnAnalysisRotationChanged(int i5, int i6);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeOnFrameAvailable(int i5);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnPreviewRotationChanged(int i5, int i6);

    private static native void nativeOnSessionInvalidated(int i5);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnYuvFrame(int i5, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i6, int i7, int i8, int i9, int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRequestPreviewTextureReload(int i5);

    public static void onNativeTextureCreated(int i5, int i6) {
        Session session = getSession(i5);
        if (session != null) {
            session.onNativeTextureCreated(i6);
        }
    }

    public static void pause(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            session.pause();
        }
    }

    public static void resume(int i5) {
        Session session = getSession(i5);
        if (session != null) {
            session.resume();
        }
    }

    public static void setAutoFocusPoint(int i5, float f5, float f6) {
        Session session = getSession(i5);
        if (session != null) {
            session.setAutoFocusPoint(f5, f6);
        }
    }

    private static JSONArray sizesToJson(Size[] sizeArr) throws Exception {
        JSONArray jSONArray = new JSONArray();
        if (sizeArr != null) {
            for (Size size : sizeArr) {
                if (size != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("width", size.getWidth());
                    jSONObject.put("height", size.getHeight());
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    public static void stop(int i5) {
        Session remove;
        synchronized (SESSIONS_LOCK) {
            remove = SESSIONS.remove(Integer.valueOf(i5));
        }
        if (remove != null) {
            remove.release();
        }
    }

    public static void switchCamera(int i5, String str) {
        Session session = getSession(i5);
        if (session != null) {
            session.switchCamera(str);
        }
    }

    public static boolean updatePreviewTexture(int i5) {
        Session session = getSession(i5);
        return session != null && session.updatePreviewTexture();
    }

    public static void configure(int i5, String str, int i6, int i7, float f5, int i8) {
        if (i5 == 0 || Build.VERSION.SDK_INT < 23) {
            return;
        }
        synchronized (SESSIONS_LOCK) {
            try {
                Map<Integer, Session> map = SESSIONS;
                Session remove = map.remove(Integer.valueOf(i5));
                if (remove != null) {
                    remove.release();
                }
                map.put(Integer.valueOf(i5), new Session(i5, str, Math.max(1, i6), Math.max(1, i7), f5, i8));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void invalidateSession(Session session, String str, int i5) {
        if (session == null || !session.isActiveForGeneration(i5)) {
            return;
        }
        synchronized (SESSIONS_LOCK) {
            Map<Integer, Session> map = SESSIONS;
            if (map.get(Integer.valueOf(session.handle)) == session && session.isActiveForGeneration(i5)) {
                map.remove(Integer.valueOf(session.handle));
                Log.e(TAG, "Camera2 session invalidated: handle=" + session.handle + ", cameraId=" + session.activeCameraId + ", reason=" + str);
                nativeOnSessionInvalidated(session.handle);
                session.release();
            }
        }
    }
}
