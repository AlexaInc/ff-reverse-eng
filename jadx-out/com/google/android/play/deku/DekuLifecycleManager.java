package com.google.android.play.deku;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public class DekuLifecycleManager implements android.app.Application.ActivityLifecycleCallbacks, android.hardware.display.DisplayManager.DisplayListener {

    @androidx.annotation.NonNull
    public static final java.lang.String AUTHORITY_SUFFIX = ".gpdeku.contentprovider0";
    private static final int EXPERIMENT_INFO_URI = 1;
    private static final int MAX_BIND_ATTEMPTS = 5;

    @androidx.annotation.NonNull
    public static final java.lang.String PATH_EXPERIMENT_DATA = "sidekickexperimentdata";
    private static final java.lang.String TAG = "DekuLifecycleManager";
    private static final android.content.UriMatcher URI_MATCHER = new android.content.UriMatcher(-1);
    private static final long WINDOW_SIZE_CHANGE_DEBOUNCE_MS = 200;
    private android.app.Activity activity;
    private boolean activityInForeground;
    private final android.app.Application application;
    private int bindAttempts;
    private boolean connected;
    private int currentDensityDpi;
    private android.app.Activity currentResumedActivity;
    private android.graphics.Rect currentWindowBounds;
    private final android.content.ServiceConnection dekuConnection;
    private final com.google.android.play.deku.h dekuControllerCallback;
    private int dekuPlayVersion;
    private final android.hardware.display.DisplayManager displayManager;
    private com.google.android.play.deku.o gameStateManager;
    private com.google.android.play.deku.r iDekuBrokerService;
    private com.google.android.play.deku.v iDekuControllerService;
    private boolean isBound;
    private java.lang.String lastResumedActivityName;
    private final android.view.View.OnLayoutChangeListener layoutChangeListener;
    private android.os.Handler mainThreadHandler;
    private com.google.android.play.deku.screencapture.g screenCaptureManager;
    private final com.google.android.play.deku.m sidekickExperimentInfoManager;
    private final java.lang.Runnable windowBoundsChangedRunnable;
    private android.os.IBinder windowToken;

    DekuLifecycleManager(android.app.Application application) {
        byte[] bArr = null;
        this.dekuControllerCallback = new com.google.android.play.deku.h(this, bArr);
        this.dekuConnection = new com.google.android.play.deku.l(this, bArr);
        this.windowToken = null;
        this.activity = null;
        this.currentResumedActivity = null;
        this.lastResumedActivityName = null;
        this.activityInForeground = false;
        this.iDekuBrokerService = null;
        this.iDekuControllerService = null;
        this.isBound = false;
        this.connected = false;
        this.bindAttempts = 0;
        this.dekuPlayVersion = -1;
        this.currentWindowBounds = null;
        this.currentDensityDpi = -1;
        this.application = application;
        this.mainThreadHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.displayManager = (android.hardware.display.DisplayManager) application.getSystemService("display");
        this.sidekickExperimentInfoManager = new com.google.android.play.deku.m(application);
        this.windowBoundsChangedRunnable = new com.google.android.play.deku.f(this);
        this.layoutChangeListener = new android.view.View.OnLayoutChangeListener() { // from class: com.google.android.play.deku.k
            @Override // android.view.View.OnLayoutChangeListener
            public final /* synthetic */ void onLayoutChange(android.view.View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                com.google.android.play.deku.DekuLifecycleManager.this.zza(view, i9, i10, i11, i12, i13, i14, i15, i16);
            }
        };
    }

    private void attachLayoutChangeListenerIfNeeded(android.view.Window window) {
        if (android.os.Build.VERSION.SDK_INT < 30 || !com.google.android.play.deku.config.DekuFeatureFlags.isFeatureEnabled("enableSdkEnhancedWindowBoundsTracking", false)) {
            return;
        }
        try {
            window.getDecorView().removeOnLayoutChangeListener(this.layoutChangeListener);
            window.getDecorView().addOnLayoutChangeListener(this.layoutChangeListener);
            this.currentWindowBounds = zzh();
            this.currentDensityDpi = zzi();
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "Failed to attach layout change listener.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind, reason: merged with bridge method [inline-methods] */
    public synchronized void zze() {
        try {
            this.bindAttempts++;
            android.content.Intent intent = new android.content.Intent("com.google.android.play.deku.action.BIND_DEKU_BROKER_SERVICE");
            intent.setPackage(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
            this.application.bindService(intent, this.dekuConnection, 1);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "bind failed.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
    
        r0 = r0.getDisplay();
     */
    @android.annotation.SuppressLint({"ObsoleteSdkInt"})
    /* renamed from: getDensityDpi, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int zzi() {
        /*
            r3 = this;
            monitor-enter(r3)
            android.app.Activity r0 = r3.activity     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L2b
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L23
            r2 = 30
            if (r1 < r2) goto L2b
            android.view.Display r0 = com.dts.freefireth.AbstractC1128f.a(r0)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L2b
            android.app.Activity r1 = r3.activity     // Catch: java.lang.Throwable -> L23
            android.content.Context r0 = r1.createDisplayContext(r0)     // Catch: java.lang.Throwable -> L23
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L23
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.lang.Throwable -> L23
            int r0 = r0.densityDpi     // Catch: java.lang.Throwable -> L23
            monitor-exit(r3)
            return r0
        L23:
            r0 = move-exception
            java.lang.String r1 = "DekuLifecycleManager"
            java.lang.String r2 = "getDensityDpi failed."
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L2e
        L2b:
            monitor-exit(r3)
            r0 = -1
            return r0
        L2e:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.deku.DekuLifecycleManager.zzi():int");
    }

    private synchronized int getDisplayId() {
        try {
            android.app.Activity activity = this.activity;
            if (activity != null && activity.getWindow() != null) {
                return this.activity.getWindow().getDecorView().getDisplay().getDisplayId();
            }
        } finally {
            return -1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @android.annotation.SuppressLint({"ObsoleteSdkInt"})
    /* renamed from: getWindowBounds, reason: merged with bridge method [inline-methods] */
    public synchronized android.graphics.Rect zzh() {
        android.view.WindowMetrics currentWindowMetrics;
        android.graphics.Rect bounds;
        try {
            android.app.Activity activity = this.activity;
            if (activity != null && android.os.Build.VERSION.SDK_INT >= 30) {
                currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
                bounds = currentWindowMetrics.getBounds();
                return bounds;
            }
        } finally {
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isScreenCaptureSupported() {
        return android.os.Build.VERSION.SDK_INT >= 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda$new$0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void zza(android.view.View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i9 == i13 && i10 == i14 && i11 == i15 && i12 == i16) {
            return;
        }
        this.mainThreadHandler.removeCallbacks(this.windowBoundsChangedRunnable);
        this.mainThreadHandler.postDelayed(this.windowBoundsChangedRunnable, WINDOW_SIZE_CHANGE_DEBOUNCE_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda$onActivityResumed$0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void zzb(android.app.Activity activity, android.view.Window window) {
        synchronized (this) {
            try {
                try {
                } catch (java.lang.Throwable th) {
                    android.util.Log.w(TAG, "getDecorView failed.", th);
                    logToServer(1, th);
                }
                if (activity == this.currentResumedActivity && this.activityInForeground) {
                    this.activity = activity;
                    this.windowToken = window.getDecorView().getWindowToken();
                    zzd();
                    if (this.activityInForeground) {
                        attachLayoutChangeListenerIfNeeded(window);
                    }
                    try {
                        android.view.View rootView = window.getDecorView().getRootView();
                        com.google.android.play.deku.screencapture.g gVar = this.screenCaptureManager;
                        if (gVar != null) {
                            gVar.a(rootView);
                        }
                    } catch (java.lang.Throwable th2) {
                        android.util.Log.w(TAG, "setRootView failed.", th2);
                        logToServer(11, th2);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda$tryRegisterEnhancedLayoutChangeListener$0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void zzc() {
        android.app.Activity activity;
        synchronized (this) {
            try {
                if (this.activityInForeground && (activity = this.activity) != null) {
                    if (this.currentResumedActivity != activity) {
                        return;
                    }
                    android.view.Window window = activity.getWindow();
                    if (window != null) {
                        attachLayoutChangeListenerIfNeeded(window);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: resetConnection, reason: merged with bridge method [inline-methods] */
    public synchronized void zzg() {
        try {
            this.isBound = false;
            this.connected = false;
            this.iDekuBrokerService = null;
            this.iDekuControllerService = null;
            com.google.android.play.deku.config.DekuFeatureFlags.setFeatureFlagsBundle(null);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "resetConnection failed.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendActivityResumed, reason: merged with bridge method [inline-methods] */
    public synchronized void zzd() {
        android.os.IBinder iBinder;
        android.os.IBinder iBinder2;
        try {
            if (this.connected && this.iDekuControllerService != null && this.windowToken != null && this.activityInForeground) {
                android.graphics.Rect zzh = zzh();
                int zzi = zzi();
                if (this.dekuPlayVersion > 0) {
                    android.os.Bundle bundle = new android.os.Bundle();
                    if (zzh != null) {
                        bundle.putParcelable("windowBounds", zzh);
                    }
                    if (zzi != -1) {
                        bundle.putInt("densityDpi", zzi);
                    }
                    com.google.android.play.deku.v vVar = this.iDekuControllerService;
                    if (vVar != null && (iBinder2 = this.windowToken) != null) {
                        java.lang.String str = this.lastResumedActivityName;
                        if (str == null) {
                            str = "";
                        }
                        vVar.E(str, iBinder2, bundle);
                    }
                } else {
                    android.os.Bundle bundle2 = new android.os.Bundle();
                    java.lang.String str2 = this.lastResumedActivityName;
                    if (str2 != null) {
                        bundle2.putString("activityName", str2);
                    }
                    if (zzh != null) {
                        bundle2.putParcelable("windowBounds", zzh);
                    }
                    if (zzi != -1) {
                        bundle2.putInt("densityDpi", zzi);
                    }
                    com.google.android.play.deku.v vVar2 = this.iDekuControllerService;
                    if (vVar2 != null && (iBinder = this.windowToken) != null) {
                        vVar2.K1(iBinder, bundle2);
                    }
                }
            }
        } catch (java.lang.Throwable th) {
            if (this.dekuPlayVersion > 0) {
                android.util.Log.w(TAG, "onActivityResumed failed.", th);
                logToServer(3, th);
            } else {
                android.util.Log.w(TAG, "onWindowUpdated failed.", th);
                logToServer(2, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tryRegisterEnhancedLayoutChangeListener, reason: merged with bridge method [inline-methods] */
    public synchronized void zzk() {
        if (!this.activityInForeground || this.activity == null) {
            return;
        }
        this.mainThreadHandler.post(new java.lang.Runnable() { // from class: com.google.android.play.deku.j
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                com.google.android.play.deku.DekuLifecycleManager.this.zzc();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: unbind, reason: merged with bridge method [inline-methods] */
    public synchronized void zzf() {
        try {
            if (this.isBound) {
                zzg();
                this.application.unbindService(this.dekuConnection);
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "unbind failed.", th);
        }
    }

    public boolean getActivityInForeground() {
        return this.activityInForeground;
    }

    protected int getBinderAttempts() {
        return this.bindAttempts;
    }

    com.google.android.play.deku.s getDekuControllerCallbackForTesting() {
        return this.dekuControllerCallback;
    }

    @androidx.annotation.NonNull
    @android.annotation.SuppressLint({"LogConditional"})
    public synchronized android.database.Cursor getExperimentDataCursor(@androidx.annotation.NonNull android.net.Uri uri, @androidx.annotation.NonNull java.lang.String[] strArr) {
        try {
            if (URI_MATCHER.match(uri) == 1) {
                return this.sidekickExperimentInfoManager.c(strArr);
            }
            java.lang.String valueOf = java.lang.String.valueOf(uri);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 17);
            sb.append("Unsupported URI: ");
            sb.append(valueOf);
            android.util.Log.w(TAG, sb.toString());
            return null;
        } catch (java.lang.Throwable th) {
            android.util.Log.e(TAG, "Failed to query experiment info", th);
            return null;
        }
    }

    @androidx.annotation.NonNull
    public java.lang.String getLastResumedActivityName() {
        return this.lastResumedActivityName;
    }

    @androidx.annotation.NonNull
    public android.os.IBinder getWindowToken() {
        return this.windowToken;
    }

    @androidx.annotation.Keep
    public void initialize() {
        try {
            this.application.registerActivityLifecycleCallbacks(this);
            if (isScreenCaptureSupported()) {
                this.screenCaptureManager = new com.google.android.play.deku.screencapture.g(this.application);
            }
            this.gameStateManager = new com.google.android.play.deku.o(this.application);
            this.displayManager.registerDisplayListener(this, this.mainThreadHandler);
            android.content.UriMatcher uriMatcher = URI_MATCHER;
            java.lang.String packageName = this.application.getPackageName();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(packageName).length() + 24);
            sb.append(packageName);
            sb.append(AUTHORITY_SUFFIX);
            uriMatcher.addURI(sb.toString(), PATH_EXPERIMENT_DATA, 1);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "initialize failed.", th);
        }
    }

    protected void logToServer(int i9, @androidx.annotation.NonNull java.lang.Throwable th) {
        com.google.android.play.deku.v vVar = this.iDekuControllerService;
        if (vVar != null) {
            try {
                vVar.j(i9, th.getClass().getName(), android.util.Log.getStackTraceString(th), android.os.Bundle.EMPTY);
            } catch (java.lang.Throwable th2) {
                android.util.Log.w(TAG, "Failed to log to server: ".concat(java.lang.String.valueOf(th2.getMessage())));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(@androidx.annotation.NonNull android.app.Activity activity, @androidx.annotation.NonNull android.os.Bundle bundle) {
        try {
            java.lang.String name = activity.getClass().getName();
            com.google.android.play.deku.v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.F0(name, android.os.Bundle.EMPTY);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onActivityCreated failed.", th);
            logToServer(5, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(@androidx.annotation.NonNull android.app.Activity activity) {
        try {
            java.lang.String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            com.google.android.play.deku.v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.l1(name, android.os.Bundle.EMPTY);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onActivityDestroyed failed.", th);
            logToServer(8, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(@androidx.annotation.NonNull android.app.Activity activity) {
        try {
            if (activity == this.currentResumedActivity) {
                this.currentResumedActivity = null;
            }
            java.lang.String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            try {
                android.view.Window window = activity.getWindow();
                if (window != null) {
                    window.getDecorView().removeOnLayoutChangeListener(this.layoutChangeListener);
                }
            } catch (java.lang.Throwable th) {
                android.util.Log.w(TAG, "Failed to remove layout change listener.", th);
            }
            this.mainThreadHandler.removeCallbacks(this.windowBoundsChangedRunnable);
            com.google.android.play.deku.v vVar = this.iDekuControllerService;
            if (vVar != null) {
                vVar.J(name, android.os.Bundle.EMPTY);
                com.google.android.play.deku.o oVar = this.gameStateManager;
                if (oVar != null) {
                    oVar.a();
                }
            }
        } catch (java.lang.Throwable th2) {
            android.util.Log.w(TAG, "onActivityPaused failed.", th2);
            logToServer(6, th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(@androidx.annotation.NonNull final android.app.Activity activity) {
        try {
            final android.view.Window window = activity.getWindow();
            if (window == null) {
                return;
            }
            this.currentResumedActivity = activity;
            this.lastResumedActivityName = activity.getClass().getName();
            this.activityInForeground = true;
            if (this.bindAttempts == 0) {
                zze();
            }
            window.getDecorView().post(new java.lang.Runnable() { // from class: com.google.android.play.deku.i
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    com.google.android.play.deku.DekuLifecycleManager.this.zzb(activity, window);
                }
            });
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onActivityResumed failed.", th);
            logToServer(3, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@androidx.annotation.NonNull android.app.Activity activity, @androidx.annotation.NonNull android.os.Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(@androidx.annotation.NonNull android.app.Activity activity) {
        try {
            java.lang.String name = activity.getClass().getName();
            com.google.android.play.deku.v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.j0(name, android.os.Bundle.EMPTY);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onActivityStarted failed.", th);
            logToServer(4, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(@androidx.annotation.NonNull android.app.Activity activity) {
        try {
            if (this.activity == activity) {
                this.activity = null;
            }
            java.lang.String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            com.google.android.play.deku.v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.l(name, android.os.Bundle.EMPTY);
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onActivityStopped failed.", th);
            logToServer(7, th);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i9) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public synchronized void onDisplayChanged(int i9) {
        com.google.android.play.deku.v vVar;
        try {
            android.graphics.Rect zzh = zzh();
            int zzi = zzi();
            if (this.iDekuControllerService != null && zzh != null && zzi != -1 && i9 == getDisplayId() && (vVar = this.iDekuControllerService) != null) {
                vVar.R(zzh, zzi, android.os.Bundle.EMPTY);
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onDisplayChanged failed.", th);
            logToServer(12, th);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i9) {
    }

    void setGameStateManagerForTesting(com.google.android.play.deku.o oVar) {
        this.gameStateManager = oVar;
    }

    void setScreenCaptureManagerForTesting(com.google.android.play.deku.screencapture.g gVar) {
        this.screenCaptureManager = gVar;
    }

    final /* synthetic */ com.google.android.play.deku.o zzA() {
        return this.gameStateManager;
    }

    final /* synthetic */ android.graphics.Rect zzB() {
        return this.currentWindowBounds;
    }

    final /* synthetic */ void zzC(android.graphics.Rect rect) {
        this.currentWindowBounds = rect;
    }

    final /* synthetic */ int zzD() {
        return this.currentDensityDpi;
    }

    final /* synthetic */ void zzE(int i9) {
        this.currentDensityDpi = i9;
    }

    final /* synthetic */ com.google.android.play.deku.h zzl() {
        return this.dekuControllerCallback;
    }

    final /* synthetic */ boolean zzm() {
        return this.activityInForeground;
    }

    final /* synthetic */ com.google.android.play.deku.r zzn() {
        return this.iDekuBrokerService;
    }

    final /* synthetic */ void zzo(com.google.android.play.deku.r rVar) {
        this.iDekuBrokerService = rVar;
    }

    final /* synthetic */ com.google.android.play.deku.v zzp() {
        return this.iDekuControllerService;
    }

    final /* synthetic */ void zzq(com.google.android.play.deku.v vVar) {
        this.iDekuControllerService = vVar;
    }

    final /* synthetic */ void zzr(boolean z9) {
        this.isBound = true;
    }

    final /* synthetic */ void zzs(boolean z9) {
        this.connected = true;
    }

    final /* synthetic */ int zzt() {
        return this.bindAttempts;
    }

    final /* synthetic */ int zzu() {
        return this.dekuPlayVersion;
    }

    final /* synthetic */ void zzv(int i9) {
        this.dekuPlayVersion = i9;
    }

    final /* synthetic */ android.os.Handler zzw() {
        return this.mainThreadHandler;
    }

    final /* synthetic */ android.app.Application zzx() {
        return this.application;
    }

    final /* synthetic */ com.google.android.play.deku.screencapture.g zzy() {
        return this.screenCaptureManager;
    }

    final /* synthetic */ com.google.android.play.deku.m zzz() {
        return this.sidekickExperimentInfoManager;
    }

    @androidx.annotation.Keep
    public DekuLifecycleManager(@androidx.annotation.NonNull android.content.Context context) {
        this((android.app.Application) context.getApplicationContext());
    }
}
