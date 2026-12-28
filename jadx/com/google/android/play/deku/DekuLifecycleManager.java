package com.google.android.play.deku;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.UriMatcher;
import android.database.Cursor;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowMetrics;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.play.deku.config.DekuFeatureFlags;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DekuLifecycleManager implements Application.ActivityLifecycleCallbacks, DisplayManager.DisplayListener {

    @NonNull
    public static final String AUTHORITY_SUFFIX = ".gpdeku.contentprovider0";
    private static final int EXPERIMENT_INFO_URI = 1;
    private static final int MAX_BIND_ATTEMPTS = 5;

    @NonNull
    public static final String PATH_EXPERIMENT_DATA = "sidekickexperimentdata";
    private static final String TAG = "DekuLifecycleManager";
    private static final UriMatcher URI_MATCHER = new UriMatcher(-1);
    private static final long WINDOW_SIZE_CHANGE_DEBOUNCE_MS = 200;
    private Activity activity;
    private boolean activityInForeground;
    private final Application application;
    private int bindAttempts;
    private boolean connected;
    private int currentDensityDpi;
    private Activity currentResumedActivity;
    private Rect currentWindowBounds;
    private final ServiceConnection dekuConnection;
    private final h dekuControllerCallback;
    private int dekuPlayVersion;
    private final DisplayManager displayManager;
    private o gameStateManager;
    private r iDekuBrokerService;
    private v iDekuControllerService;
    private boolean isBound;
    private String lastResumedActivityName;
    private final View.OnLayoutChangeListener layoutChangeListener;
    private Handler mainThreadHandler;
    private com.google.android.play.deku.screencapture.g screenCaptureManager;
    private final m sidekickExperimentInfoManager;
    private final Runnable windowBoundsChangedRunnable;
    private IBinder windowToken;

    DekuLifecycleManager(Application application) {
        byte[] bArr = null;
        this.dekuControllerCallback = new h(this, bArr);
        this.dekuConnection = new l(this, bArr);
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
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
        this.displayManager = (DisplayManager) application.getSystemService("display");
        this.sidekickExperimentInfoManager = new m(application);
        this.windowBoundsChangedRunnable = new f(this);
        this.layoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.play.deku.k
            @Override // android.view.View.OnLayoutChangeListener
            public final /* synthetic */ void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                DekuLifecycleManager.this.zza(view, i5, i6, i7, i8, i9, i10, i11, i12);
            }
        };
    }

    private void attachLayoutChangeListenerIfNeeded(Window window) {
        if (Build.VERSION.SDK_INT < 30 || !DekuFeatureFlags.isFeatureEnabled("enableSdkEnhancedWindowBoundsTracking", false)) {
            return;
        }
        try {
            window.getDecorView().removeOnLayoutChangeListener(this.layoutChangeListener);
            window.getDecorView().addOnLayoutChangeListener(this.layoutChangeListener);
            this.currentWindowBounds = zzh();
            this.currentDensityDpi = zzi();
        } catch (Throwable th) {
            Log.w(TAG, "Failed to attach layout change listener.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind, reason: merged with bridge method [inline-methods] */
    public synchronized void zze() {
        try {
            this.bindAttempts++;
            Intent intent = new Intent("com.google.android.play.deku.action.BIND_DEKU_BROKER_SERVICE");
            intent.setPackage(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
            this.application.bindService(intent, this.dekuConnection, 1);
        } catch (Throwable th) {
            Log.w(TAG, "bind failed.", th);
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
            android.view.Display r0 = com.dts.freefireth.AbstractC0768f.a(r0)     // Catch: java.lang.Throwable -> L23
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
            Activity activity = this.activity;
            if (activity != null && activity.getWindow() != null) {
                return this.activity.getWindow().getDecorView().getDisplay().getDisplayId();
            }
        } finally {
            return -1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ObsoleteSdkInt"})
    /* renamed from: getWindowBounds, reason: merged with bridge method [inline-methods] */
    public synchronized Rect zzh() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        try {
            Activity activity = this.activity;
            if (activity != null && Build.VERSION.SDK_INT >= 30) {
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
        return Build.VERSION.SDK_INT >= 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda$new$0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void zza(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        if (i5 == i9 && i6 == i10 && i7 == i11 && i8 == i12) {
            return;
        }
        this.mainThreadHandler.removeCallbacks(this.windowBoundsChangedRunnable);
        this.mainThreadHandler.postDelayed(this.windowBoundsChangedRunnable, WINDOW_SIZE_CHANGE_DEBOUNCE_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lambda$onActivityResumed$0, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void zzb(Activity activity, Window window) {
        synchronized (this) {
            try {
                try {
                } catch (Throwable th) {
                    Log.w(TAG, "getDecorView failed.", th);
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
                        View rootView = window.getDecorView().getRootView();
                        com.google.android.play.deku.screencapture.g gVar = this.screenCaptureManager;
                        if (gVar != null) {
                            gVar.a(rootView);
                        }
                    } catch (Throwable th2) {
                        Log.w(TAG, "setRootView failed.", th2);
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
        Activity activity;
        synchronized (this) {
            try {
                if (this.activityInForeground && (activity = this.activity) != null) {
                    if (this.currentResumedActivity != activity) {
                        return;
                    }
                    Window window = activity.getWindow();
                    if (window != null) {
                        attachLayoutChangeListenerIfNeeded(window);
                    }
                }
            } catch (Throwable th) {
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
            DekuFeatureFlags.setFeatureFlagsBundle(null);
        } catch (Throwable th) {
            Log.w(TAG, "resetConnection failed.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendActivityResumed, reason: merged with bridge method [inline-methods] */
    public synchronized void zzd() {
        IBinder iBinder;
        IBinder iBinder2;
        try {
            if (this.connected && this.iDekuControllerService != null && this.windowToken != null && this.activityInForeground) {
                Rect zzh = zzh();
                int zzi = zzi();
                if (this.dekuPlayVersion > 0) {
                    Bundle bundle = new Bundle();
                    if (zzh != null) {
                        bundle.putParcelable("windowBounds", zzh);
                    }
                    if (zzi != -1) {
                        bundle.putInt("densityDpi", zzi);
                    }
                    v vVar = this.iDekuControllerService;
                    if (vVar != null && (iBinder2 = this.windowToken) != null) {
                        String str = this.lastResumedActivityName;
                        if (str == null) {
                            str = "";
                        }
                        vVar.E(str, iBinder2, bundle);
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    String str2 = this.lastResumedActivityName;
                    if (str2 != null) {
                        bundle2.putString("activityName", str2);
                    }
                    if (zzh != null) {
                        bundle2.putParcelable("windowBounds", zzh);
                    }
                    if (zzi != -1) {
                        bundle2.putInt("densityDpi", zzi);
                    }
                    v vVar2 = this.iDekuControllerService;
                    if (vVar2 != null && (iBinder = this.windowToken) != null) {
                        vVar2.K1(iBinder, bundle2);
                    }
                }
            }
        } catch (Throwable th) {
            if (this.dekuPlayVersion > 0) {
                Log.w(TAG, "onActivityResumed failed.", th);
                logToServer(3, th);
            } else {
                Log.w(TAG, "onWindowUpdated failed.", th);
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
        this.mainThreadHandler.post(new Runnable() { // from class: com.google.android.play.deku.j
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                DekuLifecycleManager.this.zzc();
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
        } catch (Throwable th) {
            Log.w(TAG, "unbind failed.", th);
        }
    }

    public boolean getActivityInForeground() {
        return this.activityInForeground;
    }

    protected int getBinderAttempts() {
        return this.bindAttempts;
    }

    s getDekuControllerCallbackForTesting() {
        return this.dekuControllerCallback;
    }

    @NonNull
    @SuppressLint({"LogConditional"})
    public synchronized Cursor getExperimentDataCursor(@NonNull Uri uri, @NonNull String[] strArr) {
        try {
            if (URI_MATCHER.match(uri) == 1) {
                return this.sidekickExperimentInfoManager.c(strArr);
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf.length() + 17);
            sb.append("Unsupported URI: ");
            sb.append(valueOf);
            Log.w(TAG, sb.toString());
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "Failed to query experiment info", th);
            return null;
        }
    }

    @NonNull
    public String getLastResumedActivityName() {
        return this.lastResumedActivityName;
    }

    @NonNull
    public IBinder getWindowToken() {
        return this.windowToken;
    }

    @Keep
    public void initialize() {
        try {
            this.application.registerActivityLifecycleCallbacks(this);
            if (isScreenCaptureSupported()) {
                this.screenCaptureManager = new com.google.android.play.deku.screencapture.g(this.application);
            }
            this.gameStateManager = new o(this.application);
            this.displayManager.registerDisplayListener(this, this.mainThreadHandler);
            UriMatcher uriMatcher = URI_MATCHER;
            String packageName = this.application.getPackageName();
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 24);
            sb.append(packageName);
            sb.append(AUTHORITY_SUFFIX);
            uriMatcher.addURI(sb.toString(), PATH_EXPERIMENT_DATA, 1);
        } catch (Throwable th) {
            Log.w(TAG, "initialize failed.", th);
        }
    }

    protected void logToServer(int i5, @NonNull Throwable th) {
        v vVar = this.iDekuControllerService;
        if (vVar != null) {
            try {
                vVar.j(i5, th.getClass().getName(), Log.getStackTraceString(th), Bundle.EMPTY);
            } catch (Throwable th2) {
                Log.w(TAG, "Failed to log to server: ".concat(String.valueOf(th2.getMessage())));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(@NonNull Activity activity, @NonNull Bundle bundle) {
        try {
            String name = activity.getClass().getName();
            v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.F0(name, Bundle.EMPTY);
        } catch (Throwable th) {
            Log.w(TAG, "onActivityCreated failed.", th);
            logToServer(5, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(@NonNull Activity activity) {
        try {
            String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.l1(name, Bundle.EMPTY);
        } catch (Throwable th) {
            Log.w(TAG, "onActivityDestroyed failed.", th);
            logToServer(8, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(@NonNull Activity activity) {
        try {
            if (activity == this.currentResumedActivity) {
                this.currentResumedActivity = null;
            }
            String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            try {
                Window window = activity.getWindow();
                if (window != null) {
                    window.getDecorView().removeOnLayoutChangeListener(this.layoutChangeListener);
                }
            } catch (Throwable th) {
                Log.w(TAG, "Failed to remove layout change listener.", th);
            }
            this.mainThreadHandler.removeCallbacks(this.windowBoundsChangedRunnable);
            v vVar = this.iDekuControllerService;
            if (vVar != null) {
                vVar.J(name, Bundle.EMPTY);
                o oVar = this.gameStateManager;
                if (oVar != null) {
                    oVar.a();
                }
            }
        } catch (Throwable th2) {
            Log.w(TAG, "onActivityPaused failed.", th2);
            logToServer(6, th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(@NonNull final Activity activity) {
        try {
            final Window window = activity.getWindow();
            if (window == null) {
                return;
            }
            this.currentResumedActivity = activity;
            this.lastResumedActivityName = activity.getClass().getName();
            this.activityInForeground = true;
            if (this.bindAttempts == 0) {
                zze();
            }
            window.getDecorView().post(new Runnable() { // from class: com.google.android.play.deku.i
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    DekuLifecycleManager.this.zzb(activity, window);
                }
            });
        } catch (Throwable th) {
            Log.w(TAG, "onActivityResumed failed.", th);
            logToServer(3, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(@NonNull Activity activity) {
        try {
            String name = activity.getClass().getName();
            v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.j0(name, Bundle.EMPTY);
        } catch (Throwable th) {
            Log.w(TAG, "onActivityStarted failed.", th);
            logToServer(4, th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(@NonNull Activity activity) {
        try {
            if (this.activity == activity) {
                this.activity = null;
            }
            String name = activity.getClass().getName();
            if (name.equals(this.lastResumedActivityName)) {
                this.activityInForeground = false;
            }
            v vVar = this.iDekuControllerService;
            if (vVar == null) {
                return;
            }
            vVar.l(name, Bundle.EMPTY);
        } catch (Throwable th) {
            Log.w(TAG, "onActivityStopped failed.", th);
            logToServer(7, th);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i5) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public synchronized void onDisplayChanged(int i5) {
        v vVar;
        try {
            Rect zzh = zzh();
            int zzi = zzi();
            if (this.iDekuControllerService != null && zzh != null && zzi != -1 && i5 == getDisplayId() && (vVar = this.iDekuControllerService) != null) {
                vVar.R(zzh, zzi, Bundle.EMPTY);
            }
        } catch (Throwable th) {
            Log.w(TAG, "onDisplayChanged failed.", th);
            logToServer(12, th);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i5) {
    }

    void setGameStateManagerForTesting(o oVar) {
        this.gameStateManager = oVar;
    }

    void setScreenCaptureManagerForTesting(com.google.android.play.deku.screencapture.g gVar) {
        this.screenCaptureManager = gVar;
    }

    final /* synthetic */ o zzA() {
        return this.gameStateManager;
    }

    final /* synthetic */ Rect zzB() {
        return this.currentWindowBounds;
    }

    final /* synthetic */ void zzC(Rect rect) {
        this.currentWindowBounds = rect;
    }

    final /* synthetic */ int zzD() {
        return this.currentDensityDpi;
    }

    final /* synthetic */ void zzE(int i5) {
        this.currentDensityDpi = i5;
    }

    final /* synthetic */ h zzl() {
        return this.dekuControllerCallback;
    }

    final /* synthetic */ boolean zzm() {
        return this.activityInForeground;
    }

    final /* synthetic */ r zzn() {
        return this.iDekuBrokerService;
    }

    final /* synthetic */ void zzo(r rVar) {
        this.iDekuBrokerService = rVar;
    }

    final /* synthetic */ v zzp() {
        return this.iDekuControllerService;
    }

    final /* synthetic */ void zzq(v vVar) {
        this.iDekuControllerService = vVar;
    }

    final /* synthetic */ void zzr(boolean z5) {
        this.isBound = true;
    }

    final /* synthetic */ void zzs(boolean z5) {
        this.connected = true;
    }

    final /* synthetic */ int zzt() {
        return this.bindAttempts;
    }

    final /* synthetic */ int zzu() {
        return this.dekuPlayVersion;
    }

    final /* synthetic */ void zzv(int i5) {
        this.dekuPlayVersion = i5;
    }

    final /* synthetic */ Handler zzw() {
        return this.mainThreadHandler;
    }

    final /* synthetic */ Application zzx() {
        return this.application;
    }

    final /* synthetic */ com.google.android.play.deku.screencapture.g zzy() {
        return this.screenCaptureManager;
    }

    final /* synthetic */ m zzz() {
        return this.sidekickExperimentInfoManager;
    }

    @Keep
    public DekuLifecycleManager(@NonNull Context context) {
        this((Application) context.getApplicationContext());
    }
}
