package com.google.android.play.deku.screencapture;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f21362a;

    public q(android.content.Context context, com.google.android.play.deku.screencapture.p pVar) {
        this.f21362a = context;
    }

    public final android.hardware.display.VirtualDisplay a(java.lang.String str, android.view.Surface surface, int i9, int i10) {
        android.content.Context context = this.f21362a;
        android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            throw new java.lang.IllegalStateException("DisplayManager service not available");
        }
        try {
            return displayManager.createVirtualDisplay(str, i9, i10, context.getResources().getDisplayMetrics().densityDpi, surface, 8);
        } catch (java.lang.SecurityException e9) {
            throw new java.lang.IllegalStateException("Failed to create virtual display due to security exception", e9);
        }
    }

    public final com.google.android.play.deku.screencapture.o b(android.hardware.display.VirtualDisplay virtualDisplay, android.view.SurfaceControl surfaceControl, com.google.android.play.deku.screencapture.b bVar) {
        try {
            com.google.android.play.deku.screencapture.o oVar = new com.google.android.play.deku.screencapture.o(this.f21362a, virtualDisplay.getDisplay(), surfaceControl, bVar);
            oVar.show();
            return oVar;
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.e("SurfaceProjector", java.lang.String.format("Failed to show SurfaceControlPresentation for captureId: %s with error: %s", virtualDisplay.getDisplay().getName(), e9.getMessage()));
            virtualDisplay.release();
            throw new java.lang.IllegalStateException("Failed to show SurfaceControlPresentation", e9);
        }
    }
}
