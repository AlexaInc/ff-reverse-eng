package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class a {

    /* renamed from: androidx.profileinstaller.a$a, reason: collision with other inner class name */
    private static class C0177a {
        static java.io.File a(android.content.Context context) {
            return context.getCodeCacheDir();
        }
    }

    private static class b {
        static java.io.File a(android.content.Context context) {
            android.content.Context createDeviceProtectedStorageContext;
            createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            return createDeviceProtectedStorageContext.getCodeCacheDir();
        }
    }

    static boolean a(java.io.File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        java.io.File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z9 = true;
        for (java.io.File file2 : listFiles) {
            z9 = a(file2) && z9;
        }
        return z9;
    }

    static void b(android.content.Context context, androidx.profileinstaller.ProfileInstallReceiver.a aVar) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (a(i9 >= 24 ? androidx.profileinstaller.a.b.a(context) : i9 >= 23 ? androidx.profileinstaller.a.C0177a.a(context) : context.getCacheDir())) {
            aVar.b(14, null);
        } else {
            aVar.b(15, null);
        }
    }
}
