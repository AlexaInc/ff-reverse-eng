package com.garena.android.vodka.diagnostics;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class VodkaNativeDiagnostics {
    public static boolean a(java.lang.String str) {
        try {
            nativeDumpThreadStates(str);
            return true;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            e("nativeDumpThreadStates", e9);
            return false;
        }
    }

    public static int b() {
        try {
            return nativeHeapTrimBackend();
        } catch (java.lang.UnsatisfiedLinkError e9) {
            e("nativeHeapTrimBackend", e9);
            return 0;
        }
    }

    public static int c(boolean z9) {
        if (z9) {
            return b();
        }
        return -1;
    }

    public static java.lang.String d(int i9) {
        return i9 != -1 ? i9 != 1 ? i9 != 2 ? "none" : "dlsym:malloc_trim" : "mallopt(M_PURGE)" : "disabled (not probed)";
    }

    private static void e(java.lang.String str, java.lang.UnsatisfiedLinkError unsatisfiedLinkError) {
        O8.a.f("VodkaNativeDiag").o("%s unavailable in loaded native library: %s", str, unsatisfiedLinkError.getMessage());
    }

    public static int f() {
        try {
            int nativeMallocTrim = nativeMallocTrim();
            if (nativeMallocTrim < 0) {
                O8.a.f("VodkaNativeDiag").o("No native heap purge API on this device (allocator rejected mallopt(M_PURGE) and bionic does not export malloc_trim); AUDIO_HEAP_TRIM is a no-op this cycle", new java.lang.Object[0]);
            }
            return nativeMallocTrim;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            e("nativeMallocTrim", e9);
            return -1;
        }
    }

    public static boolean g(boolean z9) {
        try {
            nativeSetThreadWatchdogEnabled(z9);
            return true;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            e("nativeSetThreadWatchdogEnabled", e9);
            return false;
        }
    }

    public static boolean h(int i9, int i10, int i11) {
        try {
            nativeSetThreadWatchdogParams(i9, i10, i11);
            return true;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            e("nativeSetThreadWatchdogParams", e9);
            return false;
        }
    }

    private static native void nativeDumpThreadStates(java.lang.String str);

    private static native int nativeHeapTrimBackend();

    private static native int nativeMallocTrim();

    private static native void nativeSetThreadWatchdogEnabled(boolean z9);

    private static native void nativeSetThreadWatchdogParams(int i9, int i10, int i11);
}
