package com.garena.opsysext.media;

import P0.EnumC0288i;
import P0.M;
import P0.x;
import android.app.Activity;
import android.app.WallpaperManager;
import android.os.Build;
import android.util.Log;
import androidx.work.b;
import com.garena.opsysext.media.WallpaperMgr;
import com.unity3d.player.UnityPlayer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class WallpaperMgr {
    private static final String LOG_TAG = "WallpaperMgr";
    private static IWallpaperMgrCallback _Callback;
    private static ThreadPoolExecutor _Executor = new ThreadPoolExecutor(0, 4, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static /* synthetic */ void a(long j5, String str, int i5) {
        if (UnityPlayer.currentActivity == null) {
            IWallpaperMgrCallback iWallpaperMgrCallback = _Callback;
            if (iWallpaperMgrCallback != null) {
                iWallpaperMgrCallback.onSetWallpaper(j5, str, "UnityPlayer.currentActivity is null");
                return;
            }
            return;
        }
        try {
            String str2 = "WallPaperMgr.setWallpaper_" + j5;
            M.e(UnityPlayer.currentActivity).c(str2, EnumC0288i.REPLACE, (x) ((x.a) new x.a(WallpaperWorker.class).i(new b.a().f("work_type", 1).g("id", j5).h("resource", str).f("target", i5).a())).a());
            Log.d(LOG_TAG, "Wallpaper work enqueued: " + str2);
        } catch (Throwable th) {
            IWallpaperMgrCallback iWallpaperMgrCallback2 = _Callback;
            if (iWallpaperMgrCallback2 != null) {
                iWallpaperMgrCallback2.onSetWallpaper(j5, str, th.getMessage());
            }
        }
    }

    public static boolean isSetWallpaperAllowed() {
        boolean isSetWallpaperAllowed;
        if (!isSupported() || Build.VERSION.SDK_INT < 24) {
            return false;
        }
        isSetWallpaperAllowed = WallpaperManager.getInstance(UnityPlayer.currentActivity).isSetWallpaperAllowed();
        return isSetWallpaperAllowed;
    }

    public static boolean isSupported() {
        Activity activity;
        boolean isWallpaperSupported;
        if (Build.VERSION.SDK_INT < 23 || (activity = UnityPlayer.currentActivity) == null) {
            return false;
        }
        isWallpaperSupported = WallpaperManager.getInstance(activity).isWallpaperSupported();
        return isWallpaperSupported;
    }

    public static void onSetWallpaper(long j5, String str, String str2) {
        IWallpaperMgrCallback iWallpaperMgrCallback = _Callback;
        if (iWallpaperMgrCallback != null) {
            iWallpaperMgrCallback.onSetWallpaper(j5, str, str2);
        }
    }

    public static void setCallback(IWallpaperMgrCallback iWallpaperMgrCallback) {
        _Callback = iWallpaperMgrCallback;
    }

    public static String setWallpaper(final long j5, final String str, final int i5) {
        if (!isSupported()) {
            return "not supported";
        }
        if (!isSetWallpaperAllowed()) {
            return "not allowed";
        }
        if (_Callback == null) {
            return "no callback";
        }
        if (str == null || str.isEmpty()) {
            return "invalid parameter: resource";
        }
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            _Executor.execute(new Runnable() { // from class: T2.i
                @Override // java.lang.Runnable
                public final void run() {
                    WallpaperMgr.a(j5, str, i5);
                }
            });
            return "";
        }
        return "invalid parameter: target = " + i5;
    }
}
