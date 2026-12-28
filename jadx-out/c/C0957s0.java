package c;

/* renamed from: c.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0957s0 extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.E0 f12240a;

    public C0957s0(c.E0 e02) {
        this.f12240a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        int width;
        int height;
        try {
            intent.setExtrasClassLoader(android.view.MotionEvent.class.getClassLoader());
            c.P0.F("recv by UnityPlayerActivity", intent);
            android.app.Activity activity = this.f12240a.f12080a.f12128b;
            if (activity == null) {
                android.util.Log.w("UWVActivityProxy", "on_touch: UnityPlayerActivity is null");
                return;
            }
            android.view.MotionEvent motionEvent = (android.view.MotionEvent) intent.getParcelableExtra("motion_event");
            if (motionEvent == null) {
                android.util.Log.w("UWVActivityProxy", "on_touch: motionEvent is null");
                return;
            }
            c.Q q9 = this.f12240a.f12080a.f12135i;
            if (q9 != null && q9.f12141b) {
                android.view.View rootView = (activity.getWindow() == null || activity.getWindow().getDecorView() == null) ? null : activity.getWindow().getDecorView().getRootView();
                int intExtra = intent.getIntExtra("uwv_width", 0);
                int intExtra2 = intent.getIntExtra("uwv_height", 0);
                if (rootView == null) {
                    width = 0;
                } else {
                    width = rootView.getWidth();
                    if (width <= 0) {
                        width = rootView.getMeasuredWidth();
                    }
                }
                if (rootView == null) {
                    height = 0;
                } else {
                    height = rootView.getHeight();
                    if (height <= 0) {
                        height = rootView.getMeasuredHeight();
                    }
                }
                if (c.P0.f12123p) {
                    if (rootView != null) {
                        android.util.Log.i("UWVActivityProxy", java.lang.String.format("on_touch: scaling motion event: uwv w:%d, h:%d; unity w:%d, h:%d", java.lang.Integer.valueOf(intExtra), java.lang.Integer.valueOf(intExtra2), java.lang.Integer.valueOf(width), java.lang.Integer.valueOf(height)));
                    } else {
                        android.util.Log.w("UWVActivityProxy", "on_touch: scaling motion event but view is null!!!");
                    }
                }
                if (intExtra > 0 && intExtra2 > 0 && width > 0 && height > 0) {
                    float f9 = width / intExtra;
                    float f10 = height / intExtra2;
                    if (f9 > 0.0f && f10 > 0.0f && (java.lang.Math.abs(f9 - 1.0f) >= 1.0E-4f || java.lang.Math.abs(f10 - 1.0f) >= 1.0E-4f)) {
                        try {
                            motionEvent = c.P0.a(motionEvent, f9, f10);
                        } catch (java.lang.Throwable th) {
                            android.util.Log.w("UWVActivityProxy", "scaleMotionEvent", th);
                        }
                    }
                }
            }
            activity.onTouchEvent(motionEvent);
        } catch (java.lang.Throwable th2) {
            android.util.Log.w("UWVActivityProxy", "on_touch", th2);
        }
    }
}
