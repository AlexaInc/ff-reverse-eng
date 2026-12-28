package com.garena.opsysext.media;

import android.app.WallpaperManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.garena.opsysext.media.WallpaperMgr;
import com.unity3d.player.UnityPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class WallpaperWorker extends Worker {
    public WallpaperWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private void q(final long j5, final String str, final String str2) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: T2.k
            @Override // java.lang.Runnable
            public final void run() {
                WallpaperMgr.onSetWallpaper(j5, str, str2);
            }
        });
    }

    private boolean r(long j5, String str, int i5) {
        InputStream fileInputStream;
        try {
        } catch (Exception e5) {
            Log.e("SetWallpaperWorker", "setWallpaperInternal failed", e5);
            q(j5, str, e5.getMessage());
            return false;
        }
        if (UnityPlayer.currentActivity == null) {
            q(j5, str, "UnityPlayer.currentActivity is null");
            return false;
        }
        InputStream inputStream = null;
        try {
            if (str.startsWith("content://")) {
                Uri parse = Uri.parse(str);
                if (parse == null) {
                    q(j5, str, "uri is null");
                    return false;
                }
                fileInputStream = UnityPlayer.currentActivity.getContentResolver().openInputStream(parse);
            } else {
                File file = new File(str);
                if (!file.exists()) {
                    q(j5, str, "file not exists");
                    return false;
                }
                if (!file.canRead()) {
                    q(j5, str, "file not readable");
                    return false;
                }
                fileInputStream = new FileInputStream(file);
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (fileInputStream == null) {
                q(j5, str, "input stream is null");
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                        return false;
                    } catch (Exception e6) {
                        Log.w("SetWallpaperWorker", "Failed to close input stream", e6);
                    }
                }
                return false;
            }
            WallpaperManager wallpaperManager = WallpaperManager.getInstance(UnityPlayer.currentActivity);
            if (Build.VERSION.SDK_INT >= 24) {
                wallpaperManager.setStream(fileInputStream, null, true, i5);
            } else {
                wallpaperManager.setStream(fileInputStream);
            }
            q(j5, str, "");
            try {
                fileInputStream.close();
                return true;
            } catch (Exception e7) {
                Log.w("SetWallpaperWorker", "Failed to close input stream", e7);
                return true;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = fileInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e8) {
                    Log.w("SetWallpaperWorker", "Failed to close input stream", e8);
                }
            }
            throw th;
        }
        Log.e("SetWallpaperWorker", "setWallpaperInternal failed", e5);
        q(j5, str, e5.getMessage());
        return false;
    }

    @Override // androidx.work.Worker
    public c.a n() {
        boolean z5 = true;
        try {
            int c5 = e().c("work_type", 0);
            Log.d("SetWallpaperWorker", "WallpaperWorker started: work type = " + c5);
            if (c5 != 1) {
                Log.d("SetWallpaperWorker", "WallpaperWorker.doWork: unknown type: " + c5);
            } else {
                String f5 = e().f("resource");
                int c6 = e().c("target", 0);
                long e5 = e().e("id", 0L);
                Log.d("SetWallpaperWorker", String.format("WallpaperWorker.doWork: set: id = %d, res = %s, target = %d", Long.valueOf(e5), f5, Integer.valueOf(c6)));
                z5 = r(e5, f5, c6);
            }
            return z5 ? c.a.c() : c.a.a();
        } catch (Exception e6) {
            Log.e("SetWallpaperWorker", "WallpaperWorker failed", e6);
            return c.a.a();
        }
    }
}
