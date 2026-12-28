package c;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: c.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0611s0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9248a;

    public C0611s0(E0 e02) {
        this.f9248a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int width;
        int height;
        try {
            intent.setExtrasClassLoader(MotionEvent.class.getClassLoader());
            P0.F("recv by UnityPlayerActivity", intent);
            Activity activity = this.f9248a.f9088a.f9136b;
            if (activity == null) {
                Log.w("UWVActivityProxy", "on_touch: UnityPlayerActivity is null");
                return;
            }
            MotionEvent motionEvent = (MotionEvent) intent.getParcelableExtra("motion_event");
            if (motionEvent == null) {
                Log.w("UWVActivityProxy", "on_touch: motionEvent is null");
                return;
            }
            Q q5 = this.f9248a.f9088a.f9143i;
            if (q5 != null && q5.f9149b) {
                View rootView = (activity.getWindow() == null || activity.getWindow().getDecorView() == null) ? null : activity.getWindow().getDecorView().getRootView();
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
                if (P0.f9131p) {
                    if (rootView != null) {
                        Log.i("UWVActivityProxy", String.format("on_touch: scaling motion event: uwv w:%d, h:%d; unity w:%d, h:%d", Integer.valueOf(intExtra), Integer.valueOf(intExtra2), Integer.valueOf(width), Integer.valueOf(height)));
                    } else {
                        Log.w("UWVActivityProxy", "on_touch: scaling motion event but view is null!!!");
                    }
                }
                if (intExtra > 0 && intExtra2 > 0 && width > 0 && height > 0) {
                    float f5 = width / intExtra;
                    float f6 = height / intExtra2;
                    if (f5 > 0.0f && f6 > 0.0f && (Math.abs(f5 - 1.0f) >= 1.0E-4f || Math.abs(f6 - 1.0f) >= 1.0E-4f)) {
                        try {
                            motionEvent = P0.a(motionEvent, f5, f6);
                        } catch (Throwable th) {
                            Log.w("UWVActivityProxy", "scaleMotionEvent", th);
                        }
                    }
                }
            }
            activity.onTouchEvent(motionEvent);
        } catch (Throwable th2) {
            Log.w("UWVActivityProxy", "on_touch", th2);
        }
    }
}
