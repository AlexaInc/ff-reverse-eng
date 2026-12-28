package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class NativeLibrary {
    private static java.lang.String TAG = "NativeLibrary";
    private static boolean libraryLoaded;
    private static java.lang.Object lock = new java.lang.Object();

    static class DefaultLoader implements org.webrtc.NativeLibraryLoader {
        DefaultLoader() {
        }

        @Override // org.webrtc.NativeLibraryLoader
        public boolean load(java.lang.String str) {
            org.webrtc.Logging.d(org.webrtc.NativeLibrary.TAG, "Loading library: " + str);
            java.lang.System.loadLibrary(str);
            return true;
        }
    }

    NativeLibrary() {
    }

    static void initialize(org.webrtc.NativeLibraryLoader nativeLibraryLoader, java.lang.String str) {
        synchronized (lock) {
            try {
                if (libraryLoaded) {
                    org.webrtc.Logging.d(TAG, "Native library has already been loaded.");
                    return;
                }
                org.webrtc.Logging.d(TAG, "Loading native library: " + str);
                libraryLoaded = nativeLibraryLoader.load(str);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    static boolean isLoaded() {
        boolean z9;
        synchronized (lock) {
            z9 = libraryLoaded;
        }
        return z9;
    }
}
