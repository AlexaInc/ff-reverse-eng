package com.google.android.play.deku;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class DekuContentProvider extends ContentProvider {
    private static final String TAG = "DekuContentProvider";
    private DekuLifecycleManager dekuLifecycleManager;

    @Keep
    public static final class Process0 extends DekuContentProvider {
    }

    @Keep
    public static final class Process1 extends DekuContentProvider {
    }

    @Keep
    public static final class Process2 extends DekuContentProvider {
    }

    @Keep
    public static final class Process3 extends DekuContentProvider {
    }

    @Keep
    public static final class Process4 extends DekuContentProvider {
    }

    @Keep
    public static final class Process5 extends DekuContentProvider {
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @NonNull String str, @NonNull String[] strArr) {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    @NonNull
    public String getType(@NonNull Uri uri) {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    @NonNull
    public Uri insert(@NonNull Uri uri, @NonNull ContentValues contentValues) {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (Build.VERSION.SDK_INT < 33) {
            Log.i(TAG, "Deku is not supported on SDK < 33.");
            return true;
        }
        try {
            Context context = getContext();
            if (context == null) {
                Log.w(TAG, "context is null");
            } else {
                DekuLifecycleManager dekuLifecycleManager = new DekuLifecycleManager(context);
                this.dekuLifecycleManager = dekuLifecycleManager;
                dekuLifecycleManager.initialize();
            }
        } catch (Throwable th) {
            Log.w(TAG, "onCreate failed.", th);
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @NonNull
    @SuppressLint({"LogConditional"})
    public Cursor query(@NonNull Uri uri, @NonNull String[] strArr, @NonNull String str, @NonNull String[] strArr2, @NonNull String str2) {
        Log.i(TAG, "Sidekick query: ".concat(String.valueOf(uri)));
        try {
            DekuLifecycleManager dekuLifecycleManager = this.dekuLifecycleManager;
            if (dekuLifecycleManager != null) {
                return dekuLifecycleManager.getExperimentDataCursor(uri, strArr);
            }
            Log.w(TAG, "dekuLifecycleManager is null");
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "Failed to query experiment info", th);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @NonNull ContentValues contentValues, @NonNull String str, @NonNull String[] strArr) {
        throw new UnsupportedOperationException("Not supported");
    }
}
