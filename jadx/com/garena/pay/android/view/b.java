package com.garena.pay.android.view;

import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private PopupWindow f12172a;

    /* renamed from: b, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f12173b;

    /* renamed from: c, reason: collision with root package name */
    private c f12174c;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            b.this.f12172a.setBackgroundDrawable(null);
            b.this.f12172a = null;
            b.this.e();
        }
    }

    /* renamed from: com.garena.pay.android.view.b$b, reason: collision with other inner class name */
    class ViewOnTouchListenerC0182b implements View.OnTouchListener {
        ViewOnTouchListenerC0182b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            b.this.d();
            return true;
        }
    }

    public interface c {
        void a();
    }

    public b(View view) {
        a aVar = new a();
        this.f12173b = aVar;
        this.f12172a = new PopupWindow(view, -1, -1, true);
        this.f12172a.setBackgroundDrawable(new ColorDrawable(0));
        this.f12172a.setInputMethodMode(1);
        this.f12172a.setFocusable(true);
        this.f12172a.update();
        this.f12172a.setOnDismissListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c cVar = this.f12174c;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void d() {
        PopupWindow popupWindow = this.f12172a;
        if (popupWindow != null) {
            try {
                popupWindow.dismiss();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    public void f(c cVar) {
        this.f12174c = cVar;
    }

    public void g(View view) {
        if (view == null || !com.garena.pay.android.helper.d.d(view.getContext())) {
            return;
        }
        this.f12172a.showAtLocation(view, 17, 0, 0);
    }

    public void h() {
        PopupWindow popupWindow = this.f12172a;
        if (popupWindow != null) {
            try {
                popupWindow.setOnDismissListener(null);
                this.f12172a.dismiss();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    public b(View view, boolean z5, boolean z6) {
        a aVar = new a();
        this.f12173b = aVar;
        this.f12172a = new PopupWindow(view, -1, -1, true);
        this.f12172a.setBackgroundDrawable(new ColorDrawable(0));
        this.f12172a.setInputMethodMode(1);
        this.f12172a.setFocusable(true);
        this.f12172a.update();
        if (z6) {
            this.f12172a.setTouchInterceptor(new ViewOnTouchListenerC0182b());
        }
        this.f12172a.setOnDismissListener(aVar);
    }

    public b(View view, int i5) {
        a aVar = new a();
        this.f12173b = aVar;
        if (i5 == 0 || i5 == 2) {
            this.f12172a = new PopupWindow(view, -2, -2, true);
        }
        if (i5 == 1) {
            this.f12172a = new PopupWindow(view, -1, -2, true);
        }
        this.f12172a.setBackgroundDrawable(new ColorDrawable(0));
        this.f12172a.setFocusable(true);
        this.f12172a.update();
        this.f12172a.setOnDismissListener(aVar);
    }
}
