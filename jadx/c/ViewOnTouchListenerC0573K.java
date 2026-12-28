package c;

import android.content.Intent;
import android.graphics.Insets;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.K, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ViewOnTouchListenerC0573K implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9117a;

    public ViewOnTouchListenerC0573K(UnityWebViewActivity unityWebViewActivity) {
        this.f9117a = unityWebViewActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Insets insets;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        UnityWebViewActivity unityWebViewActivity = this.f9117a;
        boolean z5 = UnityWebViewActivity.f12369w;
        Intent f5 = unityWebViewActivity.f("on_touch");
        if (UnityWebViewActivity.f12371y) {
            Log.i("UWVActivity", String.format("onTouch: event: x:% f, y: %f", Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY())));
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (Build.VERSION.SDK_INT >= 30 && (insets = this.f9117a.f12378g) != null) {
            if (UnityWebViewActivity.f12371y) {
                i7 = insets.left;
                Integer valueOf = Integer.valueOf(i7);
                i8 = this.f9117a.f12378g.right;
                Integer valueOf2 = Integer.valueOf(i8);
                i9 = this.f9117a.f12378g.top;
                Integer valueOf3 = Integer.valueOf(i9);
                i10 = this.f9117a.f12378g.bottom;
                Log.i("UWVActivity", String.format("onTouch: system bar window insets: <: %d, >: %d, ^: %d, _: %d", valueOf, valueOf2, valueOf3, Integer.valueOf(i10)));
                Q q5 = this.f9117a.f12372a;
                if (q5 != null && !q5.f9148a) {
                    Float valueOf4 = Float.valueOf(x5);
                    Float valueOf5 = Float.valueOf(y5);
                    i11 = this.f9117a.f12378g.left;
                    Integer valueOf6 = Integer.valueOf(i11);
                    i12 = this.f9117a.f12378g.top;
                    Log.i("UWVActivity", String.format("onTouch: biasing by insets: x:%f, y: %f; bias: %d, %d", valueOf4, valueOf5, valueOf6, Integer.valueOf(i12)));
                }
            }
            UnityWebViewActivity unityWebViewActivity2 = this.f9117a;
            Q q6 = unityWebViewActivity2.f12372a;
            if (q6 != null && !q6.f9148a) {
                Insets insets2 = unityWebViewActivity2.f12378g;
                i5 = insets2.left;
                x5 -= i5;
                i6 = insets2.top;
                y5 -= i6;
            }
        }
        Q q7 = this.f9117a.f12372a;
        if (q7 != null && q7.f9149b && UnityWebViewActivity.f12371y) {
            if (view != null) {
                Float valueOf7 = Float.valueOf(x5);
                Float valueOf8 = Float.valueOf(y5);
                int width = view.getWidth();
                if (width <= 0) {
                    width = view.getMeasuredWidth();
                }
                Integer valueOf9 = Integer.valueOf(width);
                int height = view.getHeight();
                if (height <= 0) {
                    height = view.getMeasuredHeight();
                }
                Log.i("UWVActivity", String.format("onTouch: prepare coords scaling: x:%f, y: %f; base: x:%d, y:%d", valueOf7, valueOf8, valueOf9, Integer.valueOf(height)));
            } else {
                Log.w("UWVActivity", "onTouch: prepare coords scaling: view is null!!!");
            }
        }
        Q q8 = this.f9117a.f12372a;
        if (q8 != null && q8.f9149b && view != null) {
            int width2 = view.getWidth();
            if (width2 <= 0) {
                width2 = view.getMeasuredWidth();
            }
            int height2 = view.getHeight();
            if (height2 <= 0) {
                height2 = view.getMeasuredHeight();
            }
            if (width2 > 0 && height2 > 0) {
                f5.putExtra("uwv_width", width2);
                f5.putExtra("uwv_height", height2);
            }
        }
        motionEvent.setLocation(x5, y5);
        f5.putExtra("motion_event", motionEvent);
        this.f9117a.o(f5);
        return true;
    }
}
