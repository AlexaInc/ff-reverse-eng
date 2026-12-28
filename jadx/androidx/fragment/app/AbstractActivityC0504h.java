package androidx.fragment.app;

import F0.d;
import W.InterfaceC0395w;
import W.InterfaceC0400z;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.core.app.AbstractC0471b;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0523t;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import g.AbstractActivityC1498j;
import g.InterfaceC1485A;
import h.InterfaceC1518b;
import i.AbstractC1590c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractActivityC0504h extends AbstractActivityC1498j implements AbstractC0471b.e, AbstractC0471b.f {

    /* renamed from: b1, reason: collision with root package name */
    boolean f7176b1;

    /* renamed from: c1, reason: collision with root package name */
    boolean f7177c1;

    /* renamed from: Z0, reason: collision with root package name */
    final k f7174Z0 = k.b(new a());

    /* renamed from: a1, reason: collision with root package name */
    final C0523t f7175a1 = new C0523t(this);

    /* renamed from: d1, reason: collision with root package name */
    boolean f7178d1 = true;

    /* renamed from: androidx.fragment.app.h$a */
    class a extends m implements F0.f, InterfaceC0395w, androidx.core.app.v, androidx.core.app.w, androidx.core.content.e, androidx.core.content.f, w, b0, InterfaceC1485A, i.d {
        public a() {
            super(AbstractActivityC0504h.this);
        }

        public void A() {
            AbstractActivityC0504h.this.V();
        }

        @Override // androidx.fragment.app.m
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC0504h t() {
            return AbstractActivityC0504h.this;
        }

        @Override // androidx.fragment.app.w
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            AbstractActivityC0504h.this.l0(fragment);
        }

        @Override // g.InterfaceC1485A
        public g.y b() {
            return AbstractActivityC0504h.this.b();
        }

        @Override // androidx.core.app.v
        public void d(V.a aVar) {
            AbstractActivityC0504h.this.d(aVar);
        }

        @Override // androidx.fragment.app.j
        public View e(int i5) {
            return AbstractActivityC0504h.this.findViewById(i5);
        }

        @Override // androidx.fragment.app.j
        public boolean f() {
            Window window = AbstractActivityC0504h.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.lifecycle.r
        public AbstractC0515k getLifecycle() {
            return AbstractActivityC0504h.this.f7175a1;
        }

        @Override // i.d
        public AbstractC1590c h() {
            return AbstractActivityC0504h.this.h();
        }

        @Override // androidx.core.app.v
        public void i(V.a aVar) {
            AbstractActivityC0504h.this.i(aVar);
        }

        @Override // androidx.core.content.e
        public void k(V.a aVar) {
            AbstractActivityC0504h.this.k(aVar);
        }

        @Override // W.InterfaceC0395w
        public void l(InterfaceC0400z interfaceC0400z) {
            AbstractActivityC0504h.this.l(interfaceC0400z);
        }

        @Override // androidx.lifecycle.b0
        public a0 m() {
            return AbstractActivityC0504h.this.m();
        }

        @Override // androidx.core.content.f
        public void n(V.a aVar) {
            AbstractActivityC0504h.this.n(aVar);
        }

        @Override // androidx.core.content.f
        public void o(V.a aVar) {
            AbstractActivityC0504h.this.o(aVar);
        }

        @Override // androidx.core.app.w
        public void q(V.a aVar) {
            AbstractActivityC0504h.this.q(aVar);
        }

        @Override // F0.f
        public F0.d r() {
            return AbstractActivityC0504h.this.r();
        }

        @Override // androidx.fragment.app.m
        public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC0504h.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.content.e
        public void u(V.a aVar) {
            AbstractActivityC0504h.this.u(aVar);
        }

        @Override // androidx.core.app.w
        public void v(V.a aVar) {
            AbstractActivityC0504h.this.v(aVar);
        }

        @Override // W.InterfaceC0395w
        public void w(InterfaceC0400z interfaceC0400z) {
            AbstractActivityC0504h.this.w(interfaceC0400z);
        }

        @Override // androidx.fragment.app.m
        public LayoutInflater x() {
            return AbstractActivityC0504h.this.getLayoutInflater().cloneInContext(AbstractActivityC0504h.this);
        }

        @Override // androidx.fragment.app.m
        public void z() {
            A();
        }
    }

    public AbstractActivityC0504h() {
        i0();
    }

    public static /* synthetic */ Bundle d0(AbstractActivityC0504h abstractActivityC0504h) {
        abstractActivityC0504h.j0();
        abstractActivityC0504h.f7175a1.i(AbstractC0515k.a.ON_STOP);
        return new Bundle();
    }

    private void i0() {
        r().h("android:support:lifecycle", new d.c() { // from class: androidx.fragment.app.d
            @Override // F0.d.c
            public final Bundle a() {
                return AbstractActivityC0504h.d0(AbstractActivityC0504h.this);
            }
        });
        k(new V.a() { // from class: androidx.fragment.app.e
            @Override // V.a
            public final void accept(Object obj) {
                AbstractActivityC0504h.this.f7174Z0.m();
            }
        });
        Q(new V.a() { // from class: androidx.fragment.app.f
            @Override // V.a
            public final void accept(Object obj) {
                AbstractActivityC0504h.this.f7174Z0.m();
            }
        });
        P(new InterfaceC1518b() { // from class: androidx.fragment.app.g
            @Override // h.InterfaceC1518b
            public final void a(Context context) {
                AbstractActivityC0504h.this.f7174Z0.a(null);
            }
        });
    }

    private static boolean k0(FragmentManager fragmentManager, AbstractC0515k.b bVar) {
        boolean z5 = false;
        for (Fragment fragment : fragmentManager.r0()) {
            if (fragment != null) {
                if (fragment.C() != null) {
                    z5 |= k0(fragment.t(), bVar);
                }
                D d5 = fragment.f6969x1;
                if (d5 != null && d5.getLifecycle().b().b(AbstractC0515k.b.STARTED)) {
                    fragment.f6969x1.i(bVar);
                    z5 = true;
                }
                if (fragment.f6967w1.b().b(AbstractC0515k.b.STARTED)) {
                    fragment.f6967w1.n(bVar);
                    z5 = true;
                }
            }
        }
        return z5;
    }

    @Override // androidx.core.app.AbstractC0471b.f
    public final void a(int i5) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (x(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f7176b1);
            printWriter.print(" mResumed=");
            printWriter.print(this.f7177c1);
            printWriter.print(" mStopped=");
            printWriter.print(this.f7178d1);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f7174Z0.l().V(str, fileDescriptor, printWriter, strArr);
        }
    }

    final View f0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f7174Z0.n(view, str, context, attributeSet);
    }

    public FragmentManager g0() {
        return this.f7174Z0.l();
    }

    public androidx.loader.app.a h0() {
        return androidx.loader.app.a.b(this);
    }

    void j0() {
        while (k0(g0(), AbstractC0515k.b.CREATED)) {
        }
    }

    public void l0(Fragment fragment) {
    }

    protected void m0() {
        this.f7175a1.i(AbstractC0515k.a.ON_RESUME);
        this.f7174Z0.h();
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        this.f7174Z0.m();
        super.onActivityResult(i5, i6, intent);
    }

    @Override // g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7175a1.i(AbstractC0515k.a.ON_CREATE);
        this.f7174Z0.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View f02 = f0(view, str, context, attributeSet);
        return f02 == null ? super.onCreateView(view, str, context, attributeSet) : f02;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f7174Z0.f();
        this.f7175a1.i(AbstractC0515k.a.ON_DESTROY);
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 == 6) {
            return this.f7174Z0.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f7177c1 = false;
        this.f7174Z0.g();
        this.f7175a1.i(AbstractC0515k.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m0();
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity, androidx.core.app.AbstractC0471b.e
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        this.f7174Z0.m();
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f7174Z0.m();
        super.onResume();
        this.f7177c1 = true;
        this.f7174Z0.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f7174Z0.m();
        super.onStart();
        this.f7178d1 = false;
        if (!this.f7176b1) {
            this.f7176b1 = true;
            this.f7174Z0.c();
        }
        this.f7174Z0.k();
        this.f7175a1.i(AbstractC0515k.a.ON_START);
        this.f7174Z0.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f7174Z0.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f7178d1 = true;
        j0();
        this.f7174Z0.j();
        this.f7175a1.i(AbstractC0515k.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View f02 = f0(null, str, context, attributeSet);
        return f02 == null ? super.onCreateView(str, context, attributeSet) : f02;
    }
}
