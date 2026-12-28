package com.google.android.play.deku.screencapture;

/* loaded from: /home/user/ff_apk/classes.dex */
class NativeBridge {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f21340a = new java.util.concurrent.atomic.AtomicBoolean(false);

    @androidx.annotation.Keep
    private static native android.view.SurfaceControl nativeGetMirrorSurfaceControl(android.view.SurfaceControl surfaceControl);

    @androidx.annotation.Keep
    private static native android.view.SurfaceControl nativeGetSurfaceControl(android.view.View view);

    @androidx.annotation.Keep
    private static native void nativeInitialize();

    @androidx.annotation.Keep
    private static native void nativeReleaseSurfaceControl(android.view.SurfaceControl surfaceControl);

    public final void a() {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.f21340a;
        if (atomicBoolean.get()) {
            return;
        }
        com.google.android.play.deku.screencapture.a.a();
        nativeInitialize();
        atomicBoolean.set(true);
    }

    public final android.view.SurfaceControl b(android.view.View view) {
        if (this.f21340a.get()) {
            return nativeGetSurfaceControl(view);
        }
        throw new java.lang.IllegalStateException("Native library is not initialized");
    }

    public final android.view.SurfaceControl c(android.view.SurfaceControl surfaceControl) {
        if (this.f21340a.get()) {
            return nativeGetMirrorSurfaceControl(surfaceControl);
        }
        throw new java.lang.IllegalStateException("Native library is not initialized");
    }

    public final void d(android.view.SurfaceControl surfaceControl) {
        if (!this.f21340a.get()) {
            throw new java.lang.IllegalStateException("Native library is not initialized");
        }
        nativeReleaseSurfaceControl(surfaceControl);
    }
}
