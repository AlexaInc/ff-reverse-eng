package com.ano.gshell;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AnoApplication extends android.app.Application {
    static final boolean IS_SELF_LOAD_DEX = false;
    public static java.util.ArrayList<java.lang.Object> memoryLoaders;

    public static native void gp6ioctl(java.lang.String str);

    public static native void gp7ioctl(java.lang.String str);

    public static native java.lang.Object handleLoad(java.lang.Object obj, int i9);

    public static native java.lang.Object handleLoad(byte[] bArr, int i9, int i10);

    public static native long handleLoadV22(byte[] bArr, int i9, int i10);

    public static native int ioctl(int i9, java.lang.String str);

    public final native int initialize(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String[] strArr);

    static {
        java.lang.System.loadLibrary("anort");
        memoryLoaders = new java.util.ArrayList<>();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context context) {
        super.attachBaseContext(context);
        attachBaseContextShell(context);
    }

    protected void attachBaseContextShell(android.content.Context context) {
        java.lang.String[] strArr = null;
        try {
            android.content.pm.ApplicationInfo applicationInfo = getApplicationInfo();
            java.lang.String str = applicationInfo.packageName;
            java.lang.String str2 = applicationInfo.nativeLibraryDir;
            java.lang.String str3 = applicationInfo.sourceDir;
            java.io.File filesDir = getFilesDir();
            if (android.os.Build.VERSION.SDK_INT >= 21) {
                try {
                    java.lang.reflect.Field declaredField = applicationInfo.getClass().getDeclaredField("splitSourceDirs");
                    declaredField.setAccessible(true);
                    strArr = (java.lang.String[]) declaredField.get(applicationInfo);
                } catch (java.lang.Exception e9) {
                }
            }
            if (initialize(str, filesDir.getAbsolutePath(), str2, str3, strArr) != 0) {
                throw new java.lang.Exception("initialize failed.");
            }
        } catch (java.lang.Exception e10) {
        }
    }
}
