package com.dts.freefireth;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Environment;
import android.os.Handler;
import android.os.Process;
import android.os.StatFs;
import android.provider.MediaStore;
import android.system.Os;
import android.system.OsConstants;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.AbstractC0471b;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.dts.freefireth.network.FFNetworkAPI;
import com.dts.freefireth.variant.FreeFireBuildVariant;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.gson.Gson;
import com.unity3d.player.UnityPlayerActivity;
import j$.util.DesugarCollections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import k.AbstractC1674a;
import o3.C2257a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFAPI {
    private static Gson GsonInstance = null;
    private static final String IN_APP_REVIEW_CALLBACK = "onInAppReviewCallback";
    public static final String LOG_TAG = "FreeFire";
    public static FFMainActivity MainActivity = null;
    public static String MetaDataGarenaAppId = null;
    private static final String ON_GET_ADVERTISING_ID = "onGetAdvertisingId";
    private static final String ON_GET_INSTALL_REFERRER = "onGetInstallReferrer";
    private static final String ON_SELECTED_IMAGE_FROM_ALBUM = "OnSelectedImageFromAlbum";
    private static final Hashtable<String, String> PermissionRationales;
    public static final int REQUEST_CODE_SELECT_IMAGE_FROM_ALBUM = 67136091;
    public static final int REQUEST_CODE_SEND_INTENT = 6615207;
    public static String UnitySendMessageGameObjectName;
    private static boolean canHandleLowMemroy;
    private static boolean shouldReportBattery;
    private static final ExecutorService JAVA_MEMORY_EXECUTOR = Executors.newSingleThreadExecutor();
    public static int BatteryStatus = 1;
    public static float BatteryLevel = -1.0f;
    public static String OpenedByUrl = "";
    public static int OpenedByNotifyType = -1;
    public static HashMap<String, String> OpenedWithParams = new HashMap<>();
    private static final Object _InstallReferrerLock = new Object();
    private static volatile boolean _InstallReferrerRequesting = false;
    private static boolean _PendingSelectImageFromAlbum = false;
    private static DisplayManager.DisplayListener _DisplayListener = null;
    private static long _MainActivityCreateTimeMS = 0;
    private static long _MainActivityTotalPausedTimeMS = 0;
    private static long _MainActivityPauseTimeMS = 0;
    static volatile boolean SetSystemUIVisibilityOnResume = false;

    public static class ComponentCheckResult {
        public static final int ComponentNotFound = -2;
        public static final int Error = 0;
        public static final int Found = 1;
        public static final int PackageNotFound = -1;
    }

    public static class ComponentType {
        public static final int Activity = 0;
        public static final int Provider = 3;
        public static final int Receiver = 2;
        public static final int Service = 1;
    }

    public interface IJavaGCCallback {
        void onJavaGCCompleted();
    }

    private static class JavaMemoryInfo {
        public long freeBytes;
        public long headroomBytes;
        public int largeMemoryClassMB;
        public long maxBytes;
        public int memoryClassMB;
        public boolean success;
        public long systemAvailBytes;
        public boolean systemLowMemory;
        public long systemThresholdBytes;
        public long totalBytes;
        public long usedBytes;

        private JavaMemoryInfo() {
        }
    }

    private static class ProcessMemoryInfo {
        public int dalvikPrivateDirty;
        public int dalvikPss;
        public int dalvikSharedDirty;
        public int nativePrivateDirty;
        public int nativePss;
        public int nativeSharedDirty;
        public int otherPrivateDirty;
        public int otherPss;
        public int otherSharedDirty;
        public int totalPrivateClean;
        public int totalPrivateDirty;
        public int totalPss;
        public int totalSharedClean;
        public int totalSharedDirty;
        public int totalSwappablePss;

        private ProcessMemoryInfo() {
        }
    }

    static {
        Hashtable<String, String> hashtable = new Hashtable<>();
        PermissionRationales = hashtable;
        hashtable.put("android.permission.READ_EXTERNAL_STORAGE", "permission_rationale_external_storage");
        hashtable.put("android.permission.WRITE_EXTERNAL_STORAGE", "permission_rationale_external_storage");
        hashtable.put("android.permission.READ_PHONE_STATE", "permission_rationale_phone_state");
        hashtable.put("android.permission.RECORD_AUDIO", "permission_rationale_record_audio");
        hashtable.put("android.permission.BLUETOOTH_CONNECT", "permission_rationale_bluetooth_connect");
        hashtable.put("android.permission.POST_NOTIFICATIONS", "permission_rationale_post_notifications");
        hashtable.put("android.permission.CAMERA", "permission_rationale_camera");
        hashtable.put("android.permission.ACCESS_COARSE_LOCATION", "permission_rationale_location");
        hashtable.put("android.permission.READ_CALENDAR", "permission_rationale_calendar");
        hashtable.put("android.permission.WRITE_CALENDAR", "permission_rationale_calendar");
        canHandleLowMemroy = false;
        shouldReportBattery = false;
    }

    public static boolean IsGooglePlayServicesAvailable() {
        try {
            return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(MainActivity) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    static int R(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str2, str, FreeFireBuildVariant.GetPackageName());
    }

    static int R_drawable(Context context, String str) {
        return R(context, "drawable", str);
    }

    static int R_string(Context context, String str) {
        return R(context, "string", str);
    }

    static String R_string_toString(Context context, String str) {
        return R_toString(context, R_string(context, str));
    }

    static String R_toString(Context context, int i5) {
        return context.getResources().getString(i5);
    }

    public static /* synthetic */ void a(com.google.android.play.core.review.b bVar, Task task) {
        if (task.isSuccessful()) {
            bVar.a(MainActivity, (ReviewInfo) task.getResult()).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: com.dts.freefireth.FFAPI.15
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(@NonNull Task<Void> task2) {
                    if (task2.isSuccessful()) {
                        FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, FFAPI.IN_APP_REVIEW_CALLBACK, FFAPI.gson().toJson(new InAppReviewResult()));
                        return;
                    }
                    InAppReviewResult inAppReviewResult = new InAppReviewResult();
                    inAppReviewResult.LaunchFailure = true;
                    if (task2.getException() != null) {
                        inAppReviewResult.ExceptionType = task2.getException().getClass().getCanonicalName();
                        inAppReviewResult.ExceptionMessage = task2.getException().getMessage();
                    }
                    FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, FFAPI.IN_APP_REVIEW_CALLBACK, FFAPI.gson().toJson(inAppReviewResult));
                }
            });
            return;
        }
        InAppReviewResult inAppReviewResult = new InAppReviewResult();
        inAppReviewResult.RequestFailure = true;
        if (task.getException() != null) {
            inAppReviewResult.ExceptionType = task.getException().getClass().getCanonicalName();
            inAppReviewResult.ExceptionMessage = task.getException().getMessage();
        }
        FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, IN_APP_REVIEW_CALLBACK, gson().toJson(inAppReviewResult));
    }

    public static void cacheFcmRmtMsgs(boolean z5) {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return;
        }
        FFFirebaseMessagingService.cacheRmtMsg(unityPlayerActivity, z5);
    }

    public static String canOpenUrl(String str) {
        Uri parse;
        ComponentName resolveActivity;
        if (str != null) {
            try {
                return (str.length() <= 0 || MainActivity == null || (parse = Uri.parse(str)) == null || (resolveActivity = new Intent("android.intent.action.VIEW", parse).resolveActivity(MainActivity.getPackageManager())) == null) ? "" : resolveActivity.flattenToString();
            } catch (Exception e5) {
                Log.w(LOG_TAG, String.format("canOpenUrl: %s", str), e5);
            }
        }
        return "";
    }

    public static boolean checkFileExists(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean checkPackageName(String str) {
        PackageManager packageManager = MainActivity.getApplicationContext().getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        return (launchIntentForPackage == null || packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) ? false : true;
    }

    public static int checkPermission(String str) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 23) {
            return 0;
        }
        if (i5 >= 31 || !"android.permission.BLUETOOTH_CONNECT".equals(str)) {
            return androidx.core.content.b.a(MainActivity, str);
        }
        return 0;
    }

    public static void clearOpenedWith() {
        OpenedWithParams.clear();
        OpenedByNotifyType = -1;
        OpenedByUrl = "";
    }

    public static String convertFilePathToUri(String str, String str2) {
        Uri uriForFile = androidx.core.content.d.getUriForFile(MainActivity, str2, new File(str));
        return uriForFile == null ? "" : uriForFile.toString();
    }

    public static String copyStringFromClipboard() {
        ClipData primaryClip;
        CharSequence text;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) MainActivity.getSystemService("clipboard");
            if (clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() > 0) {
                for (int i5 = 0; i5 < primaryClip.getItemCount(); i5++) {
                    ClipData.Item itemAt = primaryClip.getItemAt(i5);
                    if (itemAt != null && (text = itemAt.getText()) != null && text.length() > 0) {
                        return text.toString();
                    }
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static void copyStringToClipboard(String str, String str2) {
        try {
            ((ClipboardManager) MainActivity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
        } catch (Exception unused) {
        }
    }

    public static void doInAppReview() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return;
        }
        final com.google.android.play.core.review.b a5 = com.google.android.play.core.review.c.a(unityPlayerActivity);
        a5.b().addOnCompleteListener(new OnCompleteListener() { // from class: com.dts.freefireth.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                FFAPI.a(com.google.android.play.core.review.b.this, task);
            }
        });
    }

    public static void getAdvertisingId() {
        if (!isAdvertisingIdProviderAvailable()) {
            GetAdvertisingIdResult getAdvertisingIdResult = new GetAdvertisingIdResult();
            getAdvertisingIdResult.Exception = "!FFAPI.isAdvertisingIdProviderAvailable()";
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, ON_GET_ADVERTISING_ID, gson().toJson(getAdvertisingIdResult));
            return;
        }
        try {
            final Y4.d a5 = AbstractC1674a.a(MainActivity.getApplicationContext());
            a5.a(new Runnable() { // from class: com.dts.freefireth.FFAPI.14
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        k.c cVar = (k.c) Y4.d.this.get();
                        GetAdvertisingIdResult getAdvertisingIdResult2 = new GetAdvertisingIdResult();
                        getAdvertisingIdResult2.AdvertisingId = cVar.b();
                        getAdvertisingIdResult2.ProviderPackageName = cVar.c();
                        getAdvertisingIdResult2.IsLimitAdTrackingEnabled = cVar.d();
                        FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, FFAPI.ON_GET_ADVERTISING_ID, FFAPI.gson().toJson(getAdvertisingIdResult2));
                    } catch (Exception e5) {
                        GetAdvertisingIdResult getAdvertisingIdResult3 = new GetAdvertisingIdResult();
                        getAdvertisingIdResult3.Exception = e5.getMessage();
                        FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, FFAPI.ON_GET_ADVERTISING_ID, FFAPI.gson().toJson(getAdvertisingIdResult3));
                    }
                }
            }, androidx.core.content.b.i(MainActivity));
        } catch (Exception e5) {
            GetAdvertisingIdResult getAdvertisingIdResult2 = new GetAdvertisingIdResult();
            getAdvertisingIdResult2.Exception = e5.getMessage();
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, ON_GET_ADVERTISING_ID, gson().toJson(getAdvertisingIdResult2));
        }
    }

    public static int getAndroidManifestMetaData_Int(String str, String str2) {
        Bundle bundle;
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = unityPlayerActivity.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt(str2, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static String getAndroidManifestMetaData_String(String str, String str2) {
        Bundle bundle;
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return "";
        }
        try {
            ApplicationInfo applicationInfo = unityPlayerActivity.getPackageManager().getApplicationInfo(str, 128);
            return (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? "" : bundle.getString(str2);
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static float getAppMemory() {
        try {
            return ((ActivityManager) MainActivity.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPrivateDirty() / 1024.0f;
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    public static float getAvailMemory() {
        try {
            ((ActivityManager) MainActivity.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
            return r1.availMem / 1024;
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    public static long getAvailbleStorageByPath(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    public static float getBatteryLevel() {
        return BatteryLevel;
    }

    public static String getBuildVariantPackageName() {
        return FreeFireBuildVariant.GetPackageName();
    }

    public static int getBuild_VERSION_SDK_INT() {
        return Build.VERSION.SDK_INT;
    }

    public static String getCacheDir() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        return unityPlayerActivity == null ? "" : unityPlayerActivity.getCacheDir().getAbsolutePath();
    }

    public static String getCachedFcmRmtMsgs() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return null;
        }
        return FFFirebaseMessagingService.getCachedMessagesString(unityPlayerActivity);
    }

    public static boolean getCanHandleLowMemory() {
        return canHandleLowMemroy;
    }

    public static String[] getCodecsForMediaFormat_MimeType(String str, boolean z5, boolean z6) {
        String str2 = str == null ? "" : str;
        ArrayList arrayList = new ArrayList();
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        if (z6) {
            nativeLog(String.format("@FFAPI.supportMediaFormat_MimeType: infos: %s", codecInfos != null ? Integer.valueOf(codecInfos.length) : "null"));
        }
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (z5 == mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                if (z6) {
                    nativeLog(String.format("@FFAPI.supportMediaFormat_MimeType: info: %s supports %s types", mediaCodecInfo.getName(), Integer.valueOf(mediaCodecInfo.getSupportedTypes().length)));
                }
                for (String str3 : supportedTypes) {
                    if (z6) {
                        nativeLog(String.format("@FFAPI.supportMediaFormat_MimeType: type: %s", str3));
                    }
                    if (str2.equals("") || str3.equals(str2)) {
                        arrayList.add(mediaCodecInfo.getName());
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String getCpuArchitecture() {
        try {
            return System.getProperty("os.arch");
        } catch (Exception unused) {
            return "";
        }
    }

    public static long getCpuCurrentFrequency(int i5) {
        return readSystemFileAsLong("/sys/devices/system/cpu/cpu" + i5 + "/cpufreq/scaling_cur_freq");
    }

    public static long getCpuMaxFrequency(int i5) {
        return readSystemFileAsLong("/sys/devices/system/cpu/cpu" + i5 + "/cpufreq/cpuinfo_max_freq");
    }

    public static long getCpuMinFrequency(int i5) {
        return readSystemFileAsLong("/sys/devices/system/cpu/cpu" + i5 + "/cpufreq/cpuinfo_min_freq");
    }

    public static int getCpus() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int getCurrentDisplayModeId() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return 0;
        }
        return fFMainActivity.getCurrentDisplayModeId();
    }

    public static float getCurrentRefreshRate() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return 0.0f;
        }
        return fFMainActivity.getCurrentRefreshRate();
    }

    public static String getDefaultDisplayRealMetrics() {
        if (MainActivity == null) {
            return "";
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        MainActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return gson().toJson(displayMetrics);
    }

    public static String getDisplayCutout() {
        return gson().toJson(DisplayCutoutAPI.GetDisplayCutout());
    }

    public static String getExternalStorageDeviceSpace() {
        try {
            File file = new File(MainActivity.getExternalFilesDir(null).toString());
            StorageDeviceSpace storageDeviceSpace = new StorageDeviceSpace();
            storageDeviceSpace.Free = file.getFreeSpace();
            storageDeviceSpace.Total = file.getTotalSpace();
            return gson().toJson(storageDeviceSpace);
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static String getGoogleAdvertisingId() {
        if (MainActivity == null) {
            return "";
        }
        GetAdvertisingIdResult getAdvertisingIdResult = new GetAdvertisingIdResult();
        try {
            C2257a.C0243a a5 = C2257a.a(MainActivity);
            getAdvertisingIdResult.AdvertisingId = a5.a();
            getAdvertisingIdResult.IsLimitAdTrackingEnabled = a5.b();
        } catch (Exception e5) {
            getAdvertisingIdResult.Exception = e5.getMessage();
        }
        return gson().toJson(getAdvertisingIdResult);
    }

    public static void getInstallReferrer() {
        UnityPlayerActivity unityPlayerActivity;
        synchronized (_InstallReferrerLock) {
            try {
                GetInstallReferrerResult getInstallReferrerResult = null;
                if (MainActivity == null) {
                    GetInstallReferrerResult getInstallReferrerResult2 = new GetInstallReferrerResult();
                    getInstallReferrerResult2.Exception = "MainActivity is null";
                    getInstallReferrerResult = getInstallReferrerResult2;
                    unityPlayerActivity = null;
                } else {
                    if (_InstallReferrerRequesting) {
                        return;
                    }
                    _InstallReferrerRequesting = true;
                    unityPlayerActivity = MainActivity;
                }
                if (getInstallReferrerResult != null) {
                    sendInstallReferrerResult(getInstallReferrerResult);
                    return;
                }
                final InstallReferrerClient build = InstallReferrerClient.newBuilder(unityPlayerActivity.getApplicationContext()).build();
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                try {
                    build.startConnection(new InstallReferrerStateListener() { // from class: com.dts.freefireth.FFAPI.12
                        @Override // com.android.installreferrer.api.InstallReferrerStateListener
                        public void onInstallReferrerServiceDisconnected() {
                            boolean z5 = false;
                            if (atomicBoolean.compareAndSet(false, true)) {
                                synchronized (FFAPI._InstallReferrerLock) {
                                    try {
                                        if (FFAPI._InstallReferrerRequesting) {
                                            boolean unused = FFAPI._InstallReferrerRequesting = false;
                                            z5 = true;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (z5) {
                                    GetInstallReferrerResult getInstallReferrerResult3 = new GetInstallReferrerResult();
                                    getInstallReferrerResult3.Exception = "InstallReferrer service disconnected";
                                    try {
                                        build.endConnection();
                                    } catch (Exception unused2) {
                                    }
                                    FFAPI.sendInstallReferrerResult(getInstallReferrerResult3);
                                }
                            }
                        }

                        @Override // com.android.installreferrer.api.InstallReferrerStateListener
                        public void onInstallReferrerSetupFinished(int i5) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                GetInstallReferrerResult getInstallReferrerResult3 = new GetInstallReferrerResult();
                                getInstallReferrerResult3.ResponseCode = i5;
                                try {
                                    try {
                                        if (i5 == 0) {
                                            ReferrerDetails installReferrer = build.getInstallReferrer();
                                            if (installReferrer != null) {
                                                getInstallReferrerResult3.InstallReferrer = installReferrer.getInstallReferrer();
                                                getInstallReferrerResult3.ReferrerClickTimeSeconds = installReferrer.getReferrerClickTimestampSeconds();
                                                getInstallReferrerResult3.AppInstallTimeSeconds = installReferrer.getInstallBeginTimestampSeconds();
                                                getInstallReferrerResult3.InstantExperienceLaunched = installReferrer.getGooglePlayInstantParam();
                                            }
                                        } else {
                                            getInstallReferrerResult3.Exception = "InstallReferrer response code: " + i5;
                                        }
                                        synchronized (FFAPI._InstallReferrerLock) {
                                            boolean unused = FFAPI._InstallReferrerRequesting = false;
                                        }
                                    } catch (Throwable th) {
                                        synchronized (FFAPI._InstallReferrerLock) {
                                            boolean unused2 = FFAPI._InstallReferrerRequesting = false;
                                            try {
                                                build.endConnection();
                                            } catch (Exception unused3) {
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Exception e5) {
                                    getInstallReferrerResult3.Exception = e5.getMessage();
                                    Log.w(FFAPI.LOG_TAG, "@FFAPI.getInstallReferrer()", e5);
                                    synchronized (FFAPI._InstallReferrerLock) {
                                        boolean unused4 = FFAPI._InstallReferrerRequesting = false;
                                    }
                                }
                                try {
                                    build.endConnection();
                                } catch (Exception unused5) {
                                }
                                FFAPI.sendInstallReferrerResult(getInstallReferrerResult3);
                            }
                        }
                    });
                } catch (Exception e5) {
                    synchronized (_InstallReferrerLock) {
                        _InstallReferrerRequesting = false;
                        GetInstallReferrerResult getInstallReferrerResult3 = new GetInstallReferrerResult();
                        getInstallReferrerResult3.Exception = e5.getMessage();
                        Log.w(LOG_TAG, "@FFAPI.getInstallReferrer()", e5);
                        try {
                            build.endConnection();
                        } catch (Exception unused) {
                        }
                        sendInstallReferrerResult(getInstallReferrerResult3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String getInternalStorageAbsolutePath() {
        try {
            UnityPlayerActivity unityPlayerActivity = MainActivity;
            return unityPlayerActivity != null ? unityPlayerActivity.getApplicationContext().getFilesDir().getAbsolutePath() : "";
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static String getInternalStorageDeviceSpace() {
        try {
            File file = new File(MainActivity.getApplicationContext().getFilesDir().getAbsolutePath());
            StorageDeviceSpace storageDeviceSpace = new StorageDeviceSpace();
            storageDeviceSpace.Free = file.getFreeSpace();
            storageDeviceSpace.Total = file.getTotalSpace();
            return gson().toJson(storageDeviceSpace);
        } catch (Error | Exception unused) {
            return "";
        }
    }

    public static String getJavaMemoryInfo() {
        JavaMemoryInfo javaMemoryInfo = new JavaMemoryInfo();
        try {
            Runtime runtime = Runtime.getRuntime();
            javaMemoryInfo.maxBytes = runtime.maxMemory();
            javaMemoryInfo.totalBytes = runtime.totalMemory();
            long freeMemory = runtime.freeMemory();
            javaMemoryInfo.freeBytes = freeMemory;
            long max = Math.max(0L, javaMemoryInfo.totalBytes - freeMemory);
            javaMemoryInfo.usedBytes = max;
            javaMemoryInfo.headroomBytes = Math.max(0L, javaMemoryInfo.maxBytes - max);
            ActivityManager activityManager = (ActivityManager) MainActivity.getSystemService("activity");
            if (activityManager != null) {
                javaMemoryInfo.memoryClassMB = activityManager.getMemoryClass();
                javaMemoryInfo.largeMemoryClassMB = activityManager.getLargeMemoryClass();
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                javaMemoryInfo.systemAvailBytes = memoryInfo.availMem;
                javaMemoryInfo.systemThresholdBytes = memoryInfo.threshold;
                javaMemoryInfo.systemLowMemory = memoryInfo.lowMemory;
            }
            javaMemoryInfo.success = true;
        } catch (Throwable th) {
            Log.w(LOG_TAG, "getJavaMemoryInfo failed", th);
        }
        return gson().toJson(javaMemoryInfo);
    }

    public static float getLowMemoryThreshold() {
        try {
            ((ActivityManager) MainActivity.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
            return r1.threshold / 1024;
        } catch (Exception unused) {
            return -1.0f;
        }
    }

    public static long getMainActivityTotalPausedTime_MS() {
        return _MainActivityPauseTimeMS == 0 ? _MainActivityTotalPausedTimeMS : _MainActivityTotalPausedTimeMS + ((System.nanoTime() / 1000000) - _MainActivityPauseTimeMS);
    }

    public static String getMemoryInfo() {
        try {
            ActivityManager activityManager = (ActivityManager) MainActivity.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return gson().toJson(memoryInfo);
        } catch (Exception unused) {
            return "";
        }
    }

    public static long[] getMemoryInfo_1() {
        try {
            ActivityManager activityManager = (ActivityManager) MainActivity.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return new long[]{memoryInfo.availMem, memoryInfo.lowMemory ? 1L : 0L, memoryInfo.threshold, memoryInfo.totalMem};
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getNativeDir() {
        try {
            return MainActivity.getApplicationContext().getPackageResourcePath();
        } catch (Exception e5) {
            Log.w(LOG_TAG, "@FFAPI.getNativeDir(): " + e5.getMessage());
            return "";
        }
    }

    public static String getNativeLibraryDir() {
        try {
            return MainActivity.getApplicationInfo().nativeLibraryDir;
        } catch (Exception e5) {
            Log.w(LOG_TAG, "@FFAPI.getNativeLibraryDir(): " + e5.getMessage());
            return "";
        }
    }

    public static int getNativeThreadId() {
        return Process.myTid();
    }

    public static String getNetworkOperatorName() {
        TelephonyManager telephonyManager = (TelephonyManager) MainActivity.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
    }

    public static String getOpenedWith() {
        OpenedWith openedWith = new OpenedWith();
        openedWith.Params = OpenedWithParams;
        openedWith.NotifyType = OpenedByNotifyType;
        openedWith.Url = OpenedByUrl;
        return gson().toJson(openedWith);
    }

    public static long getPageSize() {
        try {
            return Os.sysconf(OsConstants._SC_PAGE_SIZE);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String getProcessMemoryInfo() {
        try {
            Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) MainActivity.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()});
            ProcessMemoryInfo processMemoryInfo2 = new ProcessMemoryInfo();
            Debug.MemoryInfo memoryInfo = processMemoryInfo[0];
            processMemoryInfo2.dalvikPrivateDirty = memoryInfo.dalvikPrivateDirty;
            processMemoryInfo2.dalvikPss = memoryInfo.dalvikPss;
            processMemoryInfo2.dalvikSharedDirty = memoryInfo.dalvikSharedDirty;
            processMemoryInfo2.nativePrivateDirty = memoryInfo.nativePrivateDirty;
            processMemoryInfo2.nativePss = memoryInfo.nativePss;
            processMemoryInfo2.nativeSharedDirty = memoryInfo.nativeSharedDirty;
            processMemoryInfo2.otherPrivateDirty = memoryInfo.otherPrivateDirty;
            processMemoryInfo2.otherPss = memoryInfo.otherPss;
            processMemoryInfo2.otherSharedDirty = memoryInfo.otherSharedDirty;
            processMemoryInfo2.totalPrivateDirty = memoryInfo.getTotalPrivateDirty();
            processMemoryInfo2.totalPss = processMemoryInfo[0].getTotalPss();
            processMemoryInfo2.totalSharedDirty = processMemoryInfo[0].getTotalSharedDirty();
            processMemoryInfo2.totalPrivateClean = processMemoryInfo[0].getTotalPrivateClean();
            processMemoryInfo2.totalSharedClean = processMemoryInfo[0].getTotalSharedClean();
            processMemoryInfo2.totalSwappablePss = processMemoryInfo[0].getTotalSwappablePss();
            return gson().toJson(processMemoryInfo2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static long getSDCardAvailStorage() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public static long getSDCardTotalStorage() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public static byte[] getSignature() {
        PackageManager packageManager;
        PackageInfo packageInfo;
        Signature[] signatureArr;
        try {
            UnityPlayerActivity unityPlayerActivity = MainActivity;
            if (unityPlayerActivity != null && (packageManager = unityPlayerActivity.getPackageManager()) != null && (packageInfo = packageManager.getPackageInfo(FreeFireBuildVariant.GetPackageName(), 64)) != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0) {
                return signatureArr[0].toByteArray();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getString(String str, String str2, String[] strArr) {
        String[] strArr2;
        try {
            Class<?> loadClass = MainActivity.getApplicationContext().getClassLoader().loadClass(str);
            Method method = loadClass.getMethod(str2, String.class);
            if (strArr != null) {
                strArr2 = new String[strArr.length];
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    strArr2[i5] = strArr[i5];
                }
            } else {
                strArr2 = null;
            }
            return (String) method.invoke(loadClass, strArr2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getSupportedModeCount() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return 0;
        }
        return fFMainActivity.getSupportedModeCount();
    }

    public static int[] getSupportedRefreshRates() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return null;
        }
        return fFMainActivity.getSupportedRefreshRates();
    }

    public static long getSystemInnerAvailStorage() {
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long getSystemInnerTotalStorage() {
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String getSystemProperty(String str) {
        return getString("android.os.SystemProperties", "get", new String[]{str});
    }

    public static long getTimeSinceMainActivityCreate_MS() {
        if (_MainActivityCreateTimeMS == 0) {
            return 0L;
        }
        return (System.nanoTime() / 1000000) - _MainActivityCreateTimeMS;
    }

    public static long getTotalStorageByPath(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public static void gotoApplicationDetailsSettings() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", MainActivity.getPackageName(), null));
        MainActivity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Gson gson() {
        if (GsonInstance == null) {
            GsonInstance = new Gson();
        }
        return GsonInstance;
    }

    public static boolean hasDisplayCutout() {
        return DisplayCutoutAPI.HasDisplayCutout();
    }

    public static boolean hasSystemFeature(String str) {
        if (str != null) {
            try {
                if (str.length() > 0 && MainActivity != null && !FFMainActivity.FFDestroying()) {
                    return MainActivity.getPackageManager().hasSystemFeature(str);
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean isAdvertisingIdProviderAvailable() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return false;
        }
        try {
            return AbstractC1674a.d(unityPlayerActivity);
        } catch (Throwable th) {
            Log.e(LOG_TAG, "@FFAPI.isAdIdProviderAvailable", th);
            return false;
        }
    }

    public static boolean isBatteryCharging() {
        return BatteryStatus == 2;
    }

    public static int isComponentAvailableInPackage(String str, String str2, int i5) {
        ComponentInfo[] componentInfoArr;
        if (str == null || str2 == null) {
            return 0;
        }
        PackageManager packageManager = MainActivity.getPackageManager();
        try {
            if (i5 == 0) {
                componentInfoArr = packageManager.getPackageInfo(str, 1).activities;
            } else if (i5 == 1) {
                componentInfoArr = packageManager.getPackageInfo(str, 4).services;
            } else if (i5 == 2) {
                componentInfoArr = packageManager.getPackageInfo(str, 2).receivers;
            } else {
                if (i5 != 3) {
                    return 0;
                }
                componentInfoArr = packageManager.getPackageInfo(str, 8).providers;
            }
            if (componentInfoArr == null) {
                return -2;
            }
            for (ComponentInfo componentInfo : componentInfoArr) {
                if (str2.equals(componentInfo.name)) {
                    return 1;
                }
            }
            return -2;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        } catch (RuntimeException unused2) {
            return 0;
        }
    }

    public static boolean isDebuggable() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        return (unityPlayerActivity == null || (unityPlayerActivity.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isMainActivityUsable(FFMainActivity fFMainActivity) {
        return (fFMainActivity == 0 || fFMainActivity.isFinishing() || fFMainActivity.isDestroyed()) ? false : true;
    }

    public static int isPackageInstalled(String str) {
        if (str == null) {
            return 0;
        }
        try {
            MainActivity.getPackageManager().getPackageInfo(str, 128);
            return 1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        } catch (RuntimeException unused2) {
            return 0;
        }
    }

    public static void nativeLog(String str) {
        Log.i(LOG_TAG, str);
    }

    public static void onActivityResult(int i5, int i6, Intent intent) {
        if (i5 == 6615207) {
            onSentIntent(i6, intent);
        } else if (i5 == 67136091 && _PendingSelectImageFromAlbum) {
            _PendingSelectImageFromAlbum = false;
            onSelectedImageFromAlbum(i6, intent);
        }
    }

    public static void onMainActivityCreate(FFMainActivity fFMainActivity) {
        if (_MainActivityCreateTimeMS == 0) {
            _MainActivityCreateTimeMS = System.nanoTime() / 1000000;
        }
        MainActivity = fFMainActivity;
        FFNetworkAPI.I().SetMainActivity(fFMainActivity);
        _DisplayListener = new DisplayManager.DisplayListener() { // from class: com.dts.freefireth.FFAPI.2
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int i5) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int i5) {
                FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onMainActivityDisplayChanged", "");
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int i5) {
            }
        };
        ((DisplayManager) MainActivity.getSystemService("display")).registerDisplayListener(_DisplayListener, new Handler(MainActivity.getMainLooper()));
    }

    public static void onMainActivityDestroy() {
        ((DisplayManager) MainActivity.getSystemService("display")).unregisterDisplayListener(_DisplayListener);
        MainActivity = null;
    }

    public static void onMainActivityPause() {
        _MainActivityPauseTimeMS = System.nanoTime() / 1000000;
    }

    public static void onMainActivityResume() {
        long j5 = _MainActivityPauseTimeMS;
        if (j5 > 0) {
            _MainActivityPauseTimeMS = 0L;
            _MainActivityTotalPausedTimeMS += Math.max(0L, (System.nanoTime() / 1000000) - j5);
        }
    }

    private static void onSelectedImageFromAlbum(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, ON_SELECTED_IMAGE_FROM_ALBUM, "");
            return;
        }
        final Uri data = intent.getData();
        if (data == null) {
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, ON_SELECTED_IMAGE_FROM_ALBUM, "");
            return;
        }
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        newSingleThreadExecutor.execute(new Runnable() { // from class: com.dts.freefireth.FFAPI.3
            @Override // java.lang.Runnable
            public void run() {
                FFAPI.processSelectedImageInBackground(data);
            }
        });
        newSingleThreadExecutor.shutdown();
    }

    private static void onSentIntent(int i5, Intent intent) {
        FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, "OnSentIntent", "");
    }

    public static boolean openUrlWithPackage(String str, String str2) {
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            if (str2 != null && str2.length() > 0) {
                intent.setPackage(str2);
            }
            MainActivity.startActivity(intent);
            return true;
        } catch (Exception e5) {
            Log.w(LOG_TAG, e5);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void processSelectedImageInBackground(android.net.Uri r5) {
        /*
            java.lang.System.currentTimeMillis()
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L8a
            r1 = 28
            r2 = 0
            if (r0 < r1) goto L1e
            com.dts.freefireth.FFMainActivity r0 = com.dts.freefireth.FFAPI.MainActivity     // Catch: java.io.IOException -> L19 java.lang.Exception -> L8a
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.io.IOException -> L19 java.lang.Exception -> L8a
            android.graphics.ImageDecoder$Source r5 = com.beetalk.sdk.plugin.impl.vk.h.a(r0, r5)     // Catch: java.io.IOException -> L19 java.lang.Exception -> L8a
            android.graphics.Bitmap r5 = com.beetalk.sdk.plugin.impl.vk.i.a(r5)     // Catch: java.io.IOException -> L19 java.lang.Exception -> L8a
            goto L2e
        L19:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Exception -> L8a
            goto L2d
        L1e:
            com.dts.freefireth.FFMainActivity r0 = com.dts.freefireth.FFAPI.MainActivity     // Catch: java.io.IOException -> L29 java.lang.Exception -> L8a
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.io.IOException -> L29 java.lang.Exception -> L8a
            android.graphics.Bitmap r5 = android.provider.MediaStore.Images.Media.getBitmap(r0, r5)     // Catch: java.io.IOException -> L29 java.lang.Exception -> L8a
            goto L2e
        L29:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Exception -> L8a
        L2d:
            r5 = r2
        L2e:
            java.lang.String r0 = ""
            if (r5 == 0) goto L78
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L8a
            com.dts.freefireth.FFMainActivity r3 = com.dts.freefireth.FFAPI.MainActivity     // Catch: java.lang.Exception -> L8a
            java.io.File r3 = r3.getExternalFilesDir(r2)     // Catch: java.lang.Exception -> L8a
            java.lang.String r4 = "selected_temp.png"
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L8a
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L62
            r4 = 0
            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L62
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L5f
            r4 = 100
            r5.compress(r2, r4, r3)     // Catch: java.lang.Throwable -> L5f
            r3.flush()     // Catch: java.lang.Throwable -> L5f
            r3.close()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L5f
            r3.close()     // Catch: java.io.IOException -> L5a java.lang.Exception -> L8a
            goto L78
        L5a:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Exception -> L8a
            goto L78
        L5f:
            r5 = move-exception
            r2 = r3
            goto L63
        L62:
            r5 = move-exception
        L63:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.io.IOException -> L5a java.lang.Exception -> L8a
            goto L78
        L6c:
            r5 = move-exception
            if (r2 == 0) goto L77
            r2.close()     // Catch: java.io.IOException -> L73 java.lang.Exception -> L8a
            goto L77
        L73:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Exception -> L8a
        L77:
            throw r5     // Catch: java.lang.Exception -> L8a
        L78:
            android.os.Handler r5 = new android.os.Handler     // Catch: java.lang.Exception -> L8a
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> L8a
            r5.<init>(r1)     // Catch: java.lang.Exception -> L8a
            com.dts.freefireth.FFAPI$4 r1 = new com.dts.freefireth.FFAPI$4     // Catch: java.lang.Exception -> L8a
            r1.<init>()     // Catch: java.lang.Exception -> L8a
            r5.post(r1)     // Catch: java.lang.Exception -> L8a
            goto L9f
        L8a:
            r5 = move-exception
            r5.printStackTrace()
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r5.<init>(r0)
            com.dts.freefireth.FFAPI$5 r0 = new com.dts.freefireth.FFAPI$5
            r0.<init>()
            r5.post(r0)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dts.freefireth.FFAPI.processSelectedImageInBackground(android.net.Uri):void");
    }

    public static String readProc(String str) {
        String str2 = "[EXCEPTION]";
        int myPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + myPid + "/" + str));
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append("\n");
                        } catch (IOException e5) {
                            e = e5;
                            bufferedReader = bufferedReader2;
                            sb.append("[EXCEPTION]");
                            sb.append(e.getClass().getName());
                            sb.append(": ");
                            sb.append(e.getMessage());
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    sb.append(str2);
                                    sb.append(e6.getClass().getName());
                                    sb.append(": ");
                                    sb.append(e6.getMessage());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException e7) {
                    sb.append("[EXCEPTION]");
                    str2 = e7.getClass().getName();
                    sb.append(str2);
                    sb.append(": ");
                    sb.append(e7.getMessage());
                }
            } catch (IOException e8) {
                e = e8;
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static long readSystemFileAsLong(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            long parseLong = Long.parseLong(randomAccessFile.readLine());
            randomAccessFile.close();
            return parseLong;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String readSystemProc(String str) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + str));
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append("\n");
                        } catch (IOException e5) {
                            e = e5;
                            bufferedReader = bufferedReader2;
                            sb.append("[EXCEPTION]");
                            sb.append(e.getClass().getName());
                            sb.append(": ");
                            sb.append(e.getMessage());
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    sb.append("[EXCEPTION]");
                                    sb.append(e6.getClass().getName());
                                    sb.append(": ");
                                    sb.append(e6.getMessage());
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            sb.append("[EXCEPTION]");
            sb.append(e8.getClass().getName());
            sb.append(": ");
            sb.append(e8.getMessage());
        }
        return sb.toString();
    }

    public static boolean relaunch(final long j5) {
        final AlarmManager alarmManager;
        try {
            UnityPlayerActivity unityPlayerActivity = MainActivity;
            if (unityPlayerActivity == null || unityPlayerActivity.getPackageManager() == null || (alarmManager = (AlarmManager) MainActivity.getSystemService("alarm")) == null) {
                return false;
            }
            MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.FFAPI.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            Intent intent = FFAPI.MainActivity.getIntent();
                            alarmManager.set(1, System.currentTimeMillis() + j5, Build.VERSION.SDK_INT >= 23 ? PendingIntent.getActivity(FFAPI.MainActivity, 0, intent, 67108864) : PendingIntent.getActivity(FFAPI.MainActivity, 0, intent, 0));
                            FFMainActivity fFMainActivity = FFAPI.MainActivity;
                            if (fFMainActivity != null) {
                                fFMainActivity.finish();
                            }
                        } catch (Exception e5) {
                            Log.w(FFAPI.LOG_TAG, "@FFAPI.scheduleLaunch() relaunching: ", e5);
                            FFMainActivity fFMainActivity2 = FFAPI.MainActivity;
                            if (fFMainActivity2 != null) {
                                fFMainActivity2.finish();
                            }
                        }
                    } catch (Throwable th) {
                        FFMainActivity fFMainActivity3 = FFAPI.MainActivity;
                        if (fFMainActivity3 != null) {
                            fFMainActivity3.finish();
                        }
                        throw th;
                    }
                }
            });
            return true;
        } catch (Exception e5) {
            Log.w(LOG_TAG, "@FFAPI.scheduleLaunch()", e5);
            return false;
        }
    }

    public static void requestPermissions(String[] strArr, int i5) {
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC0471b.v(MainActivity, strArr, i5);
            return;
        }
        RequestPermissionResult requestPermissionResult = new RequestPermissionResult();
        requestPermissionResult.RequestCode = i5;
        for (String str : strArr) {
            requestPermissionResult.Results.put(str, 0);
        }
        FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, "onRequestPermissionsResult", new Gson().toJson(requestPermissionResult));
    }

    public static void runJavaGCAsync(final IJavaGCCallback iJavaGCCallback) {
        JAVA_MEMORY_EXECUTOR.execute(new Runnable() { // from class: com.dts.freefireth.FFAPI.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Runtime.getRuntime().gc();
                } catch (Throwable th) {
                    Log.w(FFAPI.LOG_TAG, "runJavaGCAsync failed", th);
                }
                IJavaGCCallback iJavaGCCallback2 = IJavaGCCallback.this;
                if (iJavaGCCallback2 == null) {
                    return;
                }
                try {
                    iJavaGCCallback2.onJavaGCCompleted();
                } catch (Throwable th2) {
                    Log.w(FFAPI.LOG_TAG, "runJavaGCAsync callback failed", th2);
                }
            }
        });
    }

    public static void selectImageFromAlbum() {
        if (MainActivity == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        if (intent.resolveActivity(MainActivity.getPackageManager()) == null) {
            onSelectedImageFromAlbum(0, null);
        } else {
            _PendingSelectImageFromAlbum = true;
            MainActivity.startActivityForResult(intent, REQUEST_CODE_SELECT_IMAGE_FROM_ALBUM);
        }
    }

    public static void selectImageFromAlbumLegacy() {
        if (MainActivity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        _PendingSelectImageFromAlbum = true;
        MainActivity.startActivityForResult(Intent.createChooser(intent, null), REQUEST_CODE_SELECT_IMAGE_FROM_ALBUM);
    }

    public static void sendBroadcast(final String str, final String str2, final String str3) {
        MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.FFAPI.10
            @Override // java.lang.Runnable
            public void run() {
                Set<Map.Entry> bridge_synchronizedSet;
                Intent intent = new Intent();
                intent.setAction(str2);
                String str4 = str;
                if (str4 != null && str4.length() > 0) {
                    intent.setPackage(str);
                }
                String str5 = str3;
                if (str5 != null && str5.length() > 0) {
                    try {
                        Hashtable hashtable = (Hashtable) FFAPI.gson().fromJson(str3, new Hashtable(0).getClass());
                        if (hashtable != null) {
                            bridge_synchronizedSet = DesugarCollections.bridge_synchronizedSet(hashtable.entrySet(), hashtable);
                            for (Map.Entry entry : bridge_synchronizedSet) {
                                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                    } catch (Exception e5) {
                        Log.w(FFAPI.LOG_TAG, "@FFAPI.sendBroadcast() exception while parsing JSON: " + e5.getMessage() + ": " + str3);
                    }
                }
                FFAPI.MainActivity.sendBroadcast(intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendInstallReferrerResult(GetInstallReferrerResult getInstallReferrerResult) {
        if (MainActivity == null) {
            return;
        }
        final String json = gson().toJson(getInstallReferrerResult);
        MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.FFAPI.13
            @Override // java.lang.Runnable
            public void run() {
                FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, FFAPI.ON_GET_INSTALL_REFERRER, json);
            }
        });
    }

    public static boolean sendIntent(String str, String str2, String str3, boolean z5, String str4, String str5, String str6, String str7) {
        String str8;
        Hashtable hashtable = new Hashtable();
        if (str7 != null && str7.length() > 0) {
            hashtable = (Hashtable) gson().fromJson(str7, hashtable.getClass());
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str2);
        if (z5) {
            Uri parse = Uri.parse(str4);
            intent.putExtra(str3, parse);
            intent.setClipData(ClipData.newUri(MainActivity.getContentResolver(), str, parse));
            intent.addFlags(1);
        } else {
            intent.putExtra(str3, str4);
        }
        if (str5 == null || str5.length() <= 0) {
            Intent createChooser = Intent.createChooser(intent, str);
            createChooser.setFlags(createChooser.getFlags() | 268435456);
            if (createChooser.resolveActivity(MainActivity.getPackageManager()) == null) {
                return false;
            }
            MainActivity.startActivityForResult(createChooser, REQUEST_CODE_SEND_INTENT);
            return true;
        }
        if (str6 == null || str6.length() <= 0) {
            intent.setPackage(str5);
        } else {
            intent.setComponent(new ComponentName(str5, str6));
        }
        if (hashtable != null) {
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                String str9 = (String) keys.nextElement();
                intent.putExtra(str9, (String) hashtable.get(str9));
            }
        }
        try {
            List<ResolveInfo> queryIntentActivities = MainActivity.getPackageManager().queryIntentActivities(intent, 0);
            if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                if (z5) {
                    Uri parse2 = Uri.parse(str4);
                    Iterator<ResolveInfo> it = queryIntentActivities.iterator();
                    while (it.hasNext()) {
                        ActivityInfo activityInfo = it.next().activityInfo;
                        if (activityInfo != null && (str8 = activityInfo.packageName) != null) {
                            MainActivity.grantUriPermission(str8, parse2, 1);
                        }
                    }
                }
                MainActivity.startActivityForResult(intent, REQUEST_CODE_SEND_INTENT);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void setCanHandleLowMemory(boolean z5) {
        canHandleLowMemroy = z5;
    }

    public static void setDebugDisplayCutout(boolean z5) {
        DisplayCutoutAPI.SetDebug(z5);
    }

    public static boolean setRefreshRate(float f5) {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return false;
        }
        return fFMainActivity.setRefreshRate(f5);
    }

    public static void setSystemUIVisibilityOnResume(boolean z5) {
        SetSystemUIVisibilityOnResume = z5;
    }

    public static void setUnitySendMessageGameObjectName(String str) {
        UnitySendMessageGameObjectName = str;
        FFNetworkAPI.I().SetUnityHandler(str);
    }

    public static void setUseScreenCaptureCallback(boolean z5) {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity != null) {
            fFMainActivity.setUseScreenCaptureCallback(z5);
        }
    }

    public static boolean shouldShowRequestPermissionRationale(String str) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 23) {
            return false;
        }
        if (i5 >= 31 || !"android.permission.BLUETOOTH_CONNECT".equals(str)) {
            return AbstractC0471b.w(MainActivity, str);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, com.dts.freefireth.FFMainActivity] */
    public static void showAlertDialog(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        final ?? r12 = MainActivity;
        if (isMainActivityUsable(r12)) {
            r12.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.FFAPI.6
                @Override // java.lang.Runnable
                public void run() {
                    FFMainActivity fFMainActivity = FFAPI.MainActivity;
                    FFMainActivity fFMainActivity2 = FFMainActivity.this;
                    if (fFMainActivity == fFMainActivity2 && FFAPI.isMainActivityUsable(fFMainActivity2)) {
                        FFAPI.showAlertDialogOnUiThread(FFMainActivity.this, str, str2, str3, str4, str5, str6);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void showAlertDialogOnUiThread(FFMainActivity fFMainActivity, String str, String str2, String str3, String str4, String str5, final String str6) {
        AlertDialog.Builder builder = new AlertDialog.Builder(fFMainActivity);
        if (str != null && str.length() > 0) {
            builder.setTitle(str);
        }
        if (str2 != null && str2.length() > 0) {
            builder.setMessage(str2);
        }
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        if (str3 != null && str3.length() > 0) {
            builder.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: com.dts.freefireth.FFAPI.7
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i5) {
                    FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onAlertDialogPositiveButtonClick", "" + str6);
                }
            });
        }
        if (str4 != null && str4.length() > 0) {
            builder.setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: com.dts.freefireth.FFAPI.8
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i5) {
                    FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onAlertDialogNegativeButtonClick", "" + str6);
                }
            });
        }
        if (str5 != null && str5.length() > 0) {
            builder.setNeutralButton(str5, new DialogInterface.OnClickListener() { // from class: com.dts.freefireth.FFAPI.9
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i5) {
                    FFMainActivity.FFSendToUnity(FFAPI.UnitySendMessageGameObjectName, "onAlertDialogNeutralButtonClick", "" + str6);
                }
            });
        }
        builder.setCancelable(false);
        builder.show();
    }

    public static void showGotoApplicationDetailsSettingsAlertDialog(String str, String str2, boolean z5) {
        String str3;
        if (!z5) {
            showAlertDialog(R_string_toString(MainActivity, "permission_goto_application_details_settings_title"), R_string_toString(MainActivity, "permission_goto_application_details_settings_or_later"), R_string_toString(MainActivity, "permission_goto_application_details_settings_or_later_yes"), R_string_toString(MainActivity, "permission_goto_application_details_settings_or_later_no"), null, str2);
            return;
        }
        try {
            PermissionInfo permissionInfo = MainActivity.getPackageManager().getPermissionInfo(str, 0);
            str3 = Build.VERSION.SDK_INT >= 29 ? permissionInfo.loadLabel(MainActivity.getPackageManager()).toString() : MainActivity.getPackageManager().getPermissionGroupInfo(permissionInfo.group, 0).loadLabel(MainActivity.getPackageManager()).toString();
        } catch (Exception unused) {
            str3 = "?";
        }
        showAlertDialog(R_string_toString(MainActivity, "permission_goto_application_details_settings_title"), String.format(R_string_toString(MainActivity, "permission_goto_application_details_settings"), str3), R_string_toString(MainActivity, "permission_goto_application_details_settings_yes"), R_string_toString(MainActivity, "permission_goto_application_details_settings_no"), null, str2);
    }

    public static void showRequestPermissionRationaleAlertDialog(String str, boolean z5, String str2, boolean z6) {
        Hashtable<String, String> hashtable = PermissionRationales;
        if (!hashtable.containsKey(str)) {
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, "onAlertDialogNegativeButtonClick", "" + str2);
        }
        if (z6) {
            showAlertDialog(R_string_toString(MainActivity, "permission_rationale_title"), R_string_toString(MainActivity, hashtable.get(str)), R_string_toString(MainActivity, z5 ? "permission_rationale_critical_yes" : "permission_rationale_trivial_yes"), R_string_toString(MainActivity, z5 ? "permission_rationale_critical_no" : "permission_rationale_trivial_no"), null, str2);
        } else {
            showAlertDialog(R_string_toString(MainActivity, "permission_rationale_title"), R_string_toString(MainActivity, hashtable.get(str)), R_string_toString(MainActivity, "permission_rationale_neutral"), null, null, str2);
        }
    }

    public static void showRequestPermissionRationalesAlertDialog(String str) {
        showAlertDialog(R_string_toString(MainActivity, "permission_rationale_title"), R_string_toString(MainActivity, "permission_rationales"), R_string_toString(MainActivity, "permission_rationale_neutral"), null, null, str);
    }

    public static void toggleBatteryReport(boolean z5) {
        shouldReportBattery = z5;
    }

    public static void unwatchBattery() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        try {
            fFMainActivity.unwatchBattery();
        } catch (Throwable th) {
            Log.w(LOG_TAG, "@FFAPI.unwatchBattery()", th);
        }
    }

    public static void unwatchWifi() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        try {
            fFMainActivity.unwatchWifi();
        } catch (Throwable th) {
            Log.w(LOG_TAG, "@FFAPI.unwatchWifi()", th);
        }
    }

    static void updateBattery(Intent intent) {
        BatteryStatus = intent.getIntExtra("status", 1);
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra <= 0 || intExtra2 <= 0) {
            BatteryLevel = -1.0f;
        } else {
            BatteryLevel = intExtra / intExtra2;
        }
        if (shouldReportBattery) {
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, "OnBatteryChargingChanged", "" + isBatteryCharging());
            FFMainActivity.FFSendToUnity(UnitySendMessageGameObjectName, "OnBatteryLevelChanged", "" + getBatteryLevel());
        }
    }

    public static void watchBattery() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        try {
            fFMainActivity.watchBattery();
        } catch (Throwable th) {
            Log.w(LOG_TAG, "@FFAPI.watchBattery()", th);
        }
    }

    public static void watchWifi() {
        FFMainActivity fFMainActivity = MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        try {
            fFMainActivity.watchWifi();
        } catch (Throwable th) {
            Log.w(LOG_TAG, "@FFAPI.watchWifi()", th);
        }
    }

    public static void wipeAllCachedFcmRmtMsgs() {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return;
        }
        FFFirebaseMessagingService.setCachedMessages(unityPlayerActivity, null);
    }

    public static void wipeCachedFcmRmtMsgs(String[] strArr) {
        UnityPlayerActivity unityPlayerActivity = MainActivity;
        if (unityPlayerActivity == null) {
            return;
        }
        FFFirebaseMessagingService.wipeMessages(unityPlayerActivity, strArr);
    }
}
