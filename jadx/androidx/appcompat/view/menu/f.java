package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0441b;
import androidx.appcompat.view.menu.j;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, j.a {

    /* renamed from: a, reason: collision with root package name */
    private e f4569a;

    /* renamed from: b, reason: collision with root package name */
    private DialogInterfaceC0441b f4570b;

    /* renamed from: c, reason: collision with root package name */
    c f4571c;

    /* renamed from: d, reason: collision with root package name */
    private j.a f4572d;

    public f(e eVar) {
        this.f4569a = eVar;
    }

    public void a() {
        DialogInterfaceC0441b dialogInterfaceC0441b = this.f4570b;
        if (dialogInterfaceC0441b != null) {
            dialogInterfaceC0441b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void b(e eVar, boolean z5) {
        if (z5 || eVar == this.f4569a) {
            a();
        }
        j.a aVar = this.f4572d;
        if (aVar != null) {
            aVar.b(eVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean c(e eVar) {
        j.a aVar = this.f4572d;
        if (aVar != null) {
            return aVar.c(eVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        e eVar = this.f4569a;
        DialogInterfaceC0441b.a aVar = new DialogInterfaceC0441b.a(eVar.u());
        c cVar = new c(aVar.b(), AbstractC2192g.f22062j);
        this.f4571c = cVar;
        cVar.g(this);
        this.f4569a.b(this.f4571c);
        aVar.c(this.f4571c.a(), this);
        View y5 = eVar.y();
        if (y5 != null) {
            aVar.d(y5);
        } else {
            aVar.e(eVar.w()).m(eVar.x());
        }
        aVar.j(this);
        DialogInterfaceC0441b a5 = aVar.a();
        this.f4570b = a5;
        a5.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f4570b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f4570b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i5) {
        this.f4569a.M((g) this.f4571c.a().getItem(i5), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f4571c.b(this.f4569a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i5 == 82 || i5 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f4570b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f4570b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f4569a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f4569a.performShortcut(i5, keyEvent, 0);
    }
}
