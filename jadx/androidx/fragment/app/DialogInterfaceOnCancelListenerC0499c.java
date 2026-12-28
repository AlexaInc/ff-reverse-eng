package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DialogInterfaceOnCancelListenerC0499c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: G1, reason: collision with root package name */
    private Handler f7148G1;

    /* renamed from: P1, reason: collision with root package name */
    private boolean f7157P1;

    /* renamed from: R1, reason: collision with root package name */
    private Dialog f7159R1;

    /* renamed from: S1, reason: collision with root package name */
    private boolean f7160S1;

    /* renamed from: T1, reason: collision with root package name */
    private boolean f7161T1;

    /* renamed from: U1, reason: collision with root package name */
    private boolean f7162U1;

    /* renamed from: H1, reason: collision with root package name */
    private Runnable f7149H1 = new a();

    /* renamed from: I1, reason: collision with root package name */
    private DialogInterface.OnCancelListener f7150I1 = new b();

    /* renamed from: J1, reason: collision with root package name */
    private DialogInterface.OnDismissListener f7151J1 = new DialogInterfaceOnDismissListenerC0105c();

    /* renamed from: K1, reason: collision with root package name */
    private int f7152K1 = 0;

    /* renamed from: L1, reason: collision with root package name */
    private int f7153L1 = 0;

    /* renamed from: M1, reason: collision with root package name */
    private boolean f7154M1 = true;

    /* renamed from: N1, reason: collision with root package name */
    private boolean f7155N1 = true;

    /* renamed from: O1, reason: collision with root package name */
    private int f7156O1 = -1;

    /* renamed from: Q1, reason: collision with root package name */
    private androidx.lifecycle.B f7158Q1 = new d();

    /* renamed from: V1, reason: collision with root package name */
    private boolean f7163V1 = false;

    /* renamed from: androidx.fragment.app.c$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC0499c.this.f7151J1.onDismiss(DialogInterfaceOnCancelListenerC0499c.this.f7159R1);
        }
    }

    /* renamed from: androidx.fragment.app.c$b */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0499c.this.f7159R1 != null) {
                DialogInterfaceOnCancelListenerC0499c dialogInterfaceOnCancelListenerC0499c = DialogInterfaceOnCancelListenerC0499c.this;
                dialogInterfaceOnCancelListenerC0499c.onCancel(dialogInterfaceOnCancelListenerC0499c.f7159R1);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC0105c implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC0105c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0499c.this.f7159R1 != null) {
                DialogInterfaceOnCancelListenerC0499c dialogInterfaceOnCancelListenerC0499c = DialogInterfaceOnCancelListenerC0499c.this;
                dialogInterfaceOnCancelListenerC0499c.onDismiss(dialogInterfaceOnCancelListenerC0499c.f7159R1);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$d */
    class d implements androidx.lifecycle.B {
        d() {
        }

        @Override // androidx.lifecycle.B
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(androidx.lifecycle.r rVar) {
            if (rVar == null || !DialogInterfaceOnCancelListenerC0499c.this.f7155N1) {
                return;
            }
            View u12 = DialogInterfaceOnCancelListenerC0499c.this.u1();
            if (u12.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC0499c.this.f7159R1 != null) {
                if (FragmentManager.F0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC0499c.this.f7159R1);
                }
                DialogInterfaceOnCancelListenerC0499c.this.f7159R1.setContentView(u12);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$e */
    class e extends j {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f7168a;

        e(j jVar) {
            this.f7168a = jVar;
        }

        @Override // androidx.fragment.app.j
        public View e(int i5) {
            return this.f7168a.f() ? this.f7168a.e(i5) : DialogInterfaceOnCancelListenerC0499c.this.R1(i5);
        }

        @Override // androidx.fragment.app.j
        public boolean f() {
            return this.f7168a.f() || DialogInterfaceOnCancelListenerC0499c.this.S1();
        }
    }

    private void N1(boolean z5, boolean z6, boolean z7) {
        if (this.f7161T1) {
            return;
        }
        this.f7161T1 = true;
        this.f7162U1 = false;
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f7159R1.dismiss();
            if (!z6) {
                if (Looper.myLooper() == this.f7148G1.getLooper()) {
                    onDismiss(this.f7159R1);
                } else {
                    this.f7148G1.post(this.f7149H1);
                }
            }
        }
        this.f7160S1 = true;
        if (this.f7156O1 >= 0) {
            if (z7) {
                H().U0(this.f7156O1, 1);
            } else {
                H().S0(this.f7156O1, 1, z5);
            }
            this.f7156O1 = -1;
            return;
        }
        z n5 = H().n();
        n5.p(true);
        n5.m(this);
        if (z7) {
            n5.i();
        } else if (z5) {
            n5.h();
        } else {
            n5.g();
        }
    }

    private void T1(Bundle bundle) {
        if (this.f7155N1 && !this.f7163V1) {
            try {
                this.f7157P1 = true;
                Dialog Q12 = Q1(bundle);
                this.f7159R1 = Q12;
                if (this.f7155N1) {
                    W1(Q12, this.f7152K1);
                    Context u5 = u();
                    if (u5 instanceof Activity) {
                        this.f7159R1.setOwnerActivity((Activity) u5);
                    }
                    this.f7159R1.setCancelable(this.f7154M1);
                    this.f7159R1.setOnCancelListener(this.f7150I1);
                    this.f7159R1.setOnDismissListener(this.f7151J1);
                    this.f7163V1 = true;
                } else {
                    this.f7159R1 = null;
                }
                this.f7157P1 = false;
            } catch (Throwable th) {
                this.f7157P1 = false;
                throw th;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i5 = this.f7152K1;
        if (i5 != 0) {
            bundle.putInt("android:style", i5);
        }
        int i6 = this.f7153L1;
        if (i6 != 0) {
            bundle.putInt("android:theme", i6);
        }
        boolean z5 = this.f7154M1;
        if (!z5) {
            bundle.putBoolean("android:cancelable", z5);
        }
        boolean z6 = this.f7155N1;
        if (!z6) {
            bundle.putBoolean("android:showsDialog", z6);
        }
        int i7 = this.f7156O1;
        if (i7 != -1) {
            bundle.putInt("android:backStackId", i7);
        }
    }

    public void M1() {
        N1(false, false, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            this.f7160S1 = false;
            dialog.show();
            View decorView = this.f7159R1.getWindow().getDecorView();
            c0.a(decorView, this);
            d0.a(decorView, this);
            F0.g.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public Dialog O1() {
        return this.f7159R1;
    }

    public int P1() {
        return this.f7153L1;
    }

    @Override // androidx.fragment.app.Fragment
    public void Q0(Bundle bundle) {
        Bundle bundle2;
        super.Q0(bundle);
        if (this.f7159R1 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f7159R1.onRestoreInstanceState(bundle2);
    }

    public Dialog Q1(Bundle bundle) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new g.r(t1(), P1());
    }

    View R1(int i5) {
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            return dialog.findViewById(i5);
        }
        return null;
    }

    boolean S1() {
        return this.f7163V1;
    }

    public final Dialog U1() {
        Dialog O12 = O1();
        if (O12 != null) {
            return O12;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void V1(boolean z5) {
        this.f7155N1 = z5;
    }

    public void W1(Dialog dialog, int i5) {
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // androidx.fragment.app.Fragment
    void X0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.X0(layoutInflater, viewGroup, bundle);
        if (this.f6954l1 != null || this.f7159R1 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f7159R1.onRestoreInstanceState(bundle2);
    }

    public void X1(FragmentManager fragmentManager, String str) {
        this.f7161T1 = false;
        this.f7162U1 = true;
        z n5 = fragmentManager.n();
        n5.p(true);
        n5.d(this, str);
        n5.g();
    }

    @Override // androidx.fragment.app.Fragment
    j h() {
        return new e(super.h());
    }

    @Override // androidx.fragment.app.Fragment
    public void k0(Bundle bundle) {
        super.k0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void n0(Context context) {
        super.n0(context);
        X().j(this.f7158Q1);
        if (this.f7162U1) {
            return;
        }
        this.f7161T1 = false;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f7160S1) {
            return;
        }
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        N1(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        this.f7148G1 = new Handler();
        this.f7155N1 = this.f6934b1 == 0;
        if (bundle != null) {
            this.f7152K1 = bundle.getInt("android:style", 0);
            this.f7153L1 = bundle.getInt("android:theme", 0);
            this.f7154M1 = bundle.getBoolean("android:cancelable", true);
            this.f7155N1 = bundle.getBoolean("android:showsDialog", this.f7155N1);
            this.f7156O1 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void x0() {
        super.x0();
        Dialog dialog = this.f7159R1;
        if (dialog != null) {
            this.f7160S1 = true;
            dialog.setOnDismissListener(null);
            this.f7159R1.dismiss();
            if (!this.f7161T1) {
                onDismiss(this.f7159R1);
            }
            this.f7159R1 = null;
            this.f7163V1 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y0() {
        super.y0();
        if (!this.f7162U1 && !this.f7161T1) {
            this.f7161T1 = true;
        }
        X().n(this.f7158Q1);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater z0(Bundle bundle) {
        LayoutInflater z02 = super.z0(bundle);
        if (this.f7155N1 && !this.f7157P1) {
            T1(bundle);
            if (FragmentManager.F0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f7159R1;
            if (dialog != null) {
                return z02.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.F0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f7155N1) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return z02;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return z02;
    }
}
