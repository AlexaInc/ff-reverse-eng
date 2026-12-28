package com.google.android.play.deku.screencapture;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.AttachedSurfaceControl;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o extends Presentation {

    /* renamed from: a, reason: collision with root package name */
    private final SurfaceControl f18275a;

    /* renamed from: b, reason: collision with root package name */
    private final b f18276b;

    /* renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnDrawListener f18277c;

    /* renamed from: d, reason: collision with root package name */
    private View f18278d;

    public o(Context context, Display display, SurfaceControl surfaceControl, b bVar) {
        super(context, display);
        this.f18275a = surfaceControl;
        this.f18276b = bVar;
    }

    final /* synthetic */ void a() {
        AttachedSurfaceControl rootSurfaceControl;
        SurfaceControl.Transaction buildReparentTransaction;
        rootSurfaceControl = this.f18278d.getRootSurfaceControl();
        if (rootSurfaceControl == null) {
            Log.e("SurfaceControlPreso", "AttachedSurfaceControl is null because the view is not attached to a window.");
            return;
        }
        try {
            SurfaceControl surfaceControl = this.f18275a;
            buildReparentTransaction = rootSurfaceControl.buildReparentTransaction(surfaceControl);
            try {
                if (buildReparentTransaction == null) {
                    Log.e("SurfaceControlPreso", "Failed to build reparent transaction");
                    return;
                }
                b bVar = this.f18276b;
                buildReparentTransaction.setScale(surfaceControl, bVar.f18258a, bVar.f18259b);
                buildReparentTransaction.apply();
                buildReparentTransaction.close();
            } finally {
            }
        } catch (RuntimeException e5) {
            Log.e("SurfaceControlPreso", "Failed to reparent surface control", e5);
        }
    }

    @Override // android.app.Dialog
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setLayoutParams(layoutParams);
        View view = new View(getContext());
        view.setId(View.generateViewId());
        view.setLayoutParams(layoutParams);
        relativeLayout.addView(view);
        this.f18278d = relativeLayout;
        setContentView(relativeLayout);
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected final void onStart() {
        super.onStart();
        if (this.f18278d != null) {
            this.f18277c = new ViewTreeObserver.OnDrawListener() { // from class: com.google.android.play.deku.screencapture.i
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final /* synthetic */ void onDraw() {
                    o.this.a();
                }
            };
            ViewTreeObserver viewTreeObserver = this.f18278d.getViewTreeObserver();
            ViewTreeObserver.OnDrawListener onDrawListener = this.f18277c;
            onDrawListener.getClass();
            viewTreeObserver.addOnDrawListener(onDrawListener);
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected final void onStop() {
        super.onStop();
        View view = this.f18278d;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserver.OnDrawListener onDrawListener = this.f18277c;
            onDrawListener.getClass();
            viewTreeObserver.removeOnDrawListener(onDrawListener);
            this.f18277c = null;
        }
    }
}
