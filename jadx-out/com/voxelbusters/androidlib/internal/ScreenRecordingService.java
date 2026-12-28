package com.voxelbusters.androidlib.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ScreenRecordingService extends android.app.Service {

    /* renamed from: X, reason: collision with root package name */
    private android.app.Application.ActivityLifecycleCallbacks f23244X;

    /* renamed from: Y, reason: collision with root package name */
    private java.lang.Runnable f23245Y;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f23246Z;

    /* renamed from: e, reason: collision with root package name */
    private android.hardware.display.VirtualDisplay f23251e;

    /* renamed from: f, reason: collision with root package name */
    private android.media.MediaRecorder f23252f;

    /* renamed from: g, reason: collision with root package name */
    private android.media.projection.MediaProjection f23253g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.String f23254h;

    /* renamed from: i, reason: collision with root package name */
    private n7.e f23255i;

    /* renamed from: j, reason: collision with root package name */
    private n7.k f23256j;

    /* renamed from: k, reason: collision with root package name */
    private n7.i f23257k;

    /* renamed from: l, reason: collision with root package name */
    private java.lang.String f23258l;

    /* renamed from: v, reason: collision with root package name */
    private com.voxelbusters.androidlib.internal.ScreenRecordingService.h f23259v;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f23247a = "ScreenRecordingService";

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f23248b = "Screen Recording Service Channel Id";

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f23249c = "Screen Recording Service Channel";

    /* renamed from: d, reason: collision with root package name */
    private final int f23250d = 1;

    /* renamed from: w, reason: collision with root package name */
    private com.voxelbusters.androidlib.internal.ScreenRecordingService.i f23260w = new com.voxelbusters.androidlib.internal.ScreenRecordingService.i();

    /* renamed from: x, reason: collision with root package name */
    boolean f23261x = false;

    /* renamed from: y, reason: collision with root package name */
    private final android.os.Handler f23262y = new android.os.Handler(android.os.Looper.getMainLooper());

    class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23263a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23264b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f23265c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ android.content.Intent f23266d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ java.lang.String f23267e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f23268f;

        a(int i9, boolean z9, int i10, android.content.Intent intent, java.lang.String str, boolean z10) {
            this.f23263a = i9;
            this.f23264b = z9;
            this.f23265c = i10;
            this.f23266d = intent;
            this.f23267e = str;
            this.f23268f = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m7.C2956b c9 = m7.C2956b.c(com.voxelbusters.androidlib.internal.ScreenRecordingService.this, o7.EnumC3059j.values()[this.f23263a], this.f23264b);
                if (c9 == null) {
                    if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i != null) {
                        com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingFailed("RECORD_PROFILE_UNAVAILABLE");
                        return;
                    }
                    return;
                }
                if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23256j != null) {
                    com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23256j.setVideoBitRate(c9.f28908e);
                    com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23256j.setVideoFrameRate(c9.f28907d);
                }
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.x(this.f23265c, this.f23266d);
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.y(c9, this.f23267e, false, this.f23268f);
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.v(c9.f28905b, c9.f28906c, p7.AbstractC3124c.h(com.voxelbusters.androidlib.internal.ScreenRecordingService.this));
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
                if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i != null) {
                    com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingFailed("UNKNOWN");
                }
            }
        }
    }

    class b implements android.media.MediaRecorder.OnInfoListener {
        b() {
        }

        @Override // android.media.MediaRecorder.OnInfoListener
        public void onInfo(android.media.MediaRecorder mediaRecorder, int i9, int i10) {
            android.util.Log.e("ScreenRecorderFragment", "onInfo - what : " + i9 + " extra : " + i10);
            if (i9 == 800) {
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.B();
            }
        }
    }

    class c implements android.media.MediaRecorder.OnErrorListener {
        c() {
        }

        @Override // android.media.MediaRecorder.OnErrorListener
        public void onError(android.media.MediaRecorder mediaRecorder, int i9, int i10) {
            android.util.Log.e("ScreenRecorderFragment", "onError - what : " + i9 + " extra : " + i10);
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.u("UNKNOWN");
        }
    }

    class d implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23272a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23273b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f23274c;

        d(int i9, int i10, int i11) {
            this.f23272a = i9;
            this.f23273b = i10;
            this.f23274c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23246Z) {
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23246Z = false;
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.D();
                try {
                    if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23253g != null && com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23252f != null) {
                        com.voxelbusters.androidlib.internal.ScreenRecordingService.this.z(this.f23272a, this.f23273b, this.f23274c);
                        com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23252f.start();
                        com.voxelbusters.androidlib.internal.ScreenRecordingService screenRecordingService = com.voxelbusters.androidlib.internal.ScreenRecordingService.this;
                        screenRecordingService.f23261x = true;
                        if (screenRecordingService.f23255i != null) {
                            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingStarted();
                        }
                        if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23257k != null) {
                            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23257k.a();
                            return;
                        }
                        return;
                    }
                    android.util.Log.w("ScreenRecordingService", "Skip VirtualDisplay setup: projection or recorder already released.");
                } catch (java.lang.Exception e9) {
                    e9.printStackTrace();
                    if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i != null) {
                        com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingFailed("UNKNOWN");
                    }
                }
            }
        }
    }

    class e implements android.app.Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Runnable f23276a;

        e(java.lang.Runnable runnable) {
            this.f23276a = runnable;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(android.app.Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(android.app.Activity activity) {
            java.lang.String name = activity.getClass().getName();
            if (name.contains("MediaProjectionPermission")) {
                return;
            }
            android.util.Log.d("ScreenRecordingService", "Detected host activity resumed: " + name + ", will create VirtualDisplay after grace period.");
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23262y.removeCallbacks(this.f23276a);
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23262y.postDelayed(this.f23276a, 200L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(android.app.Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(android.app.Activity activity) {
        }
    }

    class f implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Runnable f23278a;

        f(java.lang.Runnable runnable) {
            this.f23278a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            android.util.Log.w("ScreenRecordingService", "Resume watch timed out after 1500ms; creating VirtualDisplay anyway.");
            this.f23278a.run();
        }
    }

    class g implements java.lang.Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.C();
            if (com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i != null) {
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingStopped();
                com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23255i.onRecordingAvailable(com.voxelbusters.androidlib.internal.ScreenRecordingService.this.f23254h);
            }
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.r();
        }
    }

    private class h extends android.media.projection.MediaProjection.Callback {
        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            android.util.Log.d("ScreenRecordingService", "Media recorder stopped");
            com.voxelbusters.androidlib.internal.ScreenRecordingService.this.r();
        }

        private h() {
        }
    }

    public class i extends android.os.Binder {
        public i() {
        }

        public com.voxelbusters.androidlib.internal.ScreenRecordingService a() {
            return com.voxelbusters.androidlib.internal.ScreenRecordingService.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        this.f23246Z = false;
        D();
        android.media.MediaRecorder mediaRecorder = this.f23252f;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (this.f23244X != null) {
            try {
                getApplication().unregisterActivityLifecycleCallbacks(this.f23244X);
            } catch (java.lang.Throwable unused) {
            }
            this.f23244X = null;
        }
        java.lang.Runnable runnable = this.f23245Y;
        if (runnable != null) {
            this.f23262y.removeCallbacks(runnable);
            this.f23245Y = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        android.util.Log.d("ScreenRecordingService", "Screen recording cleanup");
        this.f23246Z = false;
        D();
        android.media.MediaRecorder mediaRecorder = this.f23252f;
        if (mediaRecorder != null) {
            mediaRecorder.reset();
            this.f23252f.release();
            this.f23252f = null;
            android.hardware.display.VirtualDisplay virtualDisplay = this.f23251e;
            if (virtualDisplay != null) {
                virtualDisplay.release();
                this.f23251e = null;
            }
            android.media.projection.MediaProjection mediaProjection = this.f23253g;
            if (mediaProjection != null) {
                mediaProjection.unregisterCallback(this.f23259v);
                this.f23253g.stop();
                this.f23253g = null;
            }
        }
        n7.i iVar = this.f23257k;
        if (iVar != null) {
            iVar.b();
        }
        stopForeground(true);
        stopSelf();
    }

    private android.app.Notification s() {
        android.app.NotificationChannel a9 = com.dts.freefireth.AbstractC1139q.a("Screen Recording Service Channel Id", "Screen Recording Service Channel", 1);
        a9.setLockscreenVisibility(0);
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) getSystemService("notification");
        if (notificationManager == null) {
            return null;
        }
        notificationManager.createNotificationChannel(a9);
        int identifier = getResources().getIdentifier("replaykit_service_icon", "raw", getPackageName());
        android.util.Log.d("Icon id : ", "" + identifier);
        return o7.AbstractC3056g.a(this, "Screen Recording Service Channel Id").setCategory("service").setSmallIcon(identifier).setContentTitle(this.f23258l).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(java.lang.String str) {
        if (this.f23261x) {
            C();
        }
        n7.e eVar = this.f23255i;
        if (eVar != null) {
            eVar.onRecordingFailed(str);
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(int i9, int i10, int i11) {
        this.f23246Z = true;
        android.app.Application application = getApplication();
        com.voxelbusters.androidlib.internal.ScreenRecordingService.d dVar = new com.voxelbusters.androidlib.internal.ScreenRecordingService.d(i9, i10, i11);
        com.voxelbusters.androidlib.internal.ScreenRecordingService.e eVar = new com.voxelbusters.androidlib.internal.ScreenRecordingService.e(dVar);
        this.f23244X = eVar;
        application.registerActivityLifecycleCallbacks(eVar);
        com.voxelbusters.androidlib.internal.ScreenRecordingService.f fVar = new com.voxelbusters.androidlib.internal.ScreenRecordingService.f(dVar);
        this.f23245Y = fVar;
        this.f23262y.postDelayed(fVar, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i9, android.content.Intent intent) {
        android.util.Log.d("ScreenRecordingService", "Setup media projection");
        this.f23259v = new com.voxelbusters.androidlib.internal.ScreenRecordingService.h();
        android.media.projection.MediaProjection mediaProjection = ((android.media.projection.MediaProjectionManager) getSystemService("media_projection")).getMediaProjection(i9, intent);
        this.f23253g = mediaProjection;
        mediaProjection.registerCallback(this.f23259v, new android.os.Handler(android.os.Looper.getMainLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(m7.C2956b c2956b, java.lang.String str, boolean z9, boolean z10) {
        android.util.Log.d("ScreenRecordingService", "Setup media recorder");
        android.media.MediaRecorder mediaRecorder = new android.media.MediaRecorder();
        this.f23252f = mediaRecorder;
        mediaRecorder.setOnInfoListener(new com.voxelbusters.androidlib.internal.ScreenRecordingService.b());
        this.f23252f.setOnErrorListener(new com.voxelbusters.androidlib.internal.ScreenRecordingService.c());
        p7.AbstractC3124c.r(str);
        this.f23254h = str;
        this.f23252f.setOutputFile(str);
        if (z9) {
            this.f23252f.setAudioSource(z10 ? 5 : 6);
        }
        this.f23252f.setVideoSource(2);
        this.f23252f.setOutputFormat(2);
        this.f23252f.setVideoEncodingBitRate(c2956b.f28908e);
        this.f23252f.setVideoEncoder(2);
        this.f23252f.setVideoFrameRate(c2956b.f28907d);
        this.f23252f.setVideoSize(c2956b.f28905b, c2956b.f28906c);
        if (z9) {
            this.f23252f.setAudioChannels(2);
            this.f23252f.setAudioEncodingBitRate(128000);
            this.f23252f.setAudioSamplingRate(96000);
            this.f23252f.setAudioEncoder(3);
        }
        this.f23252f.prepare();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(int i9, int i10, int i11) {
        android.util.Log.d("ScreenRecordingService", "Setup virtual display  width= " + i9 + "  height = " + i10);
        this.f23251e = this.f23253g.createVirtualDisplay("Screen Recording", i9, i10, i11, 18, this.f23252f.getSurface(), null, null);
    }

    public void A(int i9, android.content.Intent intent, java.lang.String str, boolean z9, int i10, boolean z10, boolean z11, java.lang.String str2) {
        this.f23258l = str2;
        this.f23261x = false;
        new java.lang.Thread(new com.voxelbusters.androidlib.internal.ScreenRecordingService.a(i10, z11, i9, intent, str, z10)).start();
    }

    public void B() {
        android.util.Log.d("ScreenRecordingService", "Stop recording");
        new java.lang.Thread(new com.voxelbusters.androidlib.internal.ScreenRecordingService.g()).start();
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.f23260w;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            startForeground(1, s(), 32);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        android.util.Log.d("ScreenRecordingService", "Destroying service");
    }

    public java.lang.String t() {
        return this.f23254h;
    }

    public void w(n7.e eVar, n7.k kVar, n7.i iVar) {
        this.f23255i = eVar;
        this.f23256j = kVar;
        this.f23257k = iVar;
    }
}
