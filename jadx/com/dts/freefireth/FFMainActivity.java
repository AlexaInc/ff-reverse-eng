package com.dts.freefireth;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import androidx.annotation.NonNull;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0523t;
import com.appff.haptic.base.Utils;
import com.dts.freefireth.network.FFNetworkAPI;
import com.garena.pay.android.C0802d;
import com.garena.sdkunity.SdkUnity;
import com.garena.unity.webview.WebViewManager;
import com.google.firebase.messaging.MessageForwardingService;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.unity3d.player.UnityPlayer;
import com.unity3d.player.UnityPlayerActivity;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFMainActivity extends UnityPlayerActivity implements androidx.lifecycle.r {
    private static int SYSTEM_UI_VISIBILITY = 0;
    private static final String TAG = "FreeFire";
    private static boolean _FFDestroying;
    private Activity.ScreenCaptureCallback _ScreenCaptureCallback;
    private ContentObserver _ScreenshotContentObserver;
    private BroadcastReceiver watcherOfBattery;
    private BroadcastReceiver watcherOfWifi;
    private boolean _UseScreenCaptureCallback = false;
    private Object _GenericMotionEventListener = null;
    private final C0523t lifecycleRegistry = new C0523t(this);
    private CapturedPointerListener _CapturedPointerListener = null;

    /* renamed from: com.dts.freefireth.FFMainActivity$7, reason: invalid class name */
    class AnonymousClass7 implements Activity.ScreenCaptureCallback {
        AnonymousClass7() {
        }

        @Override // android.app.Activity.ScreenCaptureCallback
        public void onScreenCaptured() {
            FFMainActivity.this.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.L
                @Override // java.lang.Runnable
                public final void run() {
                    FFMainActivity.this.onTakenScreenshot(null);
                }
            });
        }
    }

    private class ActivityConfiguration {

        @SerializedName("densityDpi")
        public int densityDpi;

        @SerializedName("screenHeightDp")
        public int screenHeightDp;

        @SerializedName("screenWidthDp")
        public int screenWidthDp;

        @SerializedName("smallestScreenWidthDp")
        public int smallestScreenWidthDp;

        private ActivityConfiguration() {
        }
    }

    private class CapturedPointerListener implements View.OnCapturedPointerListener {
        private CapturedPointerListener() {
        }

        @Override // android.view.View.OnCapturedPointerListener
        public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
            AndroidMouse.onCapturedPointer(motionEvent);
            return true;
        }
    }

    public static boolean FFDestroying() {
        return _FFDestroying;
    }

    public static void FFSendToUnity(String str, String str2, String str3) {
        if (UnityPlayer.currentActivity == null) {
            Log.w("FreeFire", str2 + ": UnityPlayer.currentActivity == null!");
            return;
        }
        if (FFDestroying()) {
            Log.w("FreeFire", str2 + ": FFMainActivity.FFDestroying()!");
            return;
        }
        if (str == null || str.length() <= 0) {
            Log.w("FreeFire", "invalid gameObjectName!");
        } else if (str2 == null || str2.length() <= 0) {
            Log.w("FreeFire", "invalid method!");
        } else {
            UnityPlayer.UnitySendMessage(str, str2, str3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
    
        r0 = getSplashScreen();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void _ClearSplashScreenListener() {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lf
            r1 = 31
            if (r0 < r1) goto Lf
            android.window.SplashScreen r0 = com.dts.freefireth.y.a(r2)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto Lf
            com.dts.freefireth.z.a(r0)     // Catch: java.lang.Throwable -> Lf
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dts.freefireth.FFMainActivity._ClearSplashScreenListener():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void _SplashScreen_31() {
        SplashScreen splashScreen;
        final View decorView = getWindow().getDecorView();
        decorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.dts.freefireth.FFMainActivity.3
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                decorView.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
        splashScreen = getSplashScreen();
        splashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: com.dts.freefireth.FFMainActivity.4
            @Override // android.window.SplashScreen.OnExitAnimationListener
            public void onSplashScreenExit(@NonNull SplashScreenView splashScreenView) {
                try {
                    splashScreenView.remove();
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void _SplashScreen_Legacy() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void _watchScreenshotByContentObserver() {
        try {
            if (this._ScreenshotContentObserver == null) {
                this._ScreenshotContentObserver = new ContentObserver(new Handler(getMainLooper())) { // from class: com.dts.freefireth.FFMainActivity.6
                    private void processScreenshotUri(@NonNull Uri uri) {
                        try {
                            String uri2 = uri.toString();
                            Uri uri3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            if (!uri2.startsWith(uri3.toString()) || uri.toString().equals(uri3.toString())) {
                                return;
                            }
                            String type = FFMainActivity.this.getContentResolver().getType(uri);
                            if (type != null && type.startsWith("image/")) {
                                if (FFMainActivity.this.filterScreenshotUriByCreationTime(uri)) {
                                    FFMainActivity.this.onTakenScreenshot(uri);
                                }
                            } else if ((type == null || type.length() <= 0) && FFMainActivity.this.filterScreenshotUriByCreationTime(uri)) {
                                FFMainActivity.this.onTakenScreenshot(uri);
                            }
                        } catch (Throwable th) {
                            Log.w("FreeFire", "processScreenshotUri", th);
                        }
                    }

                    @Override // android.database.ContentObserver
                    public void onChange(boolean z5, Uri uri, int i5) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            super.onChange(z5, uri, i5);
                        }
                        if (z5) {
                            return;
                        }
                        if ((i5 == 0 || (i5 & 4) != 0) && uri != null) {
                            processScreenshotUri(uri);
                        }
                    }

                    @Override // android.database.ContentObserver
                    public void onChange(boolean z5, Uri uri) {
                        super.onChange(z5, uri);
                        if (z5 || uri == null) {
                            return;
                        }
                        processScreenshotUri(uri);
                    }
                };
                getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this._ScreenshotContentObserver);
            }
        } catch (Throwable th) {
            Log.w("FreeFire", "_watchScreenshotByContentObserver", th);
        }
    }

    private void _watchScreenshotByScreenCaptureCallback() {
        Executor mainExecutor;
        try {
            if (this._ScreenCaptureCallback == null) {
                this._ScreenCaptureCallback = new AnonymousClass7();
                mainExecutor = getMainExecutor();
                registerScreenCaptureCallback(mainExecutor, this._ScreenCaptureCallback);
            }
        } catch (Throwable th) {
            Log.w("FreeFire", "_watchScreenshotByScreenCaptureCallback", th);
        }
    }

    private Object createGenericMotionEventListenerProxy() {
        try {
            return Proxy.newProxyInstance(UnityPlayer.IGenericMotionEventListener.class.getClassLoader(), new Class[]{UnityPlayer.IGenericMotionEventListener.class}, new InvocationHandler() { // from class: com.dts.freefireth.FFMainActivity.8
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    if (!"onGenericMotionEvent".equals(method.getName()) || objArr == null || objArr.length <= 0) {
                        return null;
                    }
                    Object obj2 = objArr[0];
                    if (!(obj2 instanceof MotionEvent)) {
                        return null;
                    }
                    AndroidMouse.onGenericMotionEvent((MotionEvent) obj2);
                    return null;
                }
            });
        } catch (ClassNotFoundException unused) {
            Log.w("FreeFire", "UnityPlayer.IGenericMotionEventListener is not available.");
            return null;
        } catch (Throwable th) {
            Log.w("FreeFire", "Failed to create UnityPlayer.IGenericMotionEventListener proxy.", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean filterScreenshotUriByCreationTime(@NonNull Uri uri) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Display getActivityDisplay() {
        Display display;
        if (Build.VERSION.SDK_INT < 30) {
            return getWindowManager().getDefaultDisplay();
        }
        display = getDisplay();
        return display;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getMetaDataString(String str) {
        try {
            return getPackageManager().getApplicationInfo(getPackageName(), 128).metaData.getString(str);
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return "";
        }
    }

    private View getUnityGLView() {
        Object invoke;
        UnityPlayer unityPlayer = ((UnityPlayerActivity) this).mUnityPlayer;
        if (unityPlayer == null) {
            Log.w("FreeFire", "UnityPlayer is null when querying GLView.");
            return null;
        }
        try {
            invoke = unityPlayer.getClass().getMethod("GLView", null).invoke(((UnityPlayerActivity) this).mUnityPlayer, null);
        } catch (NoSuchMethodException unused) {
            Log.w("FreeFire", "UnityPlayer.GLView is not available.");
        } catch (Throwable th) {
            Log.w("FreeFire", "Failed to call UnityPlayer.GLView by reflection.", th);
        }
        if (invoke instanceof View) {
            return (View) invoke;
        }
        Log.w("FreeFire", "UnityPlayer.GLView returned non-View object: " + invoke);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleIntent(Intent intent) {
        Object obj;
        if (intent != null) {
            isFirebaseCloudMessagingIntent(intent);
            if (isCalendarCustomEventIntent(intent)) {
                String stringExtra = intent.getStringExtra("customAppUri");
                if (stringExtra == null || stringExtra.length() <= 0) {
                    setResult(0);
                } else {
                    FFAPI.OpenedByUrl = stringExtra;
                    setResult(-1);
                }
            } else if (intent.getData() != null) {
                FFAPI.OpenedByUrl = intent.getData().toString();
            }
            FFAPI.OpenedByNotifyType = intent.getIntExtra(FFLocalNotification.INTENT_EXTRA_NOTIFY_TYPE, -1);
            FFAPI.OpenedWithParams.clear();
            Bundle extras = intent.getExtras();
            if (extras == null || extras.keySet() == null) {
                return;
            }
            Gson gson = new Gson();
            for (String str : extras.keySet()) {
                if (str != null && (obj = extras.get(str)) != null) {
                    if (obj instanceof String) {
                        FFAPI.OpenedWithParams.put(str, (String) obj);
                    }
                    if (obj.getClass().isPrimitive()) {
                        FFAPI.OpenedWithParams.put(str, obj.toString());
                    } else {
                        try {
                            FFAPI.OpenedWithParams.put(str, gson.toJson(obj));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    private boolean isCalendarCustomEventIntent(Intent intent) {
        return intent != null && "android.provider.calendar.action.HANDLE_CUSTOM_EVENT".equals(intent.getAction());
    }

    private boolean isFirebaseCloudMessagingIntent(Intent intent) {
        return intent != null && intent.hasExtra("google.message_id") && intent.getStringExtra("google.message_id") != null && intent.getStringExtra("google.message_id").length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTakenScreenshot(Uri uri) {
        FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onTakenScreenshot", uri != null ? uri.toString() : "");
    }

    private void setGenericMotionEventListener(Object obj) {
        UnityPlayer unityPlayer = ((UnityPlayerActivity) this).mUnityPlayer;
        if (unityPlayer == null) {
            Log.w("FreeFire", "UnityPlayer is null when setting generic motion event listener.");
            return;
        }
        try {
            unityPlayer.getClass().getMethod("SetGenericMotionEventListener", UnityPlayer.IGenericMotionEventListener.class).invoke(((UnityPlayerActivity) this).mUnityPlayer, obj);
        } catch (ClassNotFoundException unused) {
            Log.w("FreeFire", "UnityPlayer.IGenericMotionEventListener is not available.");
        } catch (NoSuchMethodException unused2) {
            Log.w("FreeFire", "UnityPlayer.SetGenericMotionEventListener is not available.");
        } catch (Throwable th) {
            Log.w("FreeFire", "Failed to call UnityPlayer.SetGenericMotionEventListener by reflection.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setSystemUiVisibility() {
        WindowInsetsController insetsController;
        int systemBars;
        WindowInsetsController insetsController2;
        try {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 < 30) {
                SYSTEM_UI_VISIBILITY = 1798 | Utils.CONTINUOUS_EVENT;
                View decorView = getWindow().getDecorView();
                getWindow().getDecorView().setSystemUiVisibility(SYSTEM_UI_VISIBILITY);
                decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.dts.freefireth.FFMainActivity.5
                    @Override // android.view.View.OnSystemUiVisibilityChangeListener
                    public void onSystemUiVisibilityChange(int i6) {
                        if ((i6 & 4) == 0) {
                            FFMainActivity.this.getWindow().getDecorView().setSystemUiVisibility(FFMainActivity.SYSTEM_UI_VISIBILITY);
                        }
                    }
                });
                return;
            }
            if (i5 >= 30) {
                getWindow().setDecorFitsSystemWindows(false);
                insetsController = getWindow().getInsetsController();
                systemBars = WindowInsets.Type.systemBars();
                insetsController.hide(systemBars);
                insetsController2 = getWindow().getInsetsController();
                insetsController2.setSystemBarsBehavior(2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void unwatchScreenshot() {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        try {
            if (this._ScreenshotContentObserver != null) {
                getContentResolver().unregisterContentObserver(this._ScreenshotContentObserver);
                this._ScreenshotContentObserver = null;
            }
            if (Build.VERSION.SDK_INT < 34 || (screenCaptureCallback = this._ScreenCaptureCallback) == null) {
                return;
            }
            unregisterScreenCaptureCallback(screenCaptureCallback);
            this._ScreenCaptureCallback = null;
        } catch (Throwable th) {
            Log.w("FreeFire", "unwatchScreenshot", th);
        }
    }

    private boolean usingFCM() {
        return true;
    }

    private void watchScreenshot() {
        if (Build.VERSION.SDK_INT < 34 || !this._UseScreenCaptureCallback) {
            _watchScreenshotByContentObserver();
        } else {
            _watchScreenshotByScreenCaptureCallback();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        _ClearSplashScreenListener();
        super/*android.app.Activity*/.finish();
    }

    public int getCurrentDisplayModeId() {
        Display.Mode[] supportedModes;
        float refreshRate;
        float currentRefreshRate = getCurrentRefreshRate();
        Display activityDisplay = getActivityDisplay();
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        supportedModes = activityDisplay.getSupportedModes();
        int i5 = 0;
        for (Display.Mode mode : supportedModes) {
            refreshRate = mode.getRefreshRate();
            if (Math.abs(currentRefreshRate - refreshRate) < 0.001f) {
                i5 = mode.getModeId();
            }
        }
        return i5;
    }

    public float getCurrentRefreshRate() {
        Display activityDisplay = getActivityDisplay();
        if (activityDisplay != null) {
            return activityDisplay.getRefreshRate();
        }
        return 0.0f;
    }

    @Override // androidx.lifecycle.r
    @NonNull
    public AbstractC0515k getLifecycle() {
        return this.lifecycleRegistry;
    }

    public int getSupportedModeCount() {
        Display.Mode[] supportedModes;
        Display activityDisplay = getActivityDisplay();
        if (Build.VERSION.SDK_INT < 23) {
            return 1;
        }
        supportedModes = activityDisplay.getSupportedModes();
        return supportedModes.length;
    }

    public int[] getSupportedRefreshRates() {
        Display.Mode[] supportedModes;
        Display.Mode mode;
        float refreshRate;
        int physicalWidth;
        int physicalWidth2;
        int physicalHeight;
        int physicalHeight2;
        float refreshRate2;
        try {
            Display activityDisplay = getActivityDisplay();
            if (Build.VERSION.SDK_INT >= 23) {
                supportedModes = activityDisplay.getSupportedModes();
                mode = activityDisplay.getMode();
                refreshRate = mode.getRefreshRate();
                int i5 = (int) refreshRate;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Display.Mode mode2 : supportedModes) {
                    physicalWidth = mode2.getPhysicalWidth();
                    physicalWidth2 = mode.getPhysicalWidth();
                    if (physicalWidth == physicalWidth2) {
                        physicalHeight = mode2.getPhysicalHeight();
                        physicalHeight2 = mode.getPhysicalHeight();
                        if (physicalHeight == physicalHeight2) {
                            refreshRate2 = mode2.getRefreshRate();
                            linkedHashSet.add(Integer.valueOf((int) refreshRate2));
                        }
                    }
                }
                if (linkedHashSet.size() >= 2 && linkedHashSet.size() <= 8) {
                    int size = linkedHashSet.size();
                    int[] iArr = new int[size];
                    Iterator it = linkedHashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        iArr[i6] = ((Integer) it.next()).intValue();
                        i6++;
                    }
                    Arrays.sort(iArr);
                    if (iArr[0] != i5) {
                        for (int i7 = 0; i7 < size; i7++) {
                            int i8 = iArr[i7];
                            if (i8 == i5) {
                                int i9 = iArr[0];
                                iArr[0] = i8;
                                iArr[i7] = i9;
                                return iArr;
                            }
                        }
                    }
                    return iArr;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getViewHeight() {
        return getWindow().getDecorView().getRootView().getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getViewWidth() {
        return getWindow().getDecorView().getRootView().getWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean hasPointerCapture() {
        boolean hasPointerCapture;
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        hasPointerCapture = getWindow().getDecorView().getRootView().hasPointerCapture();
        return hasPointerCapture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i5, int i6, Intent intent) {
        if (i5 == 4658) {
            C0802d.y(intent);
            return;
        }
        FFAPI.onActivityResult(i5, i6, intent);
        SdkUnity.onActivityResult(this, i5, i6, intent);
        WebViewManager.onActivityResult(i5, i6, intent);
        super/*android.app.Activity*/.onActivityResult(i5, i6, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.app.Activity*/.onAttachedToWindow();
        setSystemUiVisibility();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (WebViewManager.isShowingCustomView()) {
            return;
        }
        super/*android.app.Activity*/.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Gson gson = new Gson();
        ActivityConfiguration activityConfiguration = new ActivityConfiguration();
        activityConfiguration.screenWidthDp = configuration.screenWidthDp;
        activityConfiguration.screenHeightDp = configuration.screenHeightDp;
        activityConfiguration.smallestScreenWidthDp = configuration.smallestScreenWidthDp;
        activityConfiguration.densityDpi = configuration.densityDpi;
        FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onMainActivityConfigurationChanged", gson.toJson(activityConfiguration));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        UnityPlayer unityPlayer;
        FFAPI.onMainActivityCreate(this);
        if (usingFCM() && (unityPlayer = ((UnityPlayerActivity) this).mUnityPlayer) != null) {
            unityPlayer.quit();
            ((UnityPlayerActivity) this).mUnityPlayer = null;
        }
        super.onCreate(bundle);
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_CREATE);
        getWindow().getDecorView().getRootView().setFocusable(true);
        if (Build.VERSION.SDK_INT >= 31) {
            _SplashScreen_31();
        } else {
            _SplashScreen_Legacy();
        }
        String metaDataString = getMetaDataString("HwAcc");
        if (metaDataString != null && metaDataString.equalsIgnoreCase("on")) {
            getWindow().setFlags(16777216, 16777216);
        }
        WebViewManager.onActivityCreate(this);
        WebViewManager.setUnityMessenger(UnityMessenger.I());
        SdkUnity.setActivity(this);
        FFAPI.MetaDataGarenaAppId = com.beetalk.sdk.helper.t.h(this);
        handleIntent(getIntent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        _FFDestroying = true;
        WebViewManager.onActivityDestroy(this);
        BroadcastReceiver broadcastReceiver = this.watcherOfBattery;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
                this.watcherOfBattery = null;
            } catch (Exception e5) {
                Log.i("FreeFire", "@FFMainActivity.onDestroy(): battery: " + e5.getMessage(), e5);
            }
        }
        BroadcastReceiver broadcastReceiver2 = this.watcherOfWifi;
        if (broadcastReceiver2 != null) {
            try {
                unregisterReceiver(broadcastReceiver2);
                this.watcherOfWifi = null;
            } catch (Exception e6) {
                Log.i("FreeFire", "@FFMainActivity.onDestroy(): wifi: " + e6.getMessage(), e6);
            }
        }
        FFAPI.onMainActivityDestroy();
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_DESTROY);
        super.onDestroy();
    }

    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if ((i5 == 4 || i5 == 111) && WebViewManager.isShowingCustomView()) {
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }

    public boolean onKeyUp(int i5, KeyEvent keyEvent) {
        if ((i5 == 4 || i5 == 111) && WebViewManager.isShowingCustomView()) {
            return true;
        }
        return super.onKeyUp(i5, keyEvent);
    }

    public void onLowMemory() {
        if (FFAPI.getCanHandleLowMemory()) {
            super.onLowMemory();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (usingFCM()) {
            try {
                Intent intent2 = new Intent((Context) this, (Class<?>) MessageForwardingService.class);
                intent2.setAction("com.google.android.c2dm.intent.RECEIVE");
                intent2.putExtras(intent);
                intent2.setData(intent.getData());
                MessageForwardingService.a(this, intent2);
            } catch (Throwable th) {
                Log.e("FFMainActivity", "MsgFwdSvc.enqueueWork: " + th.getMessage(), th);
            }
        }
        handleIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super.onPause();
        WebViewManager.onActivityPause(this);
        FFAPI.onMainActivityPause();
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_PAUSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i5, @NonNull String[] strArr, @NonNull int[] iArr) {
        super/*android.app.Activity*/.onRequestPermissionsResult(i5, strArr, iArr);
        WebViewManager.onRequestPermissionsResult(i5, strArr, iArr);
        RequestPermissionResult requestPermissionResult = new RequestPermissionResult();
        requestPermissionResult.RequestCode = i5;
        for (int i6 = 0; i6 < strArr.length; i6++) {
            requestPermissionResult.Results.put(strArr[i6], Integer.valueOf(iArr[i6]));
        }
        FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onRequestPermissionsResult", new Gson().toJson(requestPermissionResult));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        FFAPI.onMainActivityResume();
        _ClearSplashScreenListener();
        super.onResume();
        if (FFAPI.SetSystemUIVisibilityOnResume) {
            setSystemUiVisibility();
        }
        WebViewManager.onActivityResume(this);
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_RESUME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super.onStart();
        watchScreenshot();
        WebViewManager.onActivityStart(this);
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_START);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super.onStop();
        unwatchScreenshot();
        WebViewManager.onActivityStop(this);
        this.lifecycleRegistry.i(AbstractC0515k.a.ON_STOP);
    }

    public void onTrimMemory(int i5) {
        if (FFAPI.getCanHandleLowMemory()) {
            super.onTrimMemory(i5);
        }
    }

    public void onWindowFocusChanged(boolean z5) {
        if (WebViewManager.ignoreActivityWindowFocusChanged()) {
            return;
        }
        super.onWindowFocusChanged(z5);
    }

    public void registerCapturedPointerListener() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this._CapturedPointerListener == null) {
                this._CapturedPointerListener = new CapturedPointerListener();
            }
            View unityGLView = getUnityGLView();
            if (unityGLView != null) {
                unityGLView.setOnCapturedPointerListener(this._CapturedPointerListener);
            }
        }
    }

    public void registerGenericMotionEventListener() {
        if (this._GenericMotionEventListener == null) {
            this._GenericMotionEventListener = createGenericMotionEventListenerProxy();
        }
        Object obj = this._GenericMotionEventListener;
        if (obj != null) {
            setGenericMotionEventListener(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void releasePointerCapture() {
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().getRootView().releasePointerCapture();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void requestPointerCapture() {
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().getRootView().requestFocus();
            getWindow().getDecorView().getRootView().requestPointerCapture();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setRefreshRate(float f5) {
        View unityGLView;
        Display.Mode[] supportedModes;
        Display.Mode mode;
        int i5;
        int physicalWidth;
        int physicalWidth2;
        int physicalHeight;
        int physicalHeight2;
        float refreshRate;
        try {
            unityGLView = getUnityGLView();
        } catch (Exception unused) {
        }
        if (!(unityGLView instanceof SurfaceView)) {
            Log.w("FreeFire", "UnityPlayer.GLView is not a SurfaceView when setting refresh rate.");
            return false;
        }
        Surface surface = ((SurfaceView) unityGLView).getHolder().getSurface();
        int i6 = Build.VERSION.SDK_INT;
        boolean z5 = true;
        if (i6 >= 30) {
            surface.setFrameRate(f5, 0);
            return true;
        }
        if (i6 >= 23) {
            final WindowManager.LayoutParams attributes = getWindow().getAttributes();
            Display activityDisplay = getActivityDisplay();
            if (activityDisplay == null) {
                return false;
            }
            supportedModes = activityDisplay.getSupportedModes();
            mode = activityDisplay.getMode();
            int length = supportedModes.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    i5 = 0;
                    z5 = false;
                    break;
                }
                Display.Mode mode2 = supportedModes[i7];
                physicalWidth = mode2.getPhysicalWidth();
                physicalWidth2 = mode.getPhysicalWidth();
                if (physicalWidth == physicalWidth2) {
                    physicalHeight = mode2.getPhysicalHeight();
                    physicalHeight2 = mode.getPhysicalHeight();
                    if (physicalHeight == physicalHeight2) {
                        refreshRate = mode2.getRefreshRate();
                        if (Math.abs(f5 - refreshRate) < 0.01d) {
                            i5 = mode2.getModeId();
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i7++;
            }
            if (i5 == 0) {
                return false;
            }
            attributes.preferredDisplayModeId = i5;
            runOnUiThread(new Runnable() { // from class: com.dts.freefireth.FFMainActivity.9
                @Override // java.lang.Runnable
                public void run() {
                    FFMainActivity.this.getWindow().setAttributes(attributes);
                }
            });
            return z5;
        }
        return false;
    }

    public void setUseScreenCaptureCallback(boolean z5) {
        this._UseScreenCaptureCallback = z5;
        if (Build.VERSION.SDK_INT >= 34) {
            unwatchScreenshot();
            watchScreenshot();
        }
    }

    public void unregisterCapturedPointerListener() {
        View unityGLView;
        if (Build.VERSION.SDK_INT < 26 || (unityGLView = getUnityGLView()) == null) {
            return;
        }
        unityGLView.setOnCapturedPointerListener(null);
    }

    public void unregisterGenericMotionEventListener() {
        setGenericMotionEventListener(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unwatchBattery() {
        BroadcastReceiver broadcastReceiver = this.watcherOfBattery;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
                this.watcherOfBattery = null;
            } catch (Exception e5) {
                Log.i("FreeFire", "@FFMainActivity.unwatchBattery(): " + e5.getMessage(), e5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unwatchWifi() {
        BroadcastReceiver broadcastReceiver = this.watcherOfWifi;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
                this.watcherOfWifi = null;
            } catch (Exception e5) {
                Log.i("FreeFire", "@FFMainActivity.unwatchWifi(): " + e5.getMessage(), e5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void watchBattery() {
        if (this.watcherOfBattery == null) {
            try {
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.dts.freefireth.FFMainActivity.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        FFAPI.updateBattery(intent);
                    }
                };
                this.watcherOfBattery = broadcastReceiver;
                registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void watchWifi() {
        if (this.watcherOfWifi == null) {
            try {
                this.watcherOfWifi = new BroadcastReceiver() { // from class: com.dts.freefireth.FFMainActivity.2
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        FFNetworkAPI.updateWifi(intent);
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
                intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                registerReceiver(this.watcherOfWifi, intentFilter);
            } catch (Exception unused) {
            }
        }
    }
}
