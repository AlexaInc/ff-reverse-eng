package com.garena.android.vodka.diagnostics;

import O8.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class VodkaNativeDiagnostics {
    public static boolean a(String str) {
        try {
            nativeDumpThreadStates(str);
            return true;
        } catch (UnsatisfiedLinkError e5) {
            e("nativeDumpThreadStates", e5);
            return false;
        }
    }

    public static int b() {
        try {
            return nativeHeapTrimBackend();
        } catch (UnsatisfiedLinkError e5) {
            e("nativeHeapTrimBackend", e5);
            return 0;
        }
    }

    public static int c(boolean z5) {
        if (z5) {
            return b();
        }
        return -1;
    }

    public static String d(int i5) {
        return i5 != -1 ? i5 != 1 ? i5 != 2 ? "none" : "dlsym:malloc_trim" : "mallopt(M_PURGE)" : "disabled (not probed)";
    }

    private static void e(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        a.f("VodkaNativeDiag").o("%s unavailable in loaded native library: %s", new Object[]{str, unsatisfiedLinkError.getMessage()});
    }

    public static int f() {
        try {
            int nativeMallocTrim = nativeMallocTrim();
            if (nativeMallocTrim < 0) {
                a.f("VodkaNativeDiag").o("No native heap purge API on this device (allocator rejected mallopt(M_PURGE) and bionic does not export malloc_trim); AUDIO_HEAP_TRIM is a no-op this cycle", new Object[0]);
            }
            return nativeMallocTrim;
        } catch (UnsatisfiedLinkError e5) {
            e("nativeMallocTrim", e5);
            return -1;
        }
    }

    public static boolean g(boolean z5) {
        try {
            nativeSetThreadWatchdogEnabled(z5);
            return true;
        } catch (UnsatisfiedLinkError e5) {
            e("nativeSetThreadWatchdogEnabled", e5);
            return false;
        }
    }

    public static boolean h(int i5, int i6, int i7) {
        try {
            nativeSetThreadWatchdogParams(i5, i6, i7);
            return true;
        } catch (UnsatisfiedLinkError e5) {
            e("nativeSetThreadWatchdogParams", e5);
            return false;
        }
    }

    private static native void nativeDumpThreadStates(String str);

    private static native int nativeHeapTrimBackend();

    private static native int nativeMallocTrim();

    private static native void nativeSetThreadWatchdogEnabled(boolean z5);

    private static native void nativeSetThreadWatchdogParams(int i5, int i6, int i7);
}
