package com.garena.pay.android.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private android.widget.PopupWindow f15255a;

    /* renamed from: b, reason: collision with root package name */
    private final android.widget.PopupWindow.OnDismissListener f15256b;

    /* renamed from: c, reason: collision with root package name */
    private com.garena.pay.android.view.b.c f15257c;

    class a implements android.widget.PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            com.garena.pay.android.view.b.this.f15255a.setBackgroundDrawable(null);
            com.garena.pay.android.view.b.this.f15255a = null;
            com.garena.pay.android.view.b.this.e();
        }
    }

    /* renamed from: com.garena.pay.android.view.b$b, reason: collision with other inner class name */
    class ViewOnTouchListenerC0250b implements android.view.View.OnTouchListener {
        ViewOnTouchListenerC0250b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            com.garena.pay.android.view.b.this.d();
            return true;
        }
    }

    public interface c {
        void a();
    }

    public b(android.view.View view) {
        com.garena.pay.android.view.b.a aVar = new com.garena.pay.android.view.b.a();
        this.f15256b = aVar;
        this.f15255a = new android.widget.PopupWindow(view, -1, -1, true);
        this.f15255a.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        this.f15255a.setInputMethodMode(1);
        this.f15255a.setFocusable(true);
        this.f15255a.update();
        this.f15255a.setOnDismissListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        com.garena.pay.android.view.b.c cVar = this.f15257c;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void d() {
        android.widget.PopupWindow popupWindow = this.f15255a;
        if (popupWindow != null) {
            try {
                popupWindow.dismiss();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public void f(com.garena.pay.android.view.b.c cVar) {
        this.f15257c = cVar;
    }

    public void g(android.view.View view) {
        if (view == null || !com.garena.pay.android.helper.d.d(view.getContext())) {
            return;
        }
        this.f15255a.showAtLocation(view, 17, 0, 0);
    }

    public void h() {
        android.widget.PopupWindow popupWindow = this.f15255a;
        if (popupWindow != null) {
            try {
                popupWindow.setOnDismissListener(null);
                this.f15255a.dismiss();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public b(android.view.View view, boolean z9, boolean z10) {
        com.garena.pay.android.view.b.a aVar = new com.garena.pay.android.view.b.a();
        this.f15256b = aVar;
        this.f15255a = new android.widget.PopupWindow(view, -1, -1, true);
        this.f15255a.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        this.f15255a.setInputMethodMode(1);
        this.f15255a.setFocusable(true);
        this.f15255a.update();
        if (z10) {
            this.f15255a.setTouchInterceptor(new com.garena.pay.android.view.b.ViewOnTouchListenerC0250b());
        }
        this.f15255a.setOnDismissListener(aVar);
    }

    public b(android.view.View view, int i9) {
        com.garena.pay.android.view.b.a aVar = new com.garena.pay.android.view.b.a();
        this.f15256b = aVar;
        if (i9 == 0 || i9 == 2) {
            this.f15255a = new android.widget.PopupWindow(view, -2, -2, true);
        }
        if (i9 == 1) {
            this.f15255a = new android.widget.PopupWindow(view, -1, -2, true);
        }
        this.f15255a.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        this.f15255a.setFocusable(true);
        this.f15255a.update();
        this.f15255a.setOnDismissListener(aVar);
    }
}
