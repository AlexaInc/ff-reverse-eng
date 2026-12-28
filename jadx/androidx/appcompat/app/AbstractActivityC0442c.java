package androidx.appcompat.app;

import F0.d;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.g0;
import androidx.core.app.AbstractC0471b;
import androidx.core.app.B;
import androidx.fragment.app.AbstractActivityC0504h;
import h.InterfaceC1518b;

/* renamed from: androidx.appcompat.app.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractActivityC0442c extends AbstractActivityC0504h implements InterfaceC0443d, B.a {

    /* renamed from: e1, reason: collision with root package name */
    private f f4336e1;

    /* renamed from: f1, reason: collision with root package name */
    private Resources f4337f1;

    /* renamed from: androidx.appcompat.app.c$a */
    class a implements d.c {
        a() {
        }

        @Override // F0.d.c
        public Bundle a() {
            Bundle bundle = new Bundle();
            AbstractActivityC0442c.this.n0().A(bundle);
            return bundle;
        }
    }

    /* renamed from: androidx.appcompat.app.c$b */
    class b implements InterfaceC1518b {
        b() {
        }

        @Override // h.InterfaceC1518b
        public void a(Context context) {
            f n02 = AbstractActivityC0442c.this.n0();
            n02.s();
            n02.w(AbstractActivityC0442c.this.r().b("androidx:appcompat"));
        }
    }

    public AbstractActivityC0442c() {
        p0();
    }

    private void p0() {
        r().h("androidx:appcompat", new a());
        P(new b());
    }

    private boolean w0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        n0().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(n0().g(context));
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC0440a o02 = o0();
        if (getWindow().hasFeature(0)) {
            if (o02 == null || !o02.g()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.g, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0440a o02 = o0();
        if (keyCode == 82 && o02 != null && o02.p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public void e(androidx.appcompat.view.b bVar) {
    }

    @Override // android.app.Activity
    public View findViewById(int i5) {
        return n0().j(i5);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return n0().p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f4337f1 == null && g0.c()) {
            this.f4337f1 = new g0(this, super.getResources());
        }
        Resources resources = this.f4337f1;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        n0().t();
    }

    @Override // androidx.core.app.B.a
    public Intent j() {
        return androidx.core.app.o.a(this);
    }

    public f n0() {
        if (this.f4336e1 == null) {
            this.f4336e1 = f.h(this, this);
        }
        return this.f4336e1;
    }

    public AbstractC0440a o0() {
        return n0().r();
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        n0().v(configuration);
        if (this.f4337f1 != null) {
            this.f4337f1.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        u0();
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        n0().x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (w0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, g.AbstractActivityC1498j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        AbstractC0440a o02 = o0();
        if (menuItem.getItemId() != 16908332 || o02 == null || (o02.j() & 4) == 0) {
            return false;
        }
        return v0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i5, Menu menu) {
        return super.onMenuOpened(i5, menu);
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i5, Menu menu) {
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        n0().y(bundle);
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        n0().z();
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    protected void onStart() {
        super.onStart();
        n0().B();
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    protected void onStop() {
        super.onStop();
        n0().C();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i5) {
        super.onTitleChanged(charSequence, i5);
        n0().L(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC0440a o02 = o0();
        if (getWindow().hasFeature(0)) {
            if (o02 == null || !o02.q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.appcompat.app.InterfaceC0443d
    public androidx.appcompat.view.b p(b.a aVar) {
        return null;
    }

    public void q0(androidx.core.app.B b5) {
        b5.c(this);
    }

    protected void s0(int i5) {
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    public void setContentView(int i5) {
        U();
        n0().G(i5);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i5) {
        super.setTheme(i5);
        n0().K(i5);
    }

    public void t0(androidx.core.app.B b5) {
    }

    public void u0() {
    }

    public boolean v0() {
        Intent j5 = j();
        if (j5 == null) {
            return false;
        }
        if (!y0(j5)) {
            x0(j5);
            return true;
        }
        androidx.core.app.B e5 = androidx.core.app.B.e(this);
        q0(e5);
        t0(e5);
        e5.f();
        try {
            AbstractC0471b.t(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void x0(Intent intent) {
        androidx.core.app.o.e(this, intent);
    }

    public boolean y0(Intent intent) {
        return androidx.core.app.o.f(this, intent);
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    public void setContentView(View view) {
        U();
        n0().H(view);
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        n0().I(view, layoutParams);
    }

    protected void r0(R.i iVar) {
    }
}
