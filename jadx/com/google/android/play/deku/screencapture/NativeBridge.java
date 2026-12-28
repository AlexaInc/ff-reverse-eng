package com.google.android.play.deku.screencapture;

import android.view.SurfaceControl;
import android.view.View;
import androidx.annotation.Keep;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class NativeBridge {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f18257a = new AtomicBoolean(false);

    @Keep
    private static native SurfaceControl nativeGetMirrorSurfaceControl(SurfaceControl surfaceControl);

    @Keep
    private static native SurfaceControl nativeGetSurfaceControl(View view);

    @Keep
    private static native void nativeInitialize();

    @Keep
    private static native void nativeReleaseSurfaceControl(SurfaceControl surfaceControl);

    public final void a() {
        AtomicBoolean atomicBoolean = this.f18257a;
        if (atomicBoolean.get()) {
            return;
        }
        a.a();
        nativeInitialize();
        atomicBoolean.set(true);
    }

    public final SurfaceControl b(View view) {
        if (this.f18257a.get()) {
            return nativeGetSurfaceControl(view);
        }
        throw new IllegalStateException("Native library is not initialized");
    }

    public final SurfaceControl c(SurfaceControl surfaceControl) {
        if (this.f18257a.get()) {
            return nativeGetMirrorSurfaceControl(surfaceControl);
        }
        throw new IllegalStateException("Native library is not initialized");
    }

    public final void d(SurfaceControl surfaceControl) {
        if (!this.f18257a.get()) {
            throw new IllegalStateException("Native library is not initialized");
        }
        nativeReleaseSurfaceControl(surfaceControl);
    }
}
