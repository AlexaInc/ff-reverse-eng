package g;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0523t;
import androidx.lifecycle.c0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class r extends Dialog implements F0.f, androidx.lifecycle.r, InterfaceC1485A {

    /* renamed from: a, reason: collision with root package name */
    private C0523t f18796a;

    /* renamed from: b, reason: collision with root package name */
    private final F0.e f18797b;

    /* renamed from: c, reason: collision with root package name */
    private final y f18798c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, int i5) {
        super(context, i5);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18797b = F0.e.f504d.a(this);
        this.f18798c = new y(new Runnable() { // from class: g.q
            @Override // java.lang.Runnable
            public final void run() {
                r.g(r.this);
            }
        });
    }

    private final C0523t d() {
        C0523t c0523t = this.f18796a;
        if (c0523t != null) {
            return c0523t;
        }
        C0523t c0523t2 = new C0523t(this);
        this.f18796a = c0523t2;
        return c0523t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        f();
        super.addContentView(view, layoutParams);
    }

    @Override // g.InterfaceC1485A
    public final y b() {
        return this.f18798c;
    }

    public void f() {
        Window window = getWindow();
        Intrinsics.c(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window!!.decorView");
        c0.a(decorView, this);
        Window window2 = getWindow();
        Intrinsics.c(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        AbstractC1488D.a(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.c(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        F0.g.a(decorView3, this);
    }

    @Override // androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        return d();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f18798c.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            y yVar = this.f18798c;
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            yVar.n(onBackInvokedDispatcher);
        }
        this.f18797b.d(bundle);
        d().i(AbstractC0515k.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f18797b.e(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        d().i(AbstractC0515k.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        d().i(AbstractC0515k.a.ON_DESTROY);
        this.f18796a = null;
        super.onStop();
    }

    @Override // F0.f
    public F0.d r() {
        return this.f18797b.b();
    }

    @Override // android.app.Dialog
    public void setContentView(int i5) {
        f();
        super.setContentView(i5);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        f();
        super.setContentView(view, layoutParams);
    }
}
