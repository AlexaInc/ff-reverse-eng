package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.profileinstaller.i.c f10643a = new androidx.profileinstaller.i.a();

    /* renamed from: b, reason: collision with root package name */
    static final androidx.profileinstaller.i.c f10644b = new androidx.profileinstaller.i.b();

    class a implements androidx.profileinstaller.i.c {
        a() {
        }

        @Override // androidx.profileinstaller.i.c
        public void a(int i9, java.lang.Object obj) {
        }

        @Override // androidx.profileinstaller.i.c
        public void b(int i9, java.lang.Object obj) {
        }
    }

    class b implements androidx.profileinstaller.i.c {
        b() {
        }

        @Override // androidx.profileinstaller.i.c
        public void a(int i9, java.lang.Object obj) {
            android.util.Log.d("ProfileInstaller", i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "" : "DIAGNOSTIC_PROFILE_IS_COMPRESSED" : "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST" : "DIAGNOSTIC_REF_PROFILE_EXISTS" : "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST" : "DIAGNOSTIC_CURRENT_PROFILE_EXISTS");
        }

        @Override // androidx.profileinstaller.i.c
        public void b(int i9, java.lang.Object obj) {
            java.lang.String str;
            switch (i9) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i9 == 6 || i9 == 7 || i9 == 8) {
                android.util.Log.e("ProfileInstaller", str, (java.lang.Throwable) obj);
            } else {
                android.util.Log.d("ProfileInstaller", str);
            }
        }
    }

    public interface c {
        void a(int i9, java.lang.Object obj);

        void b(int i9, java.lang.Object obj);
    }

    static boolean b(java.io.File file) {
        return new java.io.File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    static void c(android.content.Context context, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar) {
        b(context.getFilesDir());
        f(executor, cVar, 11, null);
    }

    static boolean d(android.content.pm.PackageInfo packageInfo, java.io.File file, androidx.profileinstaller.i.c cVar) {
        java.io.File file2 = new java.io.File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new java.io.FileInputStream(file2));
            try {
                long readLong = dataInputStream.readLong();
                dataInputStream.close();
                boolean z9 = readLong == packageInfo.lastUpdateTime;
                if (z9) {
                    cVar.b(2, null);
                }
                return z9;
            } finally {
            }
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    static void e(android.content.pm.PackageInfo packageInfo, java.io.File file) {
        try {
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(new java.io.FileOutputStream(new java.io.File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (java.io.IOException unused) {
        }
    }

    static void f(java.util.concurrent.Executor executor, final androidx.profileinstaller.i.c cVar, final int i9, final java.lang.Object obj) {
        executor.execute(new java.lang.Runnable() { // from class: androidx.profileinstaller.h
            @Override // java.lang.Runnable
            public final void run() {
                androidx.profileinstaller.i.c.this.b(i9, obj);
            }
        });
    }

    private static boolean g(android.content.res.AssetManager assetManager, java.lang.String str, android.content.pm.PackageInfo packageInfo, java.io.File file, java.lang.String str2, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar) {
        androidx.profileinstaller.d dVar = new androidx.profileinstaller.d(assetManager, executor, cVar, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new java.io.File(new java.io.File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!dVar.e()) {
            return false;
        }
        boolean m9 = dVar.h().l().m();
        if (m9) {
            e(packageInfo, file);
        }
        return m9;
    }

    public static void h(android.content.Context context) {
        i(context, new androidx.privacysandbox.ads.adservices.measurement.l(), f10643a);
    }

    public static void i(android.content.Context context, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar) {
        j(context, executor, cVar, false);
    }

    static void j(android.content.Context context, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar, boolean z9) {
        android.content.Context applicationContext = context.getApplicationContext();
        java.lang.String packageName = applicationContext.getPackageName();
        android.content.pm.ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        android.content.res.AssetManager assets = applicationContext.getAssets();
        java.lang.String name = new java.io.File(applicationInfo.sourceDir).getName();
        boolean z10 = false;
        try {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            java.io.File filesDir = context.getFilesDir();
            if (!z9 && d(packageInfo, filesDir, cVar)) {
                android.util.Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                androidx.profileinstaller.o.c(context, false);
                return;
            }
            android.util.Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            if (g(assets, packageName, packageInfo, filesDir, name, executor, cVar) && z9) {
                z10 = true;
            }
            androidx.profileinstaller.o.c(context, z10);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            cVar.b(7, e9);
            androidx.profileinstaller.o.c(context, false);
        }
    }

    static void k(android.content.Context context, java.util.concurrent.Executor executor, androidx.profileinstaller.i.c cVar) {
        try {
            e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            f(executor, cVar, 10, null);
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            f(executor, cVar, 7, e9);
        }
    }
}
