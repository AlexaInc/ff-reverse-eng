package com.google.android.play.deku.screencapture;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceControl;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final Context f18279a;

    public q(Context context, p pVar) {
        this.f18279a = context;
    }

    public final VirtualDisplay a(String str, Surface surface, int i5, int i6) {
        Context context = this.f18279a;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            throw new IllegalStateException("DisplayManager service not available");
        }
        try {
            return displayManager.createVirtualDisplay(str, i5, i6, context.getResources().getDisplayMetrics().densityDpi, surface, 8);
        } catch (SecurityException e5) {
            throw new IllegalStateException("Failed to create virtual display due to security exception", e5);
        }
    }

    public final o b(VirtualDisplay virtualDisplay, SurfaceControl surfaceControl, b bVar) {
        try {
            o oVar = new o(this.f18279a, virtualDisplay.getDisplay(), surfaceControl, bVar);
            oVar.show();
            return oVar;
        } catch (RuntimeException e5) {
            Log.e("SurfaceProjector", String.format("Failed to show SurfaceControlPresentation for captureId: %s with error: %s", virtualDisplay.getDisplay().getName(), e5.getMessage()));
            virtualDisplay.release();
            throw new IllegalStateException("Failed to show SurfaceControlPresentation", e5);
        }
    }
}
