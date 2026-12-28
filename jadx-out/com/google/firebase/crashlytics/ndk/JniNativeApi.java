package com.google.firebase.crashlytics.ndk;

/* loaded from: /home/user/ff_apk/classes3.dex */
class JniNativeApi implements com.google.firebase.crashlytics.ndk.NativeApi {
    private static final java.io.FilenameFilter APK_FILTER = new java.io.FilenameFilter() { // from class: com.google.firebase.crashlytics.ndk.c
        @Override // java.io.FilenameFilter
        public final boolean accept(java.io.File file, java.lang.String str) {
            boolean endsWith;
            endsWith = str.toLowerCase().endsWith(".apk");
            return endsWith;
        }
    };
    private static final boolean LIB_CRASHLYTICS_LOADED;
    private final android.content.Context context;

    static {
        boolean z9;
        try {
            java.lang.System.loadLibrary("crashlytics");
            z9 = true;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            s5.f.f().d("libcrashlytics could not be loaded. This APK may not have been compiled for this device's architecture. NDK crashes will not be reported to Crashlytics:\n" + e9.getLocalizedMessage());
            z9 = false;
        }
        LIB_CRASHLYTICS_LOADED = z9;
    }

    public JniNativeApi(android.content.Context context) {
        this.context = context;
    }

    @android.annotation.TargetApi(21)
    public static void addSplitSourceDirs(java.util.List<java.lang.String> list, android.content.pm.PackageInfo packageInfo) {
        android.content.pm.ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        java.lang.String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            java.util.Collections.addAll(list, strArr);
        }
        java.io.File file = new java.io.File(applicationInfo.dataDir, java.lang.String.format("files/splitcompat/%s/verified-splits", getVersionCodeAsString(packageInfo)));
        if (!file.exists()) {
            s5.f.f().b("No dynamic features found at " + file.getAbsolutePath());
            return;
        }
        java.io.File[] listFiles = file.listFiles(APK_FILTER);
        if (listFiles == null) {
            listFiles = new java.io.File[0];
        }
        s5.f.f().b("Found " + listFiles.length + " APKs in " + file.getAbsolutePath());
        for (java.io.File file2 : listFiles) {
            s5.f.f().b("Adding " + file2.getName() + " to classpath.");
            list.add(file2.getAbsolutePath());
        }
    }

    private static int getPackageInfoFlags() {
        return android.os.Build.VERSION.SDK_INT >= 24 ? 9216 : 1024;
    }

    private static java.lang.String getVersionCodeAsString(android.content.pm.PackageInfo packageInfo) {
        long longVersionCode;
        if (android.os.Build.VERSION.SDK_INT < 28) {
            return java.lang.Integer.toString(packageInfo.versionCode);
        }
        longVersionCode = packageInfo.getLongVersionCode();
        return java.lang.Long.toString(longVersionCode);
    }

    public static boolean isAtLeastLollipop() {
        return true;
    }

    private native boolean nativeInit(java.lang.String[] strArr, java.lang.Object obj);

    @Override // com.google.firebase.crashlytics.ndk.NativeApi
    public boolean initialize(java.lang.String str, android.content.res.AssetManager assetManager) {
        java.lang.String[] makePackagePaths = makePackagePaths(android.os.Build.CPU_ABI);
        if (makePackagePaths.length < 2) {
            return false;
        }
        return LIB_CRASHLYTICS_LOADED && nativeInit(new java.lang.String[]{makePackagePaths[0], makePackagePaths[1], str}, assetManager);
    }

    public java.lang.String[] makePackagePaths(java.lang.String str) {
        try {
            android.content.pm.PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), getPackageInfoFlags());
            java.util.ArrayList arrayList = new java.util.ArrayList(10);
            arrayList.add(packageInfo.applicationInfo.sourceDir);
            if (isAtLeastLollipop()) {
                addSplitSourceDirs(arrayList, packageInfo);
            }
            java.lang.String[] strArr = packageInfo.applicationInfo.sharedLibraryFiles;
            if (strArr != null) {
                java.util.Collections.addAll(arrayList, strArr);
            }
            java.util.ArrayList arrayList2 = new java.util.ArrayList(10);
            java.io.File parentFile = new java.io.File(packageInfo.applicationInfo.nativeLibraryDir).getParentFile();
            if (parentFile != null) {
                arrayList2.add(new java.io.File(parentFile, str).getPath());
                if (str.startsWith("arm64")) {
                    arrayList2.add(new java.io.File(parentFile, "arm64").getPath());
                } else if (str.startsWith("arm")) {
                    arrayList2.add(new java.io.File(parentFile, "arm").getPath());
                }
            }
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                java.lang.String str2 = (java.lang.String) obj;
                if (str2.endsWith(".apk")) {
                    arrayList2.add(str2 + "!/lib/" + str);
                }
            }
            arrayList2.add(java.lang.System.getProperty("java.library.path"));
            arrayList2.add(packageInfo.applicationInfo.nativeLibraryDir);
            java.lang.String str3 = java.io.File.pathSeparator;
            return new java.lang.String[]{android.text.TextUtils.join(str3, arrayList), android.text.TextUtils.join(str3, arrayList2)};
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            s5.f.f().e("Unable to compose package paths", e9);
            throw new java.lang.RuntimeException(e9);
        }
    }
}
