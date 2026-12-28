package com.google.androidgamesdk;

import W4.d;
import android.app.Activity;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SwappyDisplayManager implements DisplayManager.DisplayListener {
    private Activity mActivity;
    private long mCookie;
    private Display.Mode mCurrentMode;
    private d mLooper;
    private WindowManager mWindowManager;
    private final String LOG_TAG = "SwappyDisplayManager";
    private final boolean DEBUG = false;
    private final long ONE_MS_IN_NS = 1000000;
    private final long ONE_S_IN_NS = 1000000000;

    public SwappyDisplayManager(long j5, Activity activity) {
        Object systemService;
        Display.Mode mode;
        Object systemService2;
        String string;
        try {
            Bundle bundle = activity.getPackageManager().getActivityInfo(activity.getIntent().getComponent(), 128).metaData;
            if (bundle != null && (string = bundle.getString("android.app.lib_name")) != null) {
                System.loadLibrary(string);
            }
        } catch (Throwable th) {
            Log.e("SwappyDisplayManager", th.getMessage());
        }
        this.mCookie = j5;
        this.mActivity = activity;
        systemService = activity.getSystemService(WindowManager.class);
        WindowManager windowManager = (WindowManager) systemService;
        this.mWindowManager = windowManager;
        Display defaultDisplay = windowManager.getDefaultDisplay();
        mode = defaultDisplay.getMode();
        this.mCurrentMode = mode;
        updateSupportedRefreshRates(defaultDisplay);
        systemService2 = this.mActivity.getSystemService(DisplayManager.class);
        DisplayManager displayManager = (DisplayManager) systemService2;
        synchronized (this) {
            d dVar = new d();
            this.mLooper = dVar;
            dVar.start();
            displayManager.registerDisplayListener(this, this.mLooper.f3320a);
        }
    }

    private boolean modeMatchesCurrentResolution(Display.Mode mode) {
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

    private native void nOnRefreshPeriodChanged(long j5, long j6, long j7, long j8);

    private native void nSetSupportedRefreshPeriods(long j5, long[] jArr, int[] iArr);

    private void updateSupportedRefreshRates(Display display) {
        Display.Mode[] supportedModes;
        float refreshRate;
        int modeId;
        supportedModes = display.getSupportedModes();
        int i5 = 0;
        for (Display.Mode mode : supportedModes) {
            if (modeMatchesCurrentResolution(mode)) {
                i5++;
            }
        }
        long[] jArr = new long[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        for (int i7 = 0; i7 < supportedModes.length; i7++) {
            if (modeMatchesCurrentResolution(supportedModes[i7])) {
                refreshRate = supportedModes[i7].getRefreshRate();
                jArr[i6] = (long) (1.0E9f / refreshRate);
                modeId = supportedModes[i7].getModeId();
                iArr[i6] = modeId;
                i6++;
            }
        }
        nSetSupportedRefreshPeriods(this.mCookie, jArr, iArr);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i5) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i5) {
        Throwable th;
        Display.Mode mode;
        int physicalWidth;
        int physicalWidth2;
        int physicalHeight;
        int physicalHeight2;
        float refreshRate;
        synchronized (this) {
            try {
                try {
                    Display defaultDisplay = this.mWindowManager.getDefaultDisplay();
                    float refreshRate2 = defaultDisplay.getRefreshRate();
                    mode = defaultDisplay.getMode();
                    physicalWidth = mode.getPhysicalWidth();
                    physicalWidth2 = this.mCurrentMode.getPhysicalWidth();
                    boolean z5 = physicalWidth != physicalWidth2;
                    physicalHeight = mode.getPhysicalHeight();
                    physicalHeight2 = this.mCurrentMode.getPhysicalHeight();
                    boolean z6 = z5 | (physicalHeight != physicalHeight2);
                    refreshRate = this.mCurrentMode.getRefreshRate();
                    boolean z7 = refreshRate2 != refreshRate;
                    this.mCurrentMode = mode;
                    if (z6) {
                        try {
                            updateSupportedRefreshRates(defaultDisplay);
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    if (z7) {
                        long j5 = (long) (1.0E9f / refreshRate2);
                        nOnRefreshPeriodChanged(this.mCookie, j5, defaultDisplay.getAppVsyncOffsetNanos(), j5 - (this.mWindowManager.getDefaultDisplay().getPresentationDeadlineNanos() - 1000000));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i5) {
    }

    public void setPreferredDisplayModeId(int i5) {
        this.mActivity.runOnUiThread(new a(this, i5));
    }

    public void terminate() {
        this.mLooper.f3320a.getLooper().quit();
    }
}
