package com.FF.voiceengine;

@android.annotation.SuppressLint({"DefaultLocale", "NewApi"})
/* loaded from: /home/user/ff_apk/classes.dex */
public class AppPara {
    private static java.lang.String mAppVersionString = "";
    private static java.lang.String mCachePathString = null;
    private static java.lang.String mDeviceIMEIString = null;
    private static java.lang.String mDocumentPathString = null;
    private static int mNetWorkType = -1;
    private static java.lang.String mPackageNameString = null;
    private static java.lang.String mSysNameString = "Android";
    private static java.lang.String mSysVersionString = "";
    private static java.lang.String mUUIDString;

    private static java.lang.String atest(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < str.length(); i9++) {
            sb.append((char) (str.charAt(i9) ^ 18));
        }
        return sb.toString();
    }

    public static java.lang.String getAppVersion() {
        return mAppVersionString;
    }

    public static java.lang.String getBrand() {
        return android.os.Build.BRAND;
    }

    public static java.lang.String getDeviceIMEI() {
        return mDeviceIMEIString;
    }

    public static java.lang.String getDocumentPath() {
        return mDocumentPathString;
    }

    public static java.lang.String getModel() {
        return android.os.Build.MODEL;
    }

    public static int getNetWorkType() {
        return mNetWorkType;
    }

    public static java.lang.String getPackageName() {
        return mPackageNameString;
    }

    public static java.lang.String getSysName() {
        return mSysNameString;
    }

    public static java.lang.String getSysVersion() {
        return mSysVersionString;
    }

    public static java.lang.String getUUID() {
        return mUUIDString;
    }

    public static void initPara(android.content.Context context) {
        try {
            java.lang.String packageName = context.getPackageName();
            mPackageNameString = packageName;
            if (packageName != null) {
                com.FF.voiceengine.NativeEngine.setPackageName(packageName);
            }
            com.FF.voiceengine.NativeEngine.setModel(android.os.Build.MODEL);
            com.FF.voiceengine.NativeEngine.setBrand(android.os.Build.BRAND);
            com.FF.voiceengine.NativeEngine.setCPUArch(android.os.Build.CPU_ABI);
            com.FF.voiceengine.NativeEngine.setCPUChip(android.os.Build.HARDWARE);
            if (mDeviceIMEIString == null) {
                mDeviceIMEIString = "";
            }
            com.FF.voiceengine.NativeEngine.setDeviceIMEI(mDeviceIMEIString);
            try {
                android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("FFVoiceCommon", 0);
                java.lang.String string = sharedPreferences.getString("uuid", "");
                if (string.length() == 0) {
                    java.lang.String str = mDeviceIMEIString;
                    string = (str == null || str.length() == 0) ? java.util.UUID.randomUUID().toString() : mDeviceIMEIString;
                    android.content.SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("uuid", string);
                    edit.commit();
                }
                mUUIDString = string;
                com.FF.voiceengine.NativeEngine.setUUID(string);
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
            }
            java.lang.String str2 = mSysNameString;
            if (str2 != null) {
                com.FF.voiceengine.NativeEngine.setSysName(str2);
            }
            java.lang.String str3 = android.os.Build.VERSION.RELEASE;
            mSysVersionString = str3;
            if (str3 != null) {
                com.FF.voiceengine.NativeEngine.setSysVersion(str3);
            }
            try {
                java.lang.String str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                mAppVersionString = str4;
                if (str4 != null) {
                    com.FF.voiceengine.NativeEngine.setVersionName(str4);
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                e9.printStackTrace();
            }
            try {
                onNetWorkChange(com.FF.voiceengine.NetUtil.getNetworkState(context));
            } catch (java.lang.Throwable th2) {
                th2.printStackTrace();
            }
            java.lang.String file = context.getExternalFilesDir("").toString();
            mDocumentPathString = file;
            if (file != null) {
                com.FF.voiceengine.NativeEngine.setDocumentPath(file);
            }
            java.lang.String file2 = context.getCacheDir().toString();
            mCachePathString = file2;
            if (file2 != null) {
                com.FF.voiceengine.NativeEngine.setCachePath(file2);
            }
        } catch (java.lang.Exception unused) {
        }
    }

    public static void onHeadSetPlugin(int i9) {
        com.FF.voiceengine.NativeEngine.onHeadSetPlugin(i9);
    }

    public static void onNetWorkChange(int i9) {
        mNetWorkType = i9;
        com.FF.voiceengine.NativeEngine.onNetWorkChanged(i9);
    }
}
