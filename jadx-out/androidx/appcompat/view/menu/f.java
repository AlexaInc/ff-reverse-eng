package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
class f implements android.content.DialogInterface.OnClickListener, android.content.DialogInterface.OnDismissListener, android.content.DialogInterface.OnKeyListener, androidx.appcompat.view.menu.j.a {

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f7512a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.DialogInterfaceC0779b f7513b;

    /* renamed from: c, reason: collision with root package name */
    androidx.appcompat.view.menu.c f7514c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f7515d;

    public f(androidx.appcompat.view.menu.e eVar) {
        this.f7512a = eVar;
    }

    public void a() {
        androidx.appcompat.app.DialogInterfaceC0779b dialogInterfaceC0779b = this.f7513b;
        if (dialogInterfaceC0779b != null) {
            dialogInterfaceC0779b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void b(androidx.appcompat.view.menu.e eVar, boolean z9) {
        if (z9 || eVar == this.f7512a) {
            a();
        }
        androidx.appcompat.view.menu.j.a aVar = this.f7515d;
        if (aVar != null) {
            aVar.b(eVar, z9);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean c(androidx.appcompat.view.menu.e eVar) {
        androidx.appcompat.view.menu.j.a aVar = this.f7515d;
        if (aVar != null) {
            return aVar.c(eVar);
        }
        return false;
    }

    public void d(android.os.IBinder iBinder) {
        androidx.appcompat.view.menu.e eVar = this.f7512a;
        androidx.appcompat.app.DialogInterfaceC0779b.a aVar = new androidx.appcompat.app.DialogInterfaceC0779b.a(eVar.u());
        androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(aVar.b(), n.AbstractC2966g.f29070j);
        this.f7514c = cVar;
        cVar.g(this);
        this.f7512a.b(this.f7514c);
        aVar.c(this.f7514c.a(), this);
        android.view.View y9 = eVar.y();
        if (y9 != null) {
            aVar.d(y9);
        } else {
            aVar.e(eVar.w()).m(eVar.x());
        }
        aVar.j(this);
        androidx.appcompat.app.DialogInterfaceC0779b a9 = aVar.a();
        this.f7513b = a9;
        a9.setOnDismissListener(this);
        android.view.WindowManager.LayoutParams attributes = this.f7513b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f7513b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(android.content.DialogInterface dialogInterface, int i9) {
        this.f7512a.M((androidx.appcompat.view.menu.g) this.f7514c.a().getItem(i9), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(android.content.DialogInterface dialogInterface) {
        this.f7514c.b(this.f7512a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(android.content.DialogInterface dialogInterface, int i9, android.view.KeyEvent keyEvent) {
        android.view.Window window;
        android.view.View decorView;
        android.view.KeyEvent.DispatcherState keyDispatcherState;
        android.view.View decorView2;
        android.view.KeyEvent.DispatcherState keyDispatcherState2;
        if (i9 == 82 || i9 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                android.view.Window window2 = this.f7513b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f7513b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f7512a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f7512a.performShortcut(i9, keyEvent, 0);
    }
}
