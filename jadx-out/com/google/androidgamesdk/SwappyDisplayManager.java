package com.google.androidgamesdk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SwappyDisplayManager implements android.hardware.display.DisplayManager.DisplayListener {
    private android.app.Activity mActivity;
    private long mCookie;
    private android.view.Display.Mode mCurrentMode;
    private W4.d mLooper;
    private android.view.WindowManager mWindowManager;
    private final java.lang.String LOG_TAG = "SwappyDisplayManager";
    private final boolean DEBUG = false;
    private final long ONE_MS_IN_NS = 1000000;
    private final long ONE_S_IN_NS = 1000000000;

    public SwappyDisplayManager(long j9, android.app.Activity activity) {
        java.lang.Object systemService;
        android.view.Display.Mode mode;
        java.lang.Object systemService2;
        java.lang.String string;
        try {
            android.os.Bundle bundle = activity.getPackageManager().getActivityInfo(activity.getIntent().getComponent(), 128).metaData;
            if (bundle != null && (string = bundle.getString("android.app.lib_name")) != null) {
                java.lang.System.loadLibrary(string);
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.e("SwappyDisplayManager", th.getMessage());
        }
        this.mCookie = j9;
        this.mActivity = activity;
        systemService = activity.getSystemService(android.view.WindowManager.class);
        android.view.WindowManager windowManager = (android.view.WindowManager) systemService;
        this.mWindowManager = windowManager;
        android.view.Display defaultDisplay = windowManager.getDefaultDisplay();
        mode = defaultDisplay.getMode();
        this.mCurrentMode = mode;
        updateSupportedRefreshRates(defaultDisplay);
        systemService2 = this.mActivity.getSystemService(android.hardware.display.DisplayManager.class);
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) systemService2;
        synchronized (this) {
            W4.d dVar = new W4.d();
            this.mLooper = dVar;
            dVar.start();
            displayManager.registerDisplayListener(this, this.mLooper.f5464a);
        }
    }

    private boolean modeMatchesCurrentResolution(android.view.Display.Mode mode) {
        int physicalHeight;
        int physicalHeight2;
        int physicalWidth;
        int physicalWidth2;
        physicalHeight = mode.getPhysicalHeight();
        physicalHeight2 = this.mCurrentMode.getPhysicalHeight();
        if (physicalHeight != physicalHeight2) {
            return false;
        }
        physicalWidth = mode.getPhysicalWidth();
        physicalWidth2 = this.mCurrentMode.getPhysicalWidth();
        return physicalWidth == physicalWidth2;
    }

    private native void nOnRefreshPeriodChanged(long j9, long j10, long j11, long j12);

    private native void nSetSupportedRefreshPeriods(long j9, long[] jArr, int[] iArr);

    private void updateSupportedRefreshRates(android.view.Display display) {
        android.view.Display.Mode[] supportedModes;
        float refreshRate;
        int modeId;
        supportedModes = display.getSupportedModes();
        int i9 = 0;
        for (android.view.Display.Mode mode : supportedModes) {
            if (modeMatchesCurrentResolution(mode)) {
                i9++;
            }
        }
        long[] jArr = new long[i9];
        int[] iArr = new int[i9];
        int i10 = 0;
        for (int i11 = 0; i11 < supportedModes.length; i11++) {
            if (modeMatchesCurrentResolution(supportedModes[i11])) {
                refreshRate = supportedModes[i11].getRefreshRate();
                jArr[i10] = (long) (1.0E9f / refreshRate);
                modeId = supportedModes[i11].getModeId();
                iArr[i10] = modeId;
                i10++;
            }
        }
        nSetSupportedRefreshPeriods(this.mCookie, jArr, iArr);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i9) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i9) {
        java.lang.Throwable th;
        android.view.Display.Mode mode;
        int physicalWidth;
        int physicalWidth2;
        int physicalHeight;
        int physicalHeight2;
        float refreshRate;
        synchronized (this) {
            try {
                try {
                    android.view.Display defaultDisplay = this.mWindowManager.getDefaultDisplay();
                    float refreshRate2 = defaultDisplay.getRefreshRate();
                    mode = defaultDisplay.getMode();
                    physicalWidth = mode.getPhysicalWidth();
                    physicalWidth2 = this.mCurrentMode.getPhysicalWidth();
                    boolean z9 = physicalWidth != physicalWidth2;
                    physicalHeight = mode.getPhysicalHeight();
                    physicalHeight2 = this.mCurrentMode.getPhysicalHeight();
                    boolean z10 = z9 | (physicalHeight != physicalHeight2);
                    refreshRate = this.mCurrentMode.getRefreshRate();
                    boolean z11 = refreshRate2 != refreshRate;
                    this.mCurrentMode = mode;
                    if (z10) {
                        try {
                            updateSupportedRefreshRates(defaultDisplay);
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    if (z11) {
                        long j9 = (long) (1.0E9f / refreshRate2);
                        nOnRefreshPeriodChanged(this.mCookie, j9, defaultDisplay.getAppVsyncOffsetNanos(), j9 - (this.mWindowManager.getDefaultDisplay().getPresentationDeadlineNanos() - 1000000));
                    }
                } catch (java.lang.Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i9) {
    }

    public void setPreferredDisplayModeId(int i9) {
        this.mActivity.runOnUiThread(new com.google.androidgamesdk.a(this, i9));
    }

    public void terminate() {
        this.mLooper.f5464a.getLooper().quit();
    }
}
