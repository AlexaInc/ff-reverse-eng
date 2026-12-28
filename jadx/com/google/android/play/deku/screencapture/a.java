package com.google.android.play.deku.screencapture;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class a {
    static final void a() {
        try {
            System.loadLibrary("gpdeku");
        } catch (UnsatisfiedLinkError e5) {
            throw new IllegalStateException("Failed to load native library", e5);
        }
    }
}
