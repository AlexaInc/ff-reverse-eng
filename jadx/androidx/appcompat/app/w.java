package androidx.appcompat.app;

import W.AbstractC0389t;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import n.AbstractC2186a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class w extends g.r implements InterfaceC0443d {

    /* renamed from: d, reason: collision with root package name */
    private f f4358d;

    /* renamed from: e, reason: collision with root package name */
    private final AbstractC0389t.a f4359e;

    public w(Context context, int i5) {
        super(context, i(context, i5));
        this.f4359e = new AbstractC0389t.a() { // from class: androidx.appcompat.app.v
            @Override // W.AbstractC0389t.a
            public final boolean s(KeyEvent keyEvent) {
                return w.this.j(keyEvent);
            }
        };
        f h5 = h();
        h5.K(i(context, i5));
        h5.w(null);
    }

    private static int i(Context context, int i5) {
        if (i5 != 0) {
            return i5;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC2186a.f21940w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // g.r, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        h().e(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        h().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0389t.e(this.f4359e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public void e(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Dialog
    public View findViewById(int i5) {
        return h().j(i5);
    }

    public f h() {
        if (this.f4358d == null) {
            this.f4358d = f.i(this, this);
        }
        return this.f4358d;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        h().t();
    }

    boolean j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i5) {
        return h().F(i5);
    }

    @Override // g.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        h().s();
        super.onCreate(bundle);
        h().w(bundle);
    }

    @Override // g.r, android.app.Dialog
    protected void onStop() {
        super.onStop();
        h().C();
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public androidx.appcompat.view.b p(b.a aVar) {
        return null;
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(int i5) {
        f();
        h().G(i5);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h().L(charSequence);
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(View view) {
        f();
        h().H(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i5) {
        super.setTitle(i5);
        h().L(getContext().getString(i5));
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        h().I(view, layoutParams);
    }
}
