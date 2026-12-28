package com.FF.voiceengine.mgr;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFVoiceManager {
    public static final java.lang.String FFVOICE_LIB_NAME_STRING = "ff_voice_engine";
    private static final java.lang.String TAG = "FFVoice";
    private static java.lang.String mCachePath;
    private static android.content.Context mContext;
    public static java.lang.Boolean mInited;
    private static java.lang.String mStrDownloadURL;
    private static java.lang.String mStrFileMD5;
    private static java.lang.Boolean m_bStopDownload;
    private static java.lang.Boolean soLoaded;

    static {
        java.lang.Boolean bool = java.lang.Boolean.FALSE;
        m_bStopDownload = bool;
        mContext = null;
        mInited = bool;
        soLoaded = bool;
    }

    public FFVoiceManager(android.content.Context context) {
        mContext = context;
    }

    public static boolean DownloadFile(java.lang.String str, java.lang.String str2) {
        java.io.File file = new java.io.File(str2);
        file.delete();
        try {
            java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file, "rwd");
            randomAccessFile.seek(0L);
            java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) new java.net.URL(str).openConnection();
            java.io.InputStream inputStream = httpURLConnection.getInputStream();
            if (inputStream != null) {
                byte[] bArr = new byte[65536];
                while (!m_bStopDownload.booleanValue()) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        inputStream.close();
                        httpURLConnection.disconnect();
                        randomAccessFile.close();
                        return true;
                    }
                    randomAccessFile.write(bArr, 0, read);
                }
            }
            inputStream.close();
            httpURLConnection.disconnect();
            randomAccessFile.close();
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
        file.delete();
        return false;
    }

    public static boolean Init(android.content.Context context) {
        android.util.Log.i(TAG, "start init");
        if (mInited.booleanValue()) {
            android.util.Log.e(TAG, "Init: Already initialzed");
            if (context instanceof android.app.Activity) {
                mContext = context;
                com.FF.voiceengine.AudioMgr.init(context);
            }
            return true;
        }
        if (!soLoaded.booleanValue()) {
            m_bStopDownload = java.lang.Boolean.FALSE;
            mContext = context;
            mCachePath = context.getDir("libs", 0).getAbsolutePath();
            android.util.Log.i(TAG, "start load:" + mCachePath);
            if (!LoadSO(context)) {
                android.util.Log.i(TAG, "Failed to load so");
                return false;
            }
            android.util.Log.i(TAG, "load complete");
            soLoaded = java.lang.Boolean.TRUE;
        }
        try {
            com.FF.voiceengine.AppPara.initPara(context);
            com.FF.voiceengine.AudioMgr.init(context);
            android.util.Log.i(TAG, "end init");
            mInited = java.lang.Boolean.TRUE;
            if (!(context instanceof android.app.Activity)) {
                android.util.Log.e(TAG, "context is not Activity");
            }
            return true;
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean LoadSO(android.content.Context context) {
        java.lang.String str = mCachePath + "/lib" + FFVOICE_LIB_NAME_STRING + ".so";
        try {
            int i9 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            java.lang.String string = context.getSharedPreferences("FFVoiceUpdate", 0).getString("UpdateVercode", "");
            if (string.equals(java.lang.String.valueOf(i9))) {
                android.util.Log.i(TAG, "versioncode: " + i9 + " new:" + string);
            } else {
                new java.io.File(str).delete();
            }
            try {
                if (!fileIsExists(str)) {
                    java.lang.System.loadLibrary(FFVOICE_LIB_NAME_STRING);
                    return true;
                }
                android.util.Log.i(TAG, "load " + str);
                java.lang.System.load(str);
                return true;
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return false;
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            new java.io.File(str).delete();
            return false;
        }
    }

    public static void SaveLogcat(java.lang.String str) {
        com.FF.voiceengine.mgr.LogUtil.SaveLogcat(str);
    }

    public static void TriggerNetChange() {
        com.FF.voiceengine.AppPara.onNetWorkChange(com.FF.voiceengine.NetUtil.getNetworkState(mContext));
    }

    public static void Uninit() {
        try {
            m_bStopDownload = java.lang.Boolean.TRUE;
            com.FF.voiceengine.AudioMgr.uinit();
            mInited = java.lang.Boolean.FALSE;
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void UpdateSelf(java.lang.String str, java.lang.String str2) {
        if (mStrDownloadURL != null) {
            return;
        }
        mStrDownloadURL = str + "/android/" + android.os.Build.CPU_ABI + "/libff_voice_engine.so";
        mStrFileMD5 = str2;
        android.util.Log.i(TAG, "UpdateSelf " + mStrDownloadURL + "\n MD5: " + str2);
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.FF.voiceengine.mgr.FFVoiceManager.1
            @Override // java.lang.Runnable
            public void run() {
                java.lang.String str3 = com.FF.voiceengine.mgr.FFVoiceManager.mCachePath + "/lib" + com.FF.voiceengine.mgr.FFVoiceManager.FFVOICE_LIB_NAME_STRING + ".so";
                java.lang.String str4 = str3 + ".tmp";
                if (com.FF.voiceengine.mgr.FFVoiceManager.DownloadFile(com.FF.voiceengine.mgr.FFVoiceManager.mStrDownloadURL, str4)) {
                    try {
                        java.lang.String fileMD5String = com.FF.voiceengine.mgr.FileMD5.getFileMD5String(str4);
                        android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "MD5: " + fileMD5String);
                        if (fileMD5String.equalsIgnoreCase(com.FF.voiceengine.mgr.FFVoiceManager.mStrFileMD5)) {
                            if (new java.io.File(str3).delete()) {
                                android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "remove:" + str3);
                            } else {
                                android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "remove fail:" + str3);
                            }
                            if (new java.io.File(str4).renameTo(new java.io.File(str3))) {
                                android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "rename done: " + str3);
                                android.content.SharedPreferences sharedPreferences = com.FF.voiceengine.mgr.FFVoiceManager.mContext.getSharedPreferences("FFVoiceUpdate", 0);
                                int i9 = com.FF.voiceengine.mgr.FFVoiceManager.mContext.getPackageManager().getPackageInfo(com.FF.voiceengine.mgr.FFVoiceManager.mContext.getPackageName(), 0).versionCode;
                                android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putString("UpdateVercode", java.lang.String.valueOf(i9));
                                edit.commit();
                            } else {
                                android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "rename fail: " + str3);
                            }
                        } else {
                            android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "md5 not match " + fileMD5String + "  " + com.FF.voiceengine.mgr.FFVoiceManager.mStrFileMD5);
                            new java.io.File(str4).delete();
                        }
                    } catch (java.lang.Exception e9) {
                        e9.printStackTrace();
                    }
                } else {
                    android.util.Log.i(com.FF.voiceengine.mgr.FFVoiceManager.TAG, "download fail URL:" + com.FF.voiceengine.mgr.FFVoiceManager.mStrDownloadURL);
                }
                com.FF.voiceengine.mgr.FFVoiceManager.mStrDownloadURL = null;
            }
        }).start();
    }

    private static boolean fileIsExists(java.lang.String str) {
        try {
            return new java.io.File(str).exists();
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public static boolean Init(android.content.Context context, java.lang.String str) {
        android.util.Log.i(TAG, "load so:" + str);
        if (mInited.booleanValue()) {
            android.util.Log.e(TAG, "Init: Already initialzed");
            if (context instanceof android.app.Activity) {
                mContext = context;
                com.FF.voiceengine.AudioMgr.init(context);
            }
            return true;
        }
        if (!soLoaded.booleanValue()) {
            mContext = context;
            android.util.Log.i(TAG, "start load:" + str);
            try {
                if (fileIsExists(str)) {
                    android.util.Log.i(TAG, "so exist: " + str);
                    java.lang.System.load(str);
                } else {
                    android.util.Log.w(TAG, "so not find: ff_voice_engine");
                    java.lang.System.loadLibrary(FFVOICE_LIB_NAME_STRING);
                }
                android.util.Log.i(TAG, "loaded");
                soLoaded = java.lang.Boolean.TRUE;
            } catch (java.lang.Throwable th) {
                android.util.Log.i(TAG, "Failed to load so");
                th.printStackTrace();
                return false;
            }
        }
        try {
            com.FF.voiceengine.AppPara.initPara(context);
            com.FF.voiceengine.AudioMgr.init(context);
            android.util.Log.i(TAG, "end init");
            mInited = java.lang.Boolean.TRUE;
            if (!(context instanceof android.app.Activity)) {
                android.util.Log.e(TAG, "context is not Activity");
            }
            return true;
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
