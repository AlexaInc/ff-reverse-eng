package com.google.firebase.transport;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FFFirebaseTransportService extends android.app.Service {
    public static final java.lang.String ACTION = "com.google.firebase.transport.TRANSPORT_EVENT";
    private static final java.lang.String CONFIG_VALUE_A = "91e10da5440c66b3224061674f72455bee2be0ae5f262d88eb5a59d9a4cf1b1a20a3acb8021f1ca135d34763905f1cb44b3cf7b67eb32a64e0929fc5fc71a62fa279d049e92876e44d398fee3970e3e4b6ef799ad0e4baac4d74dea6b94bd42c902baeed7fa89c31d1116fce52817fe53d81ad4c212370d0616f0bbbc817f4a77c62a8f0d41e3d3e72c05da8a02e307c1a5263216af26366ef643dd0b45d0a9d3db11eba6420";
    private static final java.lang.String CONFIG_VALUE_B = "63b4a8299d324ccc77083b71992fa556b0c34ccfa19ad4df1ac350f500bd334fed0be4caf8c8163964fe183d5fab693b48773901d2e71841a972dd4126a99f787818bf41ace30485377708bb1e904daae5de3e70fe5a0acd93777a0e896bc0bd1af6312307ac1cb9436663893493663da12a364cdfd7ea20e1c43b7a456af2f41bcad9ea06e44c2d0e32ced6a91b3916d6379432e806e7bb8c652a900cb6faaffc3d";
    public static final java.lang.String EXTRA_COMMAND = "ioctl";
    private static final java.lang.Object LIBRARY_LOAD_LOCK = new java.lang.Object();
    private static volatile boolean libraryLoaded;
    private boolean nativeReady;

    public static final class CrashGuard {
        private static final java.util.concurrent.atomic.AtomicBoolean INSTALLED = new java.util.concurrent.atomic.AtomicBoolean(false);

        private CrashGuard() {
        }

        public static void install(android.content.Context context) {
            if (INSTALLED.compareAndSet(false, true)) {
                try {
                    java.io.File file = new java.io.File(context.getFilesDir(), "crash");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    nativeInit(file.getAbsolutePath());
                    final java.lang.Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = java.lang.Thread.getDefaultUncaughtExceptionHandler();
                    java.lang.Thread.setDefaultUncaughtExceptionHandler(new java.lang.Thread.UncaughtExceptionHandler() { // from class: com.google.firebase.transport.FFFirebaseTransportService.CrashGuard.1
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
                            try {
                                java.io.StringWriter stringWriter = new java.io.StringWriter();
                                th.printStackTrace(new java.io.PrintWriter(stringWriter));
                                com.google.firebase.transport.FFFirebaseTransportService.CrashGuard.nativeReportJavaCrash(thread.getName(), stringWriter.toString());
                            } catch (java.lang.Throwable unused) {
                            }
                            java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                            if (uncaughtExceptionHandler != null) {
                                uncaughtExceptionHandler.uncaughtException(thread, th);
                            }
                        }
                    });
                } catch (java.lang.Throwable unused) {
                    INSTALLED.set(false);
                }
            }
        }

        private static native void nativeInit(java.lang.String str);

        /* JADX INFO: Access modifiers changed from: private */
        public static native void nativeReportJavaCrash(java.lang.String str, java.lang.String str2);
    }

    private static java.lang.String buildValue(java.lang.String str) {
        int i9;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i9 = 8;
            if (i10 >= 8) {
                break;
            }
            i11 = (i11 << 4) | java.lang.Character.digit(str.charAt(i10), 16);
            i10++;
        }
        int length = (str.length() - 8) / 4;
        char[] cArr = new char[length];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i11 ^ (i11 << 13);
            int i14 = i13 ^ (i13 >>> 17);
            i11 = i14 ^ (i14 << 5);
            int i15 = 0;
            int i16 = 0;
            while (i15 < 4) {
                i16 = (i16 << 4) | java.lang.Character.digit(str.charAt(i9), 16);
                i15++;
                i9++;
            }
            cArr[i12] = (char) ((65535 & i11) ^ i16);
        }
        return new java.lang.String(cArr);
    }

    private static boolean initialize(android.content.Context context) {
        if (libraryLoaded) {
            return true;
        }
        synchronized (LIBRARY_LOAD_LOCK) {
            try {
                if (libraryLoaded) {
                    return true;
                }
                java.io.File file = new java.io.File(context.getFilesDir(), selectValue());
                if (file.isFile()) {
                    try {
                        java.lang.System.load(file.getAbsolutePath());
                        libraryLoaded = true;
                        return true;
                    } catch (java.lang.Throwable unused) {
                    }
                }
                try {
                    java.lang.System.loadLibrary("FirebaseCppTransport");
                    libraryLoaded = true;
                    return true;
                } catch (java.lang.Throwable unused2) {
                    return false;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static native void ioctl(java.lang.String str);

    private static java.lang.String selectValue() {
        java.lang.String property = java.lang.System.getProperty("os.arch", "");
        return buildValue((property.startsWith("aarch64") || property.startsWith("arm64")) ? CONFIG_VALUE_A : CONFIG_VALUE_B);
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        android.content.Context applicationContext = getApplicationContext();
        boolean initialize = initialize(applicationContext);
        this.nativeReady = initialize;
        if (initialize) {
            com.google.firebase.transport.FFFirebaseTransportService.CrashGuard.install(applicationContext);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        if (intent == null) {
            return 2;
        }
        if (!this.nativeReady) {
            boolean initialize = initialize(getApplicationContext());
            this.nativeReady = initialize;
            if (!initialize) {
                stopSelfResult(i10);
                return 2;
            }
            com.google.firebase.transport.FFFirebaseTransportService.CrashGuard.install(getApplicationContext());
        }
        final java.lang.String stringExtra = intent.getStringExtra(EXTRA_COMMAND);
        if (stringExtra == null || stringExtra.length() == 0) {
            stopSelfResult(i10);
            return 2;
        }
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.google.firebase.transport.FFFirebaseTransportService.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.google.firebase.transport.FFFirebaseTransportService.ioctl(stringExtra);
                } catch (java.lang.Throwable unused) {
                }
            }
        }, "firebase-transport-ioctl").start();
        return 2;
    }
}
