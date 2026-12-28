package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class w extends g.r implements androidx.appcompat.app.InterfaceC0781d {

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.app.f f7301d;

    /* renamed from: e, reason: collision with root package name */
    private final W.AbstractC0697t.a f7302e;

    public w(android.content.Context context, int i9) {
        super(context, i(context, i9));
        this.f7302e = new W.AbstractC0697t.a() { // from class: androidx.appcompat.app.v
            @Override // W.AbstractC0697t.a
            public final boolean s(android.view.KeyEvent keyEvent) {
                return androidx.appcompat.app.w.this.j(keyEvent);
            }
        };
        androidx.appcompat.app.f h9 = h();
        h9.K(i(context, i9));
        h9.w(null);
    }

    private static int i(android.content.Context context, int i9) {
        if (i9 != 0) {
            return i9;
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        context.getTheme().resolveAttribute(n.AbstractC2960a.f28948w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // g.r, android.app.Dialog
    public void addContentView(android.view.View view, android.view.ViewGroup.LayoutParams layoutParams) {
        f();
        h().e(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC0781d
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        h().x();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        return W.AbstractC0697t.e(this.f7302e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // androidx.appcompat.app.InterfaceC0781d
    public void e(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Dialog
    public android.view.View findViewById(int i9) {
        return h().j(i9);
    }

    public androidx.appcompat.app.f h() {
        if (this.f7301d == null) {
            this.f7301d = androidx.appcompat.app.f.i(this, this);
        }
        return this.f7301d;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        h().t();
    }

    boolean j(android.view.KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean k(int i9) {
        return h().F(i9);
    }

    @Override // g.r, android.app.Dialog
    protected void onCreate(android.os.Bundle bundle) {
        h().s();
        super.onCreate(bundle);
        h().w(bundle);
    }

    @Override // g.r, android.app.Dialog
    protected void onStop() {
        super.onStop();
        h().C();
    }

    @Override // androidx.appcompat.app.InterfaceC0781d
    public androidx.appcompat.view.b p(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(int i9) {
        f();
        h().G(i9);
    }

    @Override // android.app.Dialog
    public void setTitle(java.lang.CharSequence charSequence) {
        super.setTitle(charSequence);
        h().L(charSequence);
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(android.view.View view) {
        f();
        h().H(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i9) {
        super.setTitle(i9);
        h().L(getContext().getString(i9));
    }

    @Override // g.r, android.app.Dialog
    public void setContentView(android.view.View view, android.view.ViewGroup.LayoutParams layoutParams) {
        f();
        h().I(view, layoutParams);
    }
}
