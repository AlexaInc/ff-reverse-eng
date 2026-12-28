package com.google.android.play.deku.screencapture;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class a {
    static final void a() {
        try {
            java.lang.System.loadLibrary("gpdeku");
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("Failed to load native library", e9);
        }
    }
}
