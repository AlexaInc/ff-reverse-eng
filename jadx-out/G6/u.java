package G6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class u {

    /* renamed from: B, reason: collision with root package name */
    public static android.hardware.camera2.CameraManager f1193B;

    /* renamed from: C, reason: collision with root package name */
    public static java.lang.String[] f1194C;

    /* renamed from: D, reason: collision with root package name */
    public static final java.util.concurrent.Semaphore f1195D = new java.util.concurrent.Semaphore(1);

    /* renamed from: a, reason: collision with root package name */
    public final G6.v f1197a;

    /* renamed from: b, reason: collision with root package name */
    public android.hardware.camera2.CameraDevice f1198b;

    /* renamed from: c, reason: collision with root package name */
    public android.os.HandlerThread f1199c;

    /* renamed from: d, reason: collision with root package name */
    public android.os.Handler f1200d;

    /* renamed from: e, reason: collision with root package name */
    public android.graphics.Rect f1201e;

    /* renamed from: f, reason: collision with root package name */
    public android.graphics.Rect f1202f;

    /* renamed from: g, reason: collision with root package name */
    public int f1203g;

    /* renamed from: h, reason: collision with root package name */
    public int f1204h;

    /* renamed from: k, reason: collision with root package name */
    public int f1207k;

    /* renamed from: l, reason: collision with root package name */
    public int f1208l;

    /* renamed from: n, reason: collision with root package name */
    public android.util.Range f1210n;

    /* renamed from: p, reason: collision with root package name */
    public android.media.Image f1212p;

    /* renamed from: q, reason: collision with root package name */
    public android.hardware.camera2.CaptureRequest.Builder f1213q;

    /* renamed from: t, reason: collision with root package name */
    public int f1216t;

    /* renamed from: u, reason: collision with root package name */
    public android.graphics.SurfaceTexture f1217u;

    /* renamed from: i, reason: collision with root package name */
    public float f1205i = -1.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f1206j = -1.0f;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1209m = false;

    /* renamed from: o, reason: collision with root package name */
    public android.media.ImageReader f1211o = null;

    /* renamed from: r, reason: collision with root package name */
    public android.hardware.camera2.CameraCaptureSession f1214r = null;

    /* renamed from: s, reason: collision with root package name */
    public final java.lang.Object f1215s = new java.lang.Object();

    /* renamed from: v, reason: collision with root package name */
    public android.view.Surface f1218v = null;

    /* renamed from: A, reason: collision with root package name */
    public int f1196A = 3;

    /* renamed from: w, reason: collision with root package name */
    public G6.C0489j f1219w = new G6.C0489j(this);

    /* renamed from: x, reason: collision with root package name */
    public final G6.n f1220x = new G6.n(this);

    /* renamed from: y, reason: collision with root package name */
    public final G6.p f1221y = new G6.p(this);

    /* renamed from: z, reason: collision with root package name */
    public final G6.r f1222z = new G6.r(this);

    public u(G6.v vVar) {
        this.f1197a = null;
        this.f1197a = vVar;
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("CameraBackground");
        this.f1199c = handlerThread;
        handlerThread.start();
        this.f1200d = new android.os.Handler(this.f1199c.getLooper());
    }

    public static int a(android.content.Context context, int i9) {
        try {
            android.hardware.camera2.CameraCharacteristics cameraCharacteristics = g(context).getCameraCharacteristics(f(context)[i9]);
            float[] fArr = (float[]) cameraCharacteristics.get(android.hardware.camera2.CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            android.util.SizeF sizeF = (android.util.SizeF) cameraCharacteristics.get(android.hardware.camera2.CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            if (fArr.length > 0) {
                return (int) ((fArr[0] * 36.0f) / sizeF.getWidth());
            }
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
        }
        return 0;
    }

    public static java.lang.String[] f(android.content.Context context) {
        if (f1194C == null) {
            try {
                f1194C = g(context).getCameraIdList();
            } catch (android.hardware.camera2.CameraAccessException e9) {
                G6.w.a(6, "Camera2: CameraAccessException " + e9);
                f1194C = new java.lang.String[0];
            }
        }
        return f1194C;
    }

    public static android.hardware.camera2.CameraManager g(android.content.Context context) {
        if (f1193B == null) {
            f1193B = (android.hardware.camera2.CameraManager) context.getSystemService("camera");
        }
        return f1193B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002a, code lost:
    
        if (r3.length != 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] i(android.content.Context r3, int r4) {
        /*
            r0 = 6
            r1 = 0
            android.hardware.camera2.CameraManager r2 = g(r3)     // Catch: android.hardware.camera2.CameraAccessException -> L51
            java.lang.String[] r3 = f(r3)     // Catch: android.hardware.camera2.CameraAccessException -> L51
            r3 = r3[r4]     // Catch: android.hardware.camera2.CameraAccessException -> L51
            android.hardware.camera2.CameraCharacteristics r3 = r2.getCameraCharacteristics(r3)     // Catch: android.hardware.camera2.CameraAccessException -> L51
            android.hardware.camera2.CameraCharacteristics$Key r4 = android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
            java.lang.Object r3 = r3.get(r4)
            android.hardware.camera2.params.StreamConfigurationMap r3 = (android.hardware.camera2.params.StreamConfigurationMap) r3
            if (r3 != 0) goto L21
            java.lang.String r3 = "Camera2: configuration map is not available."
            G6.w.a(r0, r3)
        L1f:
            r3 = r1
            goto L2d
        L21:
            r4 = 35
            android.util.Size[] r3 = r3.getOutputSizes(r4)
            if (r3 == 0) goto L1f
            int r4 = r3.length
            if (r4 != 0) goto L2d
            goto L1f
        L2d:
            if (r3 == 0) goto L50
            int r4 = r3.length
            int r4 = r4 * 2
            int[] r4 = new int[r4]
            r0 = 0
        L35:
            int r1 = r3.length
            if (r0 >= r1) goto L4f
            int r1 = r0 * 2
            r2 = r3[r0]
            int r2 = r2.getWidth()
            r4[r1] = r2
            int r1 = r1 + 1
            r2 = r3[r0]
            int r2 = r2.getHeight()
            r4[r1] = r2
            int r0 = r0 + 1
            goto L35
        L4f:
            return r4
        L50:
            return r1
        L51:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "Camera2: CameraAccessException "
            r4.<init>(r2)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            G6.w.a(r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G6.u.i(android.content.Context, int):int[]");
    }

    public static int j(android.content.Context context, int i9) {
        try {
            return ((java.lang.Integer) g(context).getCameraCharacteristics(f(context)[i9]).get(android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
            return 0;
        }
    }

    public static boolean m(android.content.Context context, int i9) {
        try {
            return ((java.lang.Integer) g(context).getCameraCharacteristics(f(context)[i9]).get(android.hardware.camera2.CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0;
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
            return false;
        }
    }

    public static boolean o(android.content.Context context, int i9) {
        try {
            return ((java.lang.Integer) g(context).getCameraCharacteristics(f(context)[i9]).get(android.hardware.camera2.CameraCharacteristics.LENS_FACING)).intValue() == 0;
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
            return false;
        }
    }

    public final void b() {
        if (this.f1198b != null) {
            q();
            h();
            this.f1219w = null;
            this.f1218v = null;
            this.f1217u = null;
            android.media.Image image = this.f1212p;
            if (image != null) {
                image.close();
                this.f1212p = null;
            }
            android.media.ImageReader imageReader = this.f1211o;
            if (imageReader != null) {
                imageReader.close();
                this.f1211o = null;
            }
        }
        this.f1199c.quit();
        try {
            this.f1199c.join(4000L);
            this.f1199c = null;
            this.f1200d = null;
        } catch (java.lang.InterruptedException e9) {
            this.f1199c.interrupt();
            G6.w.a(6, "Camera2: Interrupted while waiting for the background thread to finish " + e9);
        }
    }

    public final void c(android.hardware.camera2.CameraDevice cameraDevice) {
        synchronized (this.f1215s) {
            this.f1214r = null;
        }
        cameraDevice.close();
        this.f1198b = null;
    }

    public final void d(java.lang.Object obj) {
        if (obj != "Focus") {
            if (obj == "Cancel focus") {
                synchronized (this.f1215s) {
                    try {
                        if (this.f1214r != null) {
                            n();
                        }
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        this.f1209m = false;
        synchronized (this.f1215s) {
            if (this.f1214r != null) {
                try {
                    this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    this.f1213q.setTag("Regular");
                    this.f1214r.setRepeatingRequest(this.f1213q.build(), this.f1219w, this.f1200d);
                } catch (android.hardware.camera2.CameraAccessException e9) {
                    G6.w.a(6, "Camera2: CameraAccessException " + e9);
                }
            }
        }
    }

    public final boolean e(android.content.Context context, int i9, int i10, int i11, int i12, int i13, android.view.Surface surface) {
        int i14 = i12;
        try {
            android.hardware.camera2.CameraCharacteristics cameraCharacteristics = f1193B.getCameraCharacteristics(f(context)[i9]);
            if (((java.lang.Integer) cameraCharacteristics.get(android.hardware.camera2.CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                G6.w.a(5, "Camera2: only LEGACY hardware level is supported.");
            }
            android.hardware.camera2.params.StreamConfigurationMap streamConfigurationMap = (android.hardware.camera2.params.StreamConfigurationMap) cameraCharacteristics.get(android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            android.util.Size[] sizeArr = null;
            if (streamConfigurationMap == null) {
                G6.w.a(6, "Camera2: configuration map is not available.");
            } else {
                android.util.Size[] outputSizes = streamConfigurationMap.getOutputSizes(35);
                if (outputSizes != null && outputSizes.length != 0) {
                    sizeArr = outputSizes;
                }
            }
            if (sizeArr == null || sizeArr.length == 0) {
                return false;
            }
            double d9 = i10;
            double d10 = i11;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            double d11 = Double.MAX_VALUE;
            while (i15 < sizeArr.length) {
                int width = sizeArr[i15].getWidth();
                int height = sizeArr[i15].getHeight();
                double d12 = d9;
                android.hardware.camera2.CameraCharacteristics cameraCharacteristics2 = cameraCharacteristics;
                double abs = java.lang.Math.abs(java.lang.Math.log(d10 / height)) + java.lang.Math.abs(java.lang.Math.log(d12 / width));
                if (abs < d11) {
                    i16 = height;
                    d11 = abs;
                    i17 = width;
                }
                i15++;
                d9 = d12;
                cameraCharacteristics = cameraCharacteristics2;
            }
            android.hardware.camera2.CameraCharacteristics cameraCharacteristics3 = cameraCharacteristics;
            this.f1201e = new android.graphics.Rect(0, 0, i17, i16);
            android.util.Range[] rangeArr = (android.util.Range[]) cameraCharacteristics3.get(android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            if (rangeArr == null || rangeArr.length == 0) {
                G6.w.a(6, "Camera2: target FPS ranges are not avialable.");
                return false;
            }
            int i18 = -1;
            int i19 = 0;
            double d13 = Double.MAX_VALUE;
            while (true) {
                if (i19 < rangeArr.length) {
                    int intValue = ((java.lang.Integer) rangeArr[i19].getLower()).intValue();
                    int intValue2 = ((java.lang.Integer) rangeArr[i19].getUpper()).intValue();
                    float f9 = i14;
                    if (f9 + 0.1f > intValue && f9 - 0.1f < intValue2) {
                        break;
                    }
                    if (r7 < d13) {
                        i18 = i19;
                        d13 = r7;
                    }
                    i19++;
                } else {
                    i14 = ((java.lang.Integer) (i14 > ((java.lang.Integer) rangeArr[i18].getUpper()).intValue() ? rangeArr[i18].getUpper() : rangeArr[i18].getLower())).intValue();
                }
            }
            this.f1210n = new android.util.Range(java.lang.Integer.valueOf(i14), java.lang.Integer.valueOf(i14));
            try {
                java.util.concurrent.Semaphore semaphore = f1195D;
                java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
                if (!semaphore.tryAcquire(4L, timeUnit)) {
                    G6.w.a(5, "Camera2: Timeout waiting to lock camera for opening.");
                    return false;
                }
                try {
                    f1193B.openCamera(f(context)[i9], this.f1220x, this.f1200d);
                    try {
                    } catch (java.lang.InterruptedException e9) {
                        G6.w.a(6, "Camera2: Interrupted while waiting to open camera " + e9);
                    }
                    if (!semaphore.tryAcquire(4L, timeUnit)) {
                        G6.w.a(5, "Camera2: Timeout waiting to open camera.");
                        return false;
                    }
                    semaphore.release();
                    this.f1216t = i13;
                    this.f1218v = surface;
                    int intValue3 = ((java.lang.Integer) cameraCharacteristics3.get(android.hardware.camera2.CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue();
                    this.f1204h = intValue3;
                    if (intValue3 > 0) {
                        this.f1202f = (android.graphics.Rect) cameraCharacteristics3.get(android.hardware.camera2.CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                        float width2 = this.f1201e.width() / this.f1201e.height();
                        if (width2 > r0.width() / this.f1202f.height()) {
                            this.f1207k = 0;
                            this.f1208l = (int) ((this.f1202f.height() - (this.f1202f.width() / width2)) / 2.0f);
                        } else {
                            this.f1208l = 0;
                            this.f1207k = (int) ((this.f1202f.width() - (this.f1202f.height() * width2)) / 2.0f);
                        }
                        this.f1203g = java.lang.Math.min(this.f1202f.width(), this.f1202f.height()) / 20;
                    }
                    return this.f1198b != null;
                } catch (android.hardware.camera2.CameraAccessException e10) {
                    G6.w.a(6, "Camera2: CameraAccessException " + e10);
                    f1195D.release();
                    return false;
                }
            } catch (java.lang.InterruptedException e11) {
                G6.w.a(6, "Camera2: Interrupted while trying to lock camera for opening " + e11);
                return false;
            }
        } catch (android.hardware.camera2.CameraAccessException e12) {
            G6.w.a(6, "Camera2: CameraAccessException " + e12);
            return false;
        }
    }

    public final void h() {
        try {
            java.util.concurrent.Semaphore semaphore = f1195D;
            java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
            if (!semaphore.tryAcquire(4L, timeUnit)) {
                G6.w.a(5, "Camera2: Timeout waiting to lock camera for closing.");
                return;
            }
            this.f1198b.close();
            try {
                if (!semaphore.tryAcquire(4L, timeUnit)) {
                    G6.w.a(5, "Camera2: Timeout waiting to close camera.");
                }
            } catch (java.lang.InterruptedException e9) {
                G6.w.a(6, "Camera2: Interrupted while waiting to close camera " + e9);
            }
            this.f1198b = null;
            f1195D.release();
        } catch (java.lang.InterruptedException e10) {
            G6.w.a(6, "Camera2: Interrupted while trying to lock camera for closing " + e10);
        }
    }

    public final void k() {
        synchronized (this.f1215s) {
            android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.f1214r;
            if (cameraCaptureSession != null) {
                try {
                    cameraCaptureSession.stopRepeating();
                    this.f1196A = 2;
                } catch (android.hardware.camera2.CameraAccessException e9) {
                    G6.w.a(6, "Camera2: CameraAccessException " + e9);
                }
            }
        }
    }

    public final void l() {
        try {
            android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.f1214r;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
                this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER, 2);
                this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE, 0);
                this.f1213q.setTag("Cancel focus");
                this.f1214r.capture(this.f1213q.build(), this.f1219w, this.f1200d);
            }
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
        }
    }

    public final void n() {
        try {
            if (this.f1204h != 0) {
                float f9 = this.f1205i;
                if (f9 >= 0.0f && f9 <= 1.0f) {
                    float f10 = this.f1206j;
                    if (f10 >= 0.0f && f10 <= 1.0f) {
                        this.f1209m = true;
                        int width = this.f1202f.width();
                        int i9 = (int) (((width - (r2 * 2)) * this.f1205i) + this.f1207k);
                        int height = this.f1202f.height();
                        int i10 = (int) (((1.0d - this.f1206j) * (height - (r3 * 2))) + this.f1208l);
                        int max = java.lang.Math.max(this.f1203g + 1, java.lang.Math.min(i9, (this.f1202f.width() - this.f1203g) - 1));
                        int max2 = java.lang.Math.max(this.f1203g + 1, java.lang.Math.min(i10, (this.f1202f.height() - this.f1203g) - 1));
                        android.hardware.camera2.CaptureRequest.Builder builder = this.f1213q;
                        android.hardware.camera2.CaptureRequest.Key key = android.hardware.camera2.CaptureRequest.CONTROL_AF_REGIONS;
                        int i11 = this.f1203g;
                        int i12 = i11 * 2;
                        builder.set(key, new android.hardware.camera2.params.MeteringRectangle[]{new android.hardware.camera2.params.MeteringRectangle(max - i11, max2 - i11, i12, i12, com.gamesafe.ano.AnoSdk.ACE_LOCAL_OTHERS)});
                        this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE, 1);
                        this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER, 1);
                        this.f1213q.setTag("Focus");
                        this.f1214r.capture(this.f1213q.build(), this.f1219w, this.f1200d);
                        return;
                    }
                }
            }
            this.f1213q.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE, 4);
            this.f1213q.setTag("Regular");
            android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.f1214r;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.setRepeatingRequest(this.f1213q.build(), this.f1219w, this.f1200d);
            }
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
        }
    }

    public void p() {
        int i9 = this.f1216t;
        android.view.Surface surface = this.f1218v;
        if (i9 != 0) {
            if (surface == null) {
                android.graphics.SurfaceTexture surfaceTexture = new android.graphics.SurfaceTexture(this.f1216t);
                this.f1217u = surfaceTexture;
                surfaceTexture.setDefaultBufferSize(this.f1201e.width(), this.f1201e.height());
                this.f1217u.setOnFrameAvailableListener(this.f1222z, this.f1200d);
                this.f1218v = new android.view.Surface(this.f1217u);
            }
        } else if (surface == null && this.f1211o == null) {
            android.media.ImageReader newInstance = android.media.ImageReader.newInstance(this.f1201e.width(), this.f1201e.height(), 35, 2);
            this.f1211o = newInstance;
            newInstance.setOnImageAvailableListener(this.f1221y, this.f1200d);
            this.f1212p = null;
            this.f1218v = this.f1211o.getSurface();
        }
        try {
            android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.f1214r;
            if (cameraCaptureSession == null) {
                this.f1198b.createCaptureSession(java.util.Arrays.asList(this.f1218v), new G6.l(this), this.f1200d);
            } else if (this.f1196A == 2) {
                cameraCaptureSession.setRepeatingRequest(this.f1213q.build(), this.f1219w, this.f1200d);
            }
            this.f1196A = 1;
        } catch (android.hardware.camera2.CameraAccessException e9) {
            G6.w.a(6, "Camera2: CameraAccessException " + e9);
        }
    }

    public final void q() {
        synchronized (this.f1215s) {
            android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.f1214r;
            if (cameraCaptureSession != null) {
                try {
                    cameraCaptureSession.abortCaptures();
                } catch (android.hardware.camera2.CameraAccessException e9) {
                    G6.w.a(6, "Camera2: CameraAccessException " + e9);
                }
                this.f1214r.close();
                this.f1214r = null;
                this.f1196A = 3;
            }
        }
    }
}
