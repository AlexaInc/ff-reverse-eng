package com.google.android.play.deku.screencapture;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o extends android.app.Presentation {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.SurfaceControl f21358a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.deku.screencapture.b f21359b;

    /* renamed from: c, reason: collision with root package name */
    private android.view.ViewTreeObserver.OnDrawListener f21360c;

    /* renamed from: d, reason: collision with root package name */
    private android.view.View f21361d;

    public o(android.content.Context context, android.view.Display display, android.view.SurfaceControl surfaceControl, com.google.android.play.deku.screencapture.b bVar) {
        super(context, display);
        this.f21358a = surfaceControl;
        this.f21359b = bVar;
    }

    final /* synthetic */ void a() {
        android.view.AttachedSurfaceControl rootSurfaceControl;
        android.view.SurfaceControl.Transaction buildReparentTransaction;
        rootSurfaceControl = this.f21361d.getRootSurfaceControl();
        if (rootSurfaceControl == null) {
            android.util.Log.e("SurfaceControlPreso", "AttachedSurfaceControl is null because the view is not attached to a window.");
            return;
        }
        try {
            android.view.SurfaceControl surfaceControl = this.f21358a;
            buildReparentTransaction = rootSurfaceControl.buildReparentTransaction(surfaceControl);
            try {
                if (buildReparentTransaction == null) {
                    android.util.Log.e("SurfaceControlPreso", "Failed to build reparent transaction");
                    return;
                }
                com.google.android.play.deku.screencapture.b bVar = this.f21359b;
                buildReparentTransaction.setScale(surfaceControl, bVar.f21341a, bVar.f21342b);
                buildReparentTransaction.apply();
                buildReparentTransaction.close();
            } finally {
            }
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.e("SurfaceControlPreso", "Failed to reparent surface control", e9);
        }
    }

    @Override // android.app.Dialog
    protected final void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.widget.RelativeLayout.LayoutParams layoutParams = new android.widget.RelativeLayout.LayoutParams(-1, -1);
        android.widget.RelativeLayout relativeLayout = new android.widget.RelativeLayout(getContext());
        relativeLayout.setLayoutParams(layoutParams);
        android.view.View view = new android.view.View(getContext());
        view.setId(android.view.View.generateViewId());
        view.setLayoutParams(layoutParams);
        relativeLayout.addView(view);
        this.f21361d = relativeLayout;
        setContentView(relativeLayout);
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected final void onStart() {
        super.onStart();
        if (this.f21361d != null) {
            this.f21360c = new android.view.ViewTreeObserver.OnDrawListener() { // from class: com.google.android.play.deku.screencapture.i
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final /* synthetic */ void onDraw() {
                    com.google.android.play.deku.screencapture.o.this.a();
                }
            };
            android.view.ViewTreeObserver viewTreeObserver = this.f21361d.getViewTreeObserver();
            android.view.ViewTreeObserver.OnDrawListener onDrawListener = this.f21360c;
            onDrawListener.getClass();
            viewTreeObserver.addOnDrawListener(onDrawListener);
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected final void onStop() {
        super.onStop();
        android.view.View view = this.f21361d;
        if (view != null) {
            android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            android.view.ViewTreeObserver.OnDrawListener onDrawListener = this.f21360c;
            onDrawListener.getClass();
            viewTreeObserver.removeOnDrawListener(onDrawListener);
            this.f21360c = null;
        }
    }
}
