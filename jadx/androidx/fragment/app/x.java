package androidx.fragment.app;

import W.X;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.F;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.b0;
import n0.AbstractC2196b;
import o0.C2245c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class x {

    /* renamed from: a, reason: collision with root package name */
    private final o f7212a;

    /* renamed from: b, reason: collision with root package name */
    private final y f7213b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f7214c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7215d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f7216e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f7217a;

        a(View view) {
            this.f7217a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f7217a.removeOnAttachStateChangeListener(this);
            X.l0(this.f7217a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7219a;

        static {
            int[] iArr = new int[AbstractC0515k.b.values().length];
            f7219a = iArr;
            try {
                iArr[AbstractC0515k.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7219a[AbstractC0515k.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7219a[AbstractC0515k.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7219a[AbstractC0515k.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    x(o oVar, y yVar, Fragment fragment) {
        this.f7212a = oVar;
        this.f7213b = yVar;
        this.f7214c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f7214c.f6954l1) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f7214c.f6954l1) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f7214c.l1(bundle);
        this.f7212a.j(this.f7214c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f7214c.f6954l1 != null) {
            s();
        }
        if (this.f7214c.f6935c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f7214c.f6935c);
        }
        if (this.f7214c.f6937d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f7214c.f6937d);
        }
        if (!this.f7214c.f6956n1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f7214c.f6956n1);
        }
        return bundle;
    }

    void a() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        fragment.R0(fragment.f6933b);
        o oVar = this.f7212a;
        Fragment fragment2 = this.f7214c;
        oVar.a(fragment2, fragment2.f6933b, false);
    }

    void b() {
        int j5 = this.f7213b.j(this.f7214c);
        Fragment fragment = this.f7214c;
        fragment.f6952k1.addView(fragment.f6954l1, j5);
    }

    void c() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        Fragment fragment2 = fragment.f6945h;
        x xVar = null;
        if (fragment2 != null) {
            x n5 = this.f7213b.n(fragment2.f6941f);
            if (n5 == null) {
                throw new IllegalStateException("Fragment " + this.f7214c + " declared target fragment " + this.f7214c.f6945h + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f7214c;
            fragment3.f6947i = fragment3.f6945h.f6941f;
            fragment3.f6945h = null;
            xVar = n5;
        } else {
            String str = fragment.f6947i;
            if (str != null && (xVar = this.f7213b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f7214c + " declared target fragment " + this.f7214c.f6947i + " that does not belong to this FragmentManager!");
            }
        }
        if (xVar != null) {
            xVar.m();
        }
        Fragment fragment4 = this.f7214c;
        fragment4.f6926X0 = fragment4.f6924W0.s0();
        Fragment fragment5 = this.f7214c;
        fragment5.f6930Z0 = fragment5.f6924W0.v0();
        this.f7212a.g(this.f7214c, false);
        this.f7214c.S0();
        this.f7212a.b(this.f7214c, false);
    }

    int d() {
        Fragment fragment = this.f7214c;
        if (fragment.f6924W0 == null) {
            return fragment.f6931a;
        }
        int i5 = this.f7216e;
        int i6 = b.f7219a[fragment.f6965v1.ordinal()];
        if (i6 != 1) {
            i5 = i6 != 2 ? i6 != 3 ? i6 != 4 ? Math.min(i5, -1) : Math.min(i5, 0) : Math.min(i5, 1) : Math.min(i5, 5);
        }
        Fragment fragment2 = this.f7214c;
        if (fragment2.f6968x) {
            if (fragment2.f6970y) {
                i5 = Math.max(this.f7216e, 2);
                View view = this.f7214c.f6954l1;
                if (view != null && view.getParent() == null) {
                    i5 = Math.min(i5, 2);
                }
            } else {
                i5 = this.f7216e < 4 ? Math.min(i5, fragment2.f6931a) : Math.min(i5, 1);
            }
        }
        if (!this.f7214c.f6953l) {
            i5 = Math.min(i5, 1);
        }
        Fragment fragment3 = this.f7214c;
        ViewGroup viewGroup = fragment3.f6952k1;
        F.e.b l5 = viewGroup != null ? F.n(viewGroup, fragment3.H()).l(this) : null;
        if (l5 == F.e.b.ADDING) {
            i5 = Math.min(i5, 6);
        } else if (l5 == F.e.b.REMOVING) {
            i5 = Math.max(i5, 3);
        } else {
            Fragment fragment4 = this.f7214c;
            if (fragment4.f6964v) {
                i5 = fragment4.d0() ? Math.min(i5, 1) : Math.min(i5, -1);
            }
        }
        Fragment fragment5 = this.f7214c;
        if (fragment5.f6955m1 && fragment5.f6931a < 5) {
            i5 = Math.min(i5, 4);
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i5 + " for " + this.f7214c);
        }
        return i5;
    }

    void e() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        if (fragment.f6962t1) {
            fragment.v1(fragment.f6933b);
            this.f7214c.f6931a = 1;
            return;
        }
        this.f7212a.h(fragment, fragment.f6933b, false);
        Fragment fragment2 = this.f7214c;
        fragment2.V0(fragment2.f6933b);
        o oVar = this.f7212a;
        Fragment fragment3 = this.f7214c;
        oVar.c(fragment3, fragment3.f6933b, false);
    }

    void f() {
        String str;
        if (this.f7214c.f6968x) {
            return;
        }
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        LayoutInflater b12 = fragment.b1(fragment.f6933b);
        Fragment fragment2 = this.f7214c;
        ViewGroup viewGroup = fragment2.f6952k1;
        if (viewGroup == null) {
            int i5 = fragment2.f6934b1;
            if (i5 == 0) {
                viewGroup = null;
            } else {
                if (i5 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f7214c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.f6924W0.o0().e(this.f7214c.f6934b1);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f7214c;
                    if (!fragment3.f6925X) {
                        try {
                            str = fragment3.N().getResourceName(this.f7214c.f6934b1);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f7214c.f6934b1) + " (" + str + ") for fragment " + this.f7214c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C2245c.k(this.f7214c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f7214c;
        fragment4.f6952k1 = viewGroup;
        fragment4.X0(b12, viewGroup, fragment4.f6933b);
        View view = this.f7214c.f6954l1;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f7214c;
            fragment5.f6954l1.setTag(AbstractC2196b.f22351a, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f7214c;
            if (fragment6.f6938d1) {
                fragment6.f6954l1.setVisibility(8);
            }
            if (X.S(this.f7214c.f6954l1)) {
                X.l0(this.f7214c.f6954l1);
            } else {
                View view2 = this.f7214c.f6954l1;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f7214c.o1();
            o oVar = this.f7212a;
            Fragment fragment7 = this.f7214c;
            oVar.m(fragment7, fragment7.f6954l1, fragment7.f6933b, false);
            int visibility = this.f7214c.f6954l1.getVisibility();
            this.f7214c.E1(this.f7214c.f6954l1.getAlpha());
            Fragment fragment8 = this.f7214c;
            if (fragment8.f6952k1 != null && visibility == 0) {
                View findFocus = fragment8.f6954l1.findFocus();
                if (findFocus != null) {
                    this.f7214c.A1(findFocus);
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f7214c);
                    }
                }
                this.f7214c.f6954l1.setAlpha(0.0f);
            }
        }
        this.f7214c.f6931a = 2;
    }

    void g() {
        Fragment f5;
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        boolean z5 = true;
        boolean z6 = fragment.f6964v && !fragment.d0();
        if (z6) {
            Fragment fragment2 = this.f7214c;
            if (!fragment2.f6966w) {
                this.f7213b.B(fragment2.f6941f, null);
            }
        }
        if (!z6 && !this.f7213b.p().q(this.f7214c)) {
            String str = this.f7214c.f6947i;
            if (str != null && (f5 = this.f7213b.f(str)) != null && f5.f6942f1) {
                this.f7214c.f6945h = f5;
            }
            this.f7214c.f6931a = 0;
            return;
        }
        m mVar = this.f7214c.f6926X0;
        if (mVar instanceof b0) {
            z5 = this.f7213b.p().n();
        } else if (mVar.j() instanceof Activity) {
            z5 = true ^ ((Activity) mVar.j()).isChangingConfigurations();
        }
        if ((z6 && !this.f7214c.f6966w) || z5) {
            this.f7213b.p().f(this.f7214c);
        }
        this.f7214c.Y0();
        this.f7212a.d(this.f7214c, false);
        for (x xVar : this.f7213b.k()) {
            if (xVar != null) {
                Fragment k5 = xVar.k();
                if (this.f7214c.f6941f.equals(k5.f6947i)) {
                    k5.f6945h = this.f7214c;
                    k5.f6947i = null;
                }
            }
        }
        Fragment fragment3 = this.f7214c;
        String str2 = fragment3.f6947i;
        if (str2 != null) {
            fragment3.f6945h = this.f7213b.f(str2);
        }
        this.f7213b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f7214c);
        }
        Fragment fragment = this.f7214c;
        ViewGroup viewGroup = fragment.f6952k1;
        if (viewGroup != null && (view = fragment.f6954l1) != null) {
            viewGroup.removeView(view);
        }
        this.f7214c.Z0();
        this.f7212a.n(this.f7214c, false);
        Fragment fragment2 = this.f7214c;
        fragment2.f6952k1 = null;
        fragment2.f6954l1 = null;
        fragment2.f6969x1 = null;
        fragment2.f6971y1.o(null);
        this.f7214c.f6970y = false;
    }

    void i() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f7214c);
        }
        this.f7214c.a1();
        this.f7212a.e(this.f7214c, false);
        Fragment fragment = this.f7214c;
        fragment.f6931a = -1;
        fragment.f6926X0 = null;
        fragment.f6930Z0 = null;
        fragment.f6924W0 = null;
        if ((!fragment.f6964v || fragment.d0()) && !this.f7213b.p().q(this.f7214c)) {
            return;
        }
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f7214c);
        }
        this.f7214c.Z();
    }

    void j() {
        Fragment fragment = this.f7214c;
        if (fragment.f6968x && fragment.f6970y && !fragment.f6927Y) {
            if (FragmentManager.F0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f7214c);
            }
            Fragment fragment2 = this.f7214c;
            fragment2.X0(fragment2.b1(fragment2.f6933b), null, this.f7214c.f6933b);
            View view = this.f7214c.f6954l1;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f7214c;
                fragment3.f6954l1.setTag(AbstractC2196b.f22351a, fragment3);
                Fragment fragment4 = this.f7214c;
                if (fragment4.f6938d1) {
                    fragment4.f6954l1.setVisibility(8);
                }
                this.f7214c.o1();
                o oVar = this.f7212a;
                Fragment fragment5 = this.f7214c;
                oVar.m(fragment5, fragment5.f6954l1, fragment5.f6933b, false);
                this.f7214c.f6931a = 2;
            }
        }
    }

    Fragment k() {
        return this.f7214c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f7215d) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f7215d = true;
            boolean z5 = false;
            while (true) {
                int d5 = d();
                Fragment fragment = this.f7214c;
                int i5 = fragment.f6931a;
                if (d5 == i5) {
                    if (!z5 && i5 == -1 && fragment.f6964v && !fragment.d0() && !this.f7214c.f6966w) {
                        if (FragmentManager.F0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f7214c);
                        }
                        this.f7213b.p().f(this.f7214c);
                        this.f7213b.s(this);
                        if (FragmentManager.F0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f7214c);
                        }
                        this.f7214c.Z();
                    }
                    Fragment fragment2 = this.f7214c;
                    if (fragment2.f6960r1) {
                        if (fragment2.f6954l1 != null && (viewGroup = fragment2.f6952k1) != null) {
                            F n5 = F.n(viewGroup, fragment2.H());
                            if (this.f7214c.f6938d1) {
                                n5.c(this);
                            } else {
                                n5.e(this);
                            }
                        }
                        Fragment fragment3 = this.f7214c;
                        FragmentManager fragmentManager = fragment3.f6924W0;
                        if (fragmentManager != null) {
                            fragmentManager.D0(fragment3);
                        }
                        Fragment fragment4 = this.f7214c;
                        fragment4.f6960r1 = false;
                        fragment4.A0(fragment4.f6938d1);
                        this.f7214c.f6928Y0.H();
                    }
                    this.f7215d = false;
                    return;
                }
                if (d5 <= i5) {
                    switch (i5 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.f6966w && this.f7213b.q(fragment.f6941f) == null) {
                                r();
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f7214c.f6931a = 1;
                            break;
                        case 2:
                            fragment.f6970y = false;
                            fragment.f6931a = 2;
                            break;
                        case 3:
                            if (FragmentManager.F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f7214c);
                            }
                            Fragment fragment5 = this.f7214c;
                            if (fragment5.f6966w) {
                                r();
                            } else if (fragment5.f6954l1 != null && fragment5.f6935c == null) {
                                s();
                            }
                            Fragment fragment6 = this.f7214c;
                            if (fragment6.f6954l1 != null && (viewGroup2 = fragment6.f6952k1) != null) {
                                F.n(viewGroup2, fragment6.H()).d(this);
                            }
                            this.f7214c.f6931a = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.f6931a = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i5 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.f6954l1 != null && (viewGroup3 = fragment.f6952k1) != null) {
                                F.n(viewGroup3, fragment.H()).b(F.e.c.b(this.f7214c.f6954l1.getVisibility()), this);
                            }
                            this.f7214c.f6931a = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.f6931a = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z5 = true;
            }
        } catch (Throwable th) {
            this.f7215d = false;
            throw th;
        }
    }

    void n() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f7214c);
        }
        this.f7214c.g1();
        this.f7212a.f(this.f7214c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f7214c.f6933b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f7214c;
        fragment.f6935c = fragment.f6933b.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f7214c;
        fragment2.f6937d = fragment2.f6933b.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f7214c;
        fragment3.f6947i = fragment3.f6933b.getString("android:target_state");
        Fragment fragment4 = this.f7214c;
        if (fragment4.f6947i != null) {
            fragment4.f6949j = fragment4.f6933b.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f7214c;
        Boolean bool = fragment5.f6939e;
        if (bool != null) {
            fragment5.f6956n1 = bool.booleanValue();
            this.f7214c.f6939e = null;
        } else {
            fragment5.f6956n1 = fragment5.f6933b.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f7214c;
        if (fragment6.f6956n1) {
            return;
        }
        fragment6.f6955m1 = true;
    }

    void p() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f7214c);
        }
        View B5 = this.f7214c.B();
        if (B5 != null && l(B5)) {
            boolean requestFocus = B5.requestFocus();
            if (FragmentManager.F0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(B5);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f7214c);
                sb.append(" resulting in focused view ");
                sb.append(this.f7214c.f6954l1.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f7214c.A1(null);
        this.f7214c.k1();
        this.f7212a.i(this.f7214c, false);
        Fragment fragment = this.f7214c;
        fragment.f6933b = null;
        fragment.f6935c = null;
        fragment.f6937d = null;
    }

    void r() {
        FragmentState fragmentState = new FragmentState(this.f7214c);
        Fragment fragment = this.f7214c;
        if (fragment.f6931a <= -1 || fragmentState.f7096v != null) {
            fragmentState.f7096v = fragment.f6933b;
        } else {
            Bundle q5 = q();
            fragmentState.f7096v = q5;
            if (this.f7214c.f6947i != null) {
                if (q5 == null) {
                    fragmentState.f7096v = new Bundle();
                }
                fragmentState.f7096v.putString("android:target_state", this.f7214c.f6947i);
                int i5 = this.f7214c.f6949j;
                if (i5 != 0) {
                    fragmentState.f7096v.putInt("android:target_req_state", i5);
                }
            }
        }
        this.f7213b.B(this.f7214c.f6941f, fragmentState);
    }

    void s() {
        if (this.f7214c.f6954l1 == null) {
            return;
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f7214c + " with view " + this.f7214c.f6954l1);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f7214c.f6954l1.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f7214c.f6935c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f7214c.f6969x1.h(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f7214c.f6937d = bundle;
    }

    void t(int i5) {
        this.f7216e = i5;
    }

    void u() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f7214c);
        }
        this.f7214c.m1();
        this.f7212a.k(this.f7214c, false);
    }

    void v() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f7214c);
        }
        this.f7214c.n1();
        this.f7212a.l(this.f7214c, false);
    }

    x(o oVar, y yVar, ClassLoader classLoader, l lVar, FragmentState fragmentState) {
        this.f7212a = oVar;
        this.f7213b = yVar;
        Fragment i5 = fragmentState.i(lVar, classLoader);
        this.f7214c = i5;
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + i5);
        }
    }

    x(o oVar, y yVar, Fragment fragment, FragmentState fragmentState) {
        this.f7212a = oVar;
        this.f7213b = yVar;
        this.f7214c = fragment;
        fragment.f6935c = null;
        fragment.f6937d = null;
        fragment.f6929Z = 0;
        fragment.f6970y = false;
        fragment.f6953l = false;
        Fragment fragment2 = fragment.f6945h;
        fragment.f6947i = fragment2 != null ? fragment2.f6941f : null;
        fragment.f6945h = null;
        Bundle bundle = fragmentState.f7096v;
        if (bundle != null) {
            fragment.f6933b = bundle;
        } else {
            fragment.f6933b = new Bundle();
        }
    }
}
