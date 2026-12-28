package com.google.android.play.deku.screencapture;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final h f18267a;

    /* renamed from: b, reason: collision with root package name */
    private final q f18268b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f18269c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f18270d;

    /* renamed from: e, reason: collision with root package name */
    private View f18271e;

    /* renamed from: f, reason: collision with root package name */
    private SurfaceControl f18272f;

    public g(Context context) {
        h hVar = new h();
        q qVar = new q(context, d.f18264a);
        this.f18269c = new ConcurrentHashMap();
        this.f18270d = new Object();
        this.f18271e = null;
        this.f18272f = null;
        this.f18267a = hVar;
        this.f18268b = qVar;
    }

    private static final float d(int i5, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Cannot calculate scale factor: parent root view dimension is zero.");
        }
        if (i5 > i6) {
            Log.w("ScreenCaptureManager", "Upscaling is not supported. Setting scale factor to 1.0f.");
            return 1.0f;
        }
        return i5 / i6;
    }

    public final void a(View view) {
        synchronized (this.f18270d) {
            try {
                this.f18271e = view;
                if (Build.VERSION.SDK_INT >= 33) {
                    Map map = this.f18269c;
                    if (!map.isEmpty()) {
                        h hVar = this.f18267a;
                        SurfaceControl b5 = hVar.b(view);
                        if (b5 == null) {
                            Log.w("ScreenCaptureManager", "Failed to get SurfaceControl for new root view.");
                        } else {
                            this.f18272f = b5;
                            for (c cVar : map.values()) {
                                cVar.f18262c.release();
                                SurfaceControl c5 = hVar.c(b5);
                                cVar.f18262c = c5;
                                cVar.f18263d.dismiss();
                                try {
                                    q qVar = this.f18268b;
                                    VirtualDisplay virtualDisplay = cVar.f18261b;
                                    e eVar = cVar.f18260a;
                                    cVar.f18263d = qVar.b(virtualDisplay, c5, new b(d(eVar.f18265a, view.getWidth()), d(eVar.f18266b, view.getHeight())));
                                } catch (RuntimeException e5) {
                                    c5.release();
                                    throw new IllegalStateException("Failed to create/show SurfaceControlPresentation", e5);
                                }
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void b(Bundle bundle) {
        Object obj = this.f18270d;
        long j5 = bundle.getLong("deku_capture_session_id");
        synchronized (obj) {
            try {
                View view = this.f18271e;
                if (view == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(j5).length() + 57);
                    sb.append("rootView is null, cannot get SurfaceControl for session: ");
                    sb.append(j5);
                    Log.w("ScreenCaptureManager", sb.toString());
                    return;
                }
                h hVar = this.f18267a;
                hVar.a();
                if (this.f18272f == null) {
                    this.f18272f = hVar.b(view);
                }
                Map map = this.f18269c;
                Long valueOf = Long.valueOf(j5);
                if (map.containsKey(valueOf)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j5).length() + 45);
                    sb2.append("Capture resources already exist for session: ");
                    sb2.append(j5);
                    Log.d("ScreenCaptureManager", sb2.toString());
                    return;
                }
                SurfaceControl c5 = hVar.c(this.f18272f);
                Surface surface = (Surface) bundle.getParcelable("deku_capture_surface");
                if (surface == null) {
                    Log.w("ScreenCaptureManager", "Surface is null, cannot create VirtualDisplay");
                    return;
                }
                int i5 = bundle.getInt("deku_capture_surface_width");
                int i6 = bundle.getInt("deku_capture_surface_height");
                q qVar = this.f18268b;
                StringBuilder sb3 = new StringBuilder(String.valueOf(j5).length() + 14);
                sb3.append("ScreenCapture_");
                sb3.append(j5);
                VirtualDisplay a5 = qVar.a(sb3.toString(), surface, i5, i6);
                map.put(valueOf, new c(new e(i5, i6), a5, c5, qVar.b(a5, c5, new b(d(i5, view.getWidth()), d(i6, view.getHeight())))));
                if (Log.isLoggable("ScreenCaptureManager", 3)) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(j5).length() + 39);
                    sb4.append("Capture resources created for session: ");
                    sb4.append(j5);
                    Log.d("ScreenCaptureManager", sb4.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Bundle bundle) {
        SurfaceControl surfaceControl;
        Object obj = this.f18270d;
        long j5 = bundle.getLong("deku_capture_session_id");
        synchronized (obj) {
            try {
                Map map = this.f18269c;
                Long valueOf = Long.valueOf(j5);
                c cVar = (c) map.get(valueOf);
                if (cVar != null) {
                    cVar.f18262c.release();
                    cVar.f18261b.release();
                    cVar.f18263d.dismiss();
                    map.remove(valueOf);
                    StringBuilder sb = new StringBuilder(String.valueOf(j5).length() + 39);
                    sb.append("Capture resources removed for session: ");
                    sb.append(j5);
                    Log.d("ScreenCaptureManager", sb.toString());
                }
                if (map.isEmpty() && (surfaceControl = this.f18272f) != null) {
                    this.f18267a.d(surfaceControl);
                    this.f18272f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
