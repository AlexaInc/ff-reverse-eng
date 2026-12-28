package com.google.firebase.crashlytics.ndk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class CrashpadMain {
    public static native void crashpadMain(java.lang.String[] strArr);

    public static void main(java.lang.String[] strArr) {
        try {
            java.lang.String str = strArr[1];
            android.util.Log.d("FirebaseCrashlytics", "Path to shared objects is " + str);
            java.lang.System.load(str + "libcrashlytics-handler.so");
            crashpadMain(strArr);
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }
}
