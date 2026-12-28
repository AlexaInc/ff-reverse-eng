package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class DekuContentProvider extends android.content.ContentProvider {
    private static final java.lang.String TAG = "DekuContentProvider";
    private com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager;

    @androidx.annotation.Keep
    public static final class Process0 extends com.google.android.play.deku.DekuContentProvider {
    }

    @androidx.annotation.Keep
    public static final class Process1 extends com.google.android.play.deku.DekuContentProvider {
    }

    @androidx.annotation.Keep
    public static final class Process2 extends com.google.android.play.deku.DekuContentProvider {
    }

    @androidx.annotation.Keep
    public static final class Process3 extends com.google.android.play.deku.DekuContentProvider {
    }

    @androidx.annotation.Keep
    public static final class Process4 extends com.google.android.play.deku.DekuContentProvider {
    }

    @androidx.annotation.Keep
    public static final class Process5 extends com.google.android.play.deku.DekuContentProvider {
    }

    @Override // android.content.ContentProvider
    public int delete(@androidx.annotation.NonNull android.net.Uri uri, @androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String[] strArr) {
        throw new java.lang.UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    @androidx.annotation.NonNull
    public java.lang.String getType(@androidx.annotation.NonNull android.net.Uri uri) {
        throw new java.lang.UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    @androidx.annotation.NonNull
    public android.net.Uri insert(@androidx.annotation.NonNull android.net.Uri uri, @androidx.annotation.NonNull android.content.ContentValues contentValues) {
        throw new java.lang.UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (android.os.Build.VERSION.SDK_INT < 33) {
            android.util.Log.i(TAG, "Deku is not supported on SDK < 33.");
            return true;
        }
        try {
            android.content.Context context = getContext();
            if (context == null) {
                android.util.Log.w(TAG, "context is null");
            } else {
                com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = new com.google.android.play.deku.DekuLifecycleManager(context);
                this.dekuLifecycleManager = dekuLifecycleManager;
                dekuLifecycleManager.initialize();
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, "onCreate failed.", th);
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @androidx.annotation.NonNull
    @android.annotation.SuppressLint({"LogConditional"})
    public android.database.Cursor query(@androidx.annotation.NonNull android.net.Uri uri, @androidx.annotation.NonNull java.lang.String[] strArr, @androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String[] strArr2, @androidx.annotation.NonNull java.lang.String str2) {
        android.util.Log.i(TAG, "Sidekick query: ".concat(java.lang.String.valueOf(uri)));
        try {
            com.google.android.play.deku.DekuLifecycleManager dekuLifecycleManager = this.dekuLifecycleManager;
            if (dekuLifecycleManager != null) {
                return dekuLifecycleManager.getExperimentDataCursor(uri, strArr);
            }
            android.util.Log.w(TAG, "dekuLifecycleManager is null");
            return null;
        } catch (java.lang.Throwable th) {
            android.util.Log.e(TAG, "Failed to query experiment info", th);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(@androidx.annotation.NonNull android.net.Uri uri, @androidx.annotation.NonNull android.content.ContentValues contentValues, @androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String[] strArr) {
        throw new java.lang.UnsupportedOperationException("Not supported");
    }
}
