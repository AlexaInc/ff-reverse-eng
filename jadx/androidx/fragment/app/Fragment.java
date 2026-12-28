package androidx.fragment.app;

import W.AbstractC0391u;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.AbstractC0527x;
import androidx.lifecycle.C0523t;
import androidx.lifecycle.InterfaceC0513i;
import androidx.lifecycle.InterfaceC0519o;
import androidx.lifecycle.M;
import androidx.lifecycle.P;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import i.AbstractC1590c;
import i.InterfaceC1588a;
import j.AbstractC1600a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o0.C2245c;
import t0.AbstractC2364a;
import t0.C2365b;
import v.InterfaceC2419a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Fragment implements F0.f, ComponentCallbacks, View.OnCreateContextMenuListener, b0, InterfaceC0513i, androidx.lifecycle.r {

    /* renamed from: F1, reason: collision with root package name */
    static final Object f6918F1 = new Object();

    /* renamed from: A1, reason: collision with root package name */
    F0.e f6919A1;

    /* renamed from: B1, reason: collision with root package name */
    private int f6920B1;

    /* renamed from: W0, reason: collision with root package name */
    FragmentManager f6924W0;

    /* renamed from: X, reason: collision with root package name */
    boolean f6925X;

    /* renamed from: X0, reason: collision with root package name */
    androidx.fragment.app.m f6926X0;

    /* renamed from: Y, reason: collision with root package name */
    boolean f6927Y;

    /* renamed from: Z, reason: collision with root package name */
    int f6929Z;

    /* renamed from: Z0, reason: collision with root package name */
    Fragment f6930Z0;

    /* renamed from: a1, reason: collision with root package name */
    int f6932a1;

    /* renamed from: b, reason: collision with root package name */
    Bundle f6933b;

    /* renamed from: b1, reason: collision with root package name */
    int f6934b1;

    /* renamed from: c, reason: collision with root package name */
    SparseArray f6935c;

    /* renamed from: c1, reason: collision with root package name */
    String f6936c1;

    /* renamed from: d, reason: collision with root package name */
    Bundle f6937d;

    /* renamed from: d1, reason: collision with root package name */
    boolean f6938d1;

    /* renamed from: e, reason: collision with root package name */
    Boolean f6939e;

    /* renamed from: e1, reason: collision with root package name */
    boolean f6940e1;

    /* renamed from: f1, reason: collision with root package name */
    boolean f6942f1;

    /* renamed from: g, reason: collision with root package name */
    Bundle f6943g;

    /* renamed from: g1, reason: collision with root package name */
    boolean f6944g1;

    /* renamed from: h, reason: collision with root package name */
    Fragment f6945h;

    /* renamed from: h1, reason: collision with root package name */
    boolean f6946h1;

    /* renamed from: j, reason: collision with root package name */
    int f6949j;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f6950j1;

    /* renamed from: k1, reason: collision with root package name */
    ViewGroup f6952k1;

    /* renamed from: l, reason: collision with root package name */
    boolean f6953l;

    /* renamed from: l1, reason: collision with root package name */
    View f6954l1;

    /* renamed from: m1, reason: collision with root package name */
    boolean f6955m1;

    /* renamed from: o1, reason: collision with root package name */
    j f6957o1;

    /* renamed from: p1, reason: collision with root package name */
    Handler f6958p1;

    /* renamed from: r1, reason: collision with root package name */
    boolean f6960r1;

    /* renamed from: s1, reason: collision with root package name */
    LayoutInflater f6961s1;

    /* renamed from: t1, reason: collision with root package name */
    boolean f6962t1;

    /* renamed from: u1, reason: collision with root package name */
    public String f6963u1;

    /* renamed from: v, reason: collision with root package name */
    boolean f6964v;

    /* renamed from: w, reason: collision with root package name */
    boolean f6966w;

    /* renamed from: w1, reason: collision with root package name */
    C0523t f6967w1;

    /* renamed from: x, reason: collision with root package name */
    boolean f6968x;

    /* renamed from: x1, reason: collision with root package name */
    D f6969x1;

    /* renamed from: y, reason: collision with root package name */
    boolean f6970y;

    /* renamed from: z1, reason: collision with root package name */
    X.c f6972z1;

    /* renamed from: a, reason: collision with root package name */
    int f6931a = -1;

    /* renamed from: f, reason: collision with root package name */
    String f6941f = UUID.randomUUID().toString();

    /* renamed from: i, reason: collision with root package name */
    String f6947i = null;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f6951k = null;

    /* renamed from: Y0, reason: collision with root package name */
    FragmentManager f6928Y0 = new u();

    /* renamed from: i1, reason: collision with root package name */
    boolean f6948i1 = true;

    /* renamed from: n1, reason: collision with root package name */
    boolean f6956n1 = true;

    /* renamed from: q1, reason: collision with root package name */
    Runnable f6959q1 = new b();

    /* renamed from: v1, reason: collision with root package name */
    AbstractC0515k.b f6965v1 = AbstractC0515k.b.RESUMED;

    /* renamed from: y1, reason: collision with root package name */
    androidx.lifecycle.A f6971y1 = new androidx.lifecycle.A();

    /* renamed from: C1, reason: collision with root package name */
    private final AtomicInteger f6921C1 = new AtomicInteger();

    /* renamed from: D1, reason: collision with root package name */
    private final ArrayList f6922D1 = new ArrayList();

    /* renamed from: E1, reason: collision with root package name */
    private final m f6923E1 = new c();

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        final Bundle f6973a;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f6973a = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeBundle(this.f6973a);
        }
    }

    class a extends ActivityResultLauncher {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f6974a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC1600a f6975b;

        a(AtomicReference atomicReference, AbstractC1600a abstractC1600a) {
            this.f6974a = atomicReference;
            this.f6975b = abstractC1600a;
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void b(Object obj, androidx.core.app.c cVar) {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f6974a.get();
            if (activityResultLauncher == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            activityResultLauncher.b(obj, cVar);
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        public void c() {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f6974a.getAndSet(null);
            if (activityResultLauncher != null) {
                activityResultLauncher.c();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.I1();
        }
    }

    class c extends m {
        c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            Fragment.this.f6919A1.c();
            M.c(Fragment.this);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.e(false);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ F f6980a;

        e(F f5) {
            this.f6980a = f5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6980a.g();
        }
    }

    class f extends androidx.fragment.app.j {
        f() {
        }

        @Override // androidx.fragment.app.j
        public View e(int i5) {
            View view = Fragment.this.f6954l1;
            if (view != null) {
                return view.findViewById(i5);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.j
        public boolean f() {
            return Fragment.this.f6954l1 != null;
        }
    }

    class g implements InterfaceC0519o {
        g() {
        }

        @Override // androidx.lifecycle.InterfaceC0519o
        public void d(androidx.lifecycle.r rVar, AbstractC0515k.a aVar) {
            View view;
            if (aVar != AbstractC0515k.a.ON_STOP || (view = Fragment.this.f6954l1) == null) {
                return;
            }
            k.a(view);
        }
    }

    class h implements InterfaceC2419a {
        h() {
        }

        @Override // v.InterfaceC2419a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC1590c apply(Void r32) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.f6926X0;
            return obj instanceof i.d ? ((i.d) obj).h() : fragment.s1().h();
        }
    }

    class i extends m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2419a f6985a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicReference f6986b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1600a f6987c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC1588a f6988d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(InterfaceC2419a interfaceC2419a, AtomicReference atomicReference, AbstractC1600a abstractC1600a, InterfaceC1588a interfaceC1588a) {
            super(null);
            this.f6985a = interfaceC2419a;
            this.f6986b = atomicReference;
            this.f6987c = abstractC1600a;
            this.f6988d = interfaceC1588a;
        }

        @Override // androidx.fragment.app.Fragment.m
        void a() {
            String l5 = Fragment.this.l();
            this.f6986b.set(((AbstractC1590c) this.f6985a.apply(null)).l(l5, Fragment.this, this.f6987c, this.f6988d));
        }
    }

    static class j {

        /* renamed from: a, reason: collision with root package name */
        View f6990a;

        /* renamed from: b, reason: collision with root package name */
        boolean f6991b;

        /* renamed from: c, reason: collision with root package name */
        int f6992c;

        /* renamed from: d, reason: collision with root package name */
        int f6993d;

        /* renamed from: e, reason: collision with root package name */
        int f6994e;

        /* renamed from: f, reason: collision with root package name */
        int f6995f;

        /* renamed from: g, reason: collision with root package name */
        int f6996g;

        /* renamed from: h, reason: collision with root package name */
        ArrayList f6997h;

        /* renamed from: i, reason: collision with root package name */
        ArrayList f6998i;

        /* renamed from: j, reason: collision with root package name */
        Object f6999j = null;

        /* renamed from: k, reason: collision with root package name */
        Object f7000k;

        /* renamed from: l, reason: collision with root package name */
        Object f7001l;

        /* renamed from: m, reason: collision with root package name */
        Object f7002m;

        /* renamed from: n, reason: collision with root package name */
        Object f7003n;

        /* renamed from: o, reason: collision with root package name */
        Object f7004o;

        /* renamed from: p, reason: collision with root package name */
        Boolean f7005p;

        /* renamed from: q, reason: collision with root package name */
        Boolean f7006q;

        /* renamed from: r, reason: collision with root package name */
        float f7007r;

        /* renamed from: s, reason: collision with root package name */
        View f7008s;

        /* renamed from: t, reason: collision with root package name */
        boolean f7009t;

        j() {
            Object obj = Fragment.f6918F1;
            this.f7000k = obj;
            this.f7001l = null;
            this.f7002m = obj;
            this.f7003n = null;
            this.f7004o = obj;
            this.f7007r = 1.0f;
            this.f7008s = null;
        }
    }

    static class k {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    public static class l extends RuntimeException {
        public l(String str, Exception exc) {
            super(str, exc);
        }
    }

    private static abstract class m {
        private m() {
        }

        abstract void a();

        /* synthetic */ m(b bVar) {
            this();
        }
    }

    public Fragment() {
        Y();
    }

    private int E() {
        AbstractC0515k.b bVar = this.f6965v1;
        return (bVar == AbstractC0515k.b.INITIALIZED || this.f6930Z0 == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f6930Z0.E());
    }

    private Fragment V(boolean z5) {
        String str;
        if (z5) {
            C2245c.i(this);
        }
        Fragment fragment = this.f6945h;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f6924W0;
        if (fragmentManager == null || (str = this.f6947i) == null) {
            return null;
        }
        return fragmentManager.d0(str);
    }

    private void Y() {
        this.f6967w1 = new C0523t(this);
        this.f6919A1 = F0.e.a(this);
        this.f6972z1 = null;
        if (this.f6922D1.contains(this.f6923E1)) {
            return;
        }
        r1(this.f6923E1);
    }

    public static Fragment a0(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) androidx.fragment.app.l.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.z1(bundle);
            return fragment;
        } catch (IllegalAccessException e5) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e5);
        } catch (InstantiationException e6) {
            throw new l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e6);
        } catch (NoSuchMethodException e7) {
            throw new l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e7);
        } catch (InvocationTargetException e8) {
            throw new l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e8);
        }
    }

    private j j() {
        if (this.f6957o1 == null) {
            this.f6957o1 = new j();
        }
        return this.f6957o1;
    }

    private ActivityResultLauncher p1(AbstractC1600a abstractC1600a, InterfaceC2419a interfaceC2419a, InterfaceC1588a interfaceC1588a) {
        if (this.f6931a <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            r1(new i(interfaceC2419a, atomicReference, abstractC1600a, interfaceC1588a));
            return new a(atomicReference, abstractC1600a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    private void r1(m mVar) {
        if (this.f6931a >= 0) {
            mVar.a();
        } else {
            this.f6922D1.add(mVar);
        }
    }

    private void w1() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f6954l1 != null) {
            x1(this.f6933b);
        }
        this.f6933b = null;
    }

    androidx.core.app.A A() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void A0(boolean z5) {
    }

    void A1(View view) {
        j().f7008s = view;
    }

    View B() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f7008s;
    }

    public void B0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f6950j1 = true;
    }

    public void B1(boolean z5) {
        if (this.f6946h1 != z5) {
            this.f6946h1 = z5;
            if (!b0() || c0()) {
                return;
            }
            this.f6926X0.z();
        }
    }

    public final Object C() {
        androidx.fragment.app.m mVar = this.f6926X0;
        if (mVar == null) {
            return null;
        }
        return mVar.t();
    }

    public void C0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f6950j1 = true;
        androidx.fragment.app.m mVar = this.f6926X0;
        Activity g5 = mVar == null ? null : mVar.g();
        if (g5 != null) {
            this.f6950j1 = false;
            B0(g5, attributeSet, bundle);
        }
    }

    void C1(int i5) {
        if (this.f6957o1 == null && i5 == 0) {
            return;
        }
        j();
        this.f6957o1.f6996g = i5;
    }

    public LayoutInflater D(Bundle bundle) {
        androidx.fragment.app.m mVar = this.f6926X0;
        if (mVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater x5 = mVar.x();
        AbstractC0391u.a(x5, this.f6928Y0.t0());
        return x5;
    }

    public void D0(boolean z5) {
    }

    void D1(boolean z5) {
        if (this.f6957o1 == null) {
            return;
        }
        j().f6991b = z5;
    }

    public boolean E0(MenuItem menuItem) {
        return false;
    }

    void E1(float f5) {
        j().f7007r = f5;
    }

    int F() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f6996g;
    }

    public void F0(Menu menu) {
    }

    public void F1(boolean z5) {
        C2245c.j(this);
        this.f6942f1 = z5;
        FragmentManager fragmentManager = this.f6924W0;
        if (fragmentManager == null) {
            this.f6944g1 = true;
        } else if (z5) {
            fragmentManager.j(this);
        } else {
            fragmentManager.Z0(this);
        }
    }

    public final Fragment G() {
        return this.f6930Z0;
    }

    public void G0() {
        this.f6950j1 = true;
    }

    void G1(ArrayList arrayList, ArrayList arrayList2) {
        j();
        j jVar = this.f6957o1;
        jVar.f6997h = arrayList;
        jVar.f6998i = arrayList2;
    }

    public final FragmentManager H() {
        FragmentManager fragmentManager = this.f6924W0;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void H0(boolean z5) {
    }

    public void H1(Intent intent, int i5, Bundle bundle) {
        if (this.f6926X0 != null) {
            H().N0(this, intent, i5, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    boolean I() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return false;
        }
        return jVar.f6991b;
    }

    public void I0(Menu menu) {
    }

    public void I1() {
        if (this.f6957o1 == null || !j().f7009t) {
            return;
        }
        if (this.f6926X0 == null) {
            j().f7009t = false;
        } else if (Looper.myLooper() != this.f6926X0.p().getLooper()) {
            this.f6926X0.p().postAtFrontOfQueue(new d());
        } else {
            e(true);
        }
    }

    int J() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f6994e;
    }

    public void J0(boolean z5) {
    }

    int K() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f6995f;
    }

    public void K0(int i5, String[] strArr, int[] iArr) {
    }

    float L() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.f7007r;
    }

    public void L0() {
        this.f6950j1 = true;
    }

    public Object M() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f7002m;
        return obj == f6918F1 ? z() : obj;
    }

    public void M0(Bundle bundle) {
    }

    public final Resources N() {
        return t1().getResources();
    }

    public void N0() {
        this.f6950j1 = true;
    }

    public final boolean O() {
        C2245c.h(this);
        return this.f6942f1;
    }

    public void O0() {
        this.f6950j1 = true;
    }

    public Object P() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f7000k;
        return obj == f6918F1 ? w() : obj;
    }

    public void P0(View view, Bundle bundle) {
    }

    public Object Q() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f7003n;
    }

    public void Q0(Bundle bundle) {
        this.f6950j1 = true;
    }

    public Object R() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f7004o;
        return obj == f6918F1 ? Q() : obj;
    }

    void R0(Bundle bundle) {
        this.f6928Y0.P0();
        this.f6931a = 3;
        this.f6950j1 = false;
        k0(bundle);
        if (this.f6950j1) {
            w1();
            this.f6928Y0.w();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    ArrayList S() {
        ArrayList arrayList;
        j jVar = this.f6957o1;
        return (jVar == null || (arrayList = jVar.f6997h) == null) ? new ArrayList() : arrayList;
    }

    void S0() {
        ArrayList arrayList = this.f6922D1;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((m) obj).a();
        }
        this.f6922D1.clear();
        this.f6928Y0.l(this.f6926X0, h(), this);
        this.f6931a = 0;
        this.f6950j1 = false;
        n0(this.f6926X0.j());
        if (this.f6950j1) {
            this.f6924W0.G(this);
            this.f6928Y0.x();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    ArrayList T() {
        ArrayList arrayList;
        j jVar = this.f6957o1;
        return (jVar == null || (arrayList = jVar.f6998i) == null) ? new ArrayList() : arrayList;
    }

    void T0(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public final String U(int i5) {
        return N().getString(i5);
    }

    boolean U0(MenuItem menuItem) {
        if (this.f6938d1) {
            return false;
        }
        if (p0(menuItem)) {
            return true;
        }
        return this.f6928Y0.z(menuItem);
    }

    void V0(Bundle bundle) {
        this.f6928Y0.P0();
        this.f6931a = 1;
        this.f6950j1 = false;
        this.f6967w1.a(new g());
        this.f6919A1.d(bundle);
        q0(bundle);
        this.f6962t1 = true;
        if (this.f6950j1) {
            this.f6967w1.i(AbstractC0515k.a.ON_CREATE);
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onCreate()");
    }

    public View W() {
        return this.f6954l1;
    }

    boolean W0(Menu menu, MenuInflater menuInflater) {
        boolean z5 = false;
        if (this.f6938d1) {
            return false;
        }
        if (this.f6946h1 && this.f6948i1) {
            t0(menu, menuInflater);
            z5 = true;
        }
        return this.f6928Y0.B(menu, menuInflater) | z5;
    }

    public AbstractC0527x X() {
        return this.f6971y1;
    }

    void X0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f6928Y0.P0();
        this.f6927Y = true;
        this.f6969x1 = new D(this, m());
        View u02 = u0(layoutInflater, viewGroup, bundle);
        this.f6954l1 = u02;
        if (u02 == null) {
            if (this.f6969x1.d()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f6969x1 = null;
        } else {
            this.f6969x1.c();
            c0.a(this.f6954l1, this.f6969x1);
            d0.a(this.f6954l1, this.f6969x1);
            F0.g.a(this.f6954l1, this.f6969x1);
            this.f6971y1.o(this.f6969x1);
        }
    }

    void Y0() {
        this.f6928Y0.C();
        this.f6967w1.i(AbstractC0515k.a.ON_DESTROY);
        this.f6931a = 0;
        this.f6950j1 = false;
        this.f6962t1 = false;
        v0();
        if (this.f6950j1) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void Z() {
        Y();
        this.f6963u1 = this.f6941f;
        this.f6941f = UUID.randomUUID().toString();
        this.f6953l = false;
        this.f6964v = false;
        this.f6968x = false;
        this.f6970y = false;
        this.f6925X = false;
        this.f6929Z = 0;
        this.f6924W0 = null;
        this.f6928Y0 = new u();
        this.f6926X0 = null;
        this.f6932a1 = 0;
        this.f6934b1 = 0;
        this.f6936c1 = null;
        this.f6938d1 = false;
        this.f6940e1 = false;
    }

    void Z0() {
        this.f6928Y0.D();
        if (this.f6954l1 != null && this.f6969x1.getLifecycle().b().b(AbstractC0515k.b.CREATED)) {
            this.f6969x1.a(AbstractC0515k.a.ON_DESTROY);
        }
        this.f6931a = 1;
        this.f6950j1 = false;
        x0();
        if (this.f6950j1) {
            androidx.loader.app.a.b(this).d();
            this.f6927Y = false;
        } else {
            throw new H("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    void a1() {
        this.f6931a = -1;
        this.f6950j1 = false;
        y0();
        this.f6961s1 = null;
        if (this.f6950j1) {
            if (this.f6928Y0.E0()) {
                return;
            }
            this.f6928Y0.C();
            this.f6928Y0 = new u();
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDetach()");
    }

    public final boolean b0() {
        return this.f6926X0 != null && this.f6953l;
    }

    LayoutInflater b1(Bundle bundle) {
        LayoutInflater z02 = z0(bundle);
        this.f6961s1 = z02;
        return z02;
    }

    public final boolean c0() {
        if (this.f6938d1) {
            return true;
        }
        FragmentManager fragmentManager = this.f6924W0;
        return fragmentManager != null && fragmentManager.I0(this.f6930Z0);
    }

    void c1() {
        onLowMemory();
    }

    final boolean d0() {
        return this.f6929Z > 0;
    }

    void d1(boolean z5) {
        D0(z5);
    }

    void e(boolean z5) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        j jVar = this.f6957o1;
        if (jVar != null) {
            jVar.f7009t = false;
        }
        if (this.f6954l1 == null || (viewGroup = this.f6952k1) == null || (fragmentManager = this.f6924W0) == null) {
            return;
        }
        F n5 = F.n(viewGroup, fragmentManager);
        n5.p();
        if (z5) {
            this.f6926X0.p().post(new e(n5));
        } else {
            n5.g();
        }
        Handler handler = this.f6958p1;
        if (handler != null) {
            handler.removeCallbacks(this.f6959q1);
            this.f6958p1 = null;
        }
    }

    public final boolean e0() {
        if (!this.f6948i1) {
            return false;
        }
        FragmentManager fragmentManager = this.f6924W0;
        return fragmentManager == null || fragmentManager.J0(this.f6930Z0);
    }

    boolean e1(MenuItem menuItem) {
        if (this.f6938d1) {
            return false;
        }
        if (this.f6946h1 && this.f6948i1 && E0(menuItem)) {
            return true;
        }
        return this.f6928Y0.I(menuItem);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public X.c f() {
        Application application;
        if (this.f6924W0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f6972z1 == null) {
            Context applicationContext = t1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.F0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + t1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f6972z1 = new P(application, this, s());
        }
        return this.f6972z1;
    }

    boolean f0() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return false;
        }
        return jVar.f7009t;
    }

    void f1(Menu menu) {
        if (this.f6938d1) {
            return;
        }
        if (this.f6946h1 && this.f6948i1) {
            F0(menu);
        }
        this.f6928Y0.J(menu);
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public AbstractC2364a g() {
        Application application;
        Context applicationContext = t1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.F0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + t1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C2365b c2365b = new C2365b();
        if (application != null) {
            c2365b.c(X.a.f7314g, application);
        }
        c2365b.c(M.f7282a, this);
        c2365b.c(M.f7283b, this);
        if (s() != null) {
            c2365b.c(M.f7284c, s());
        }
        return c2365b;
    }

    public final boolean g0() {
        return this.f6964v;
    }

    void g1() {
        this.f6928Y0.L();
        if (this.f6954l1 != null) {
            this.f6969x1.a(AbstractC0515k.a.ON_PAUSE);
        }
        this.f6967w1.i(AbstractC0515k.a.ON_PAUSE);
        this.f6931a = 6;
        this.f6950j1 = false;
        G0();
        if (this.f6950j1) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onPause()");
    }

    @Override // androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        return this.f6967w1;
    }

    androidx.fragment.app.j h() {
        return new f();
    }

    public final boolean h0() {
        return this.f6931a >= 7;
    }

    void h1(boolean z5) {
        H0(z5);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f6932a1));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f6934b1));
        printWriter.print(" mTag=");
        printWriter.println(this.f6936c1);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f6931a);
        printWriter.print(" mWho=");
        printWriter.print(this.f6941f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f6929Z);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f6953l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f6964v);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f6968x);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f6970y);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f6938d1);
        printWriter.print(" mDetached=");
        printWriter.print(this.f6940e1);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f6948i1);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f6946h1);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f6942f1);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f6956n1);
        if (this.f6924W0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f6924W0);
        }
        if (this.f6926X0 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f6926X0);
        }
        if (this.f6930Z0 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f6930Z0);
        }
        if (this.f6943g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f6943g);
        }
        if (this.f6933b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f6933b);
        }
        if (this.f6935c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f6935c);
        }
        if (this.f6937d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f6937d);
        }
        Fragment V5 = V(false);
        if (V5 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(V5);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f6949j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(I());
        if (v() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(v());
        }
        if (y() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(y());
        }
        if (J() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(J());
        }
        if (K() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(K());
        }
        if (this.f6952k1 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f6952k1);
        }
        if (this.f6954l1 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f6954l1);
        }
        if (q() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(q());
        }
        if (u() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f6928Y0 + ":");
        this.f6928Y0.V(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean i0() {
        FragmentManager fragmentManager = this.f6924W0;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.M0();
    }

    boolean i1(Menu menu) {
        boolean z5 = false;
        if (this.f6938d1) {
            return false;
        }
        if (this.f6946h1 && this.f6948i1) {
            I0(menu);
            z5 = true;
        }
        return this.f6928Y0.N(menu) | z5;
    }

    void j0() {
        this.f6928Y0.P0();
    }

    void j1() {
        boolean K02 = this.f6924W0.K0(this);
        Boolean bool = this.f6951k;
        if (bool == null || bool.booleanValue() != K02) {
            this.f6951k = Boolean.valueOf(K02);
            J0(K02);
            this.f6928Y0.O();
        }
    }

    Fragment k(String str) {
        return str.equals(this.f6941f) ? this : this.f6928Y0.h0(str);
    }

    public void k0(Bundle bundle) {
        this.f6950j1 = true;
    }

    void k1() {
        this.f6928Y0.P0();
        this.f6928Y0.Z(true);
        this.f6931a = 7;
        this.f6950j1 = false;
        L0();
        if (!this.f6950j1) {
            throw new H("Fragment " + this + " did not call through to super.onResume()");
        }
        C0523t c0523t = this.f6967w1;
        AbstractC0515k.a aVar = AbstractC0515k.a.ON_RESUME;
        c0523t.i(aVar);
        if (this.f6954l1 != null) {
            this.f6969x1.a(aVar);
        }
        this.f6928Y0.P();
    }

    String l() {
        return "fragment_" + this.f6941f + "_rq#" + this.f6921C1.getAndIncrement();
    }

    public void l0(int i5, int i6, Intent intent) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i5 + " resultCode: " + i6 + " data: " + intent);
        }
    }

    void l1(Bundle bundle) {
        M0(bundle);
        this.f6919A1.e(bundle);
        Bundle d12 = this.f6928Y0.d1();
        if (d12 != null) {
            bundle.putParcelable("android:support:fragments", d12);
        }
    }

    @Override // androidx.lifecycle.b0
    public a0 m() {
        if (this.f6924W0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (E() != AbstractC0515k.b.INITIALIZED.ordinal()) {
            return this.f6924W0.A0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public void m0(Activity activity) {
        this.f6950j1 = true;
    }

    void m1() {
        this.f6928Y0.P0();
        this.f6928Y0.Z(true);
        this.f6931a = 5;
        this.f6950j1 = false;
        N0();
        if (!this.f6950j1) {
            throw new H("Fragment " + this + " did not call through to super.onStart()");
        }
        C0523t c0523t = this.f6967w1;
        AbstractC0515k.a aVar = AbstractC0515k.a.ON_START;
        c0523t.i(aVar);
        if (this.f6954l1 != null) {
            this.f6969x1.a(aVar);
        }
        this.f6928Y0.Q();
    }

    public final AbstractActivityC0504h n() {
        androidx.fragment.app.m mVar = this.f6926X0;
        if (mVar == null) {
            return null;
        }
        return (AbstractActivityC0504h) mVar.g();
    }

    public void n0(Context context) {
        this.f6950j1 = true;
        androidx.fragment.app.m mVar = this.f6926X0;
        Activity g5 = mVar == null ? null : mVar.g();
        if (g5 != null) {
            this.f6950j1 = false;
            m0(g5);
        }
    }

    void n1() {
        this.f6928Y0.S();
        if (this.f6954l1 != null) {
            this.f6969x1.a(AbstractC0515k.a.ON_STOP);
        }
        this.f6967w1.i(AbstractC0515k.a.ON_STOP);
        this.f6931a = 4;
        this.f6950j1 = false;
        O0();
        if (this.f6950j1) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onStop()");
    }

    public boolean o() {
        Boolean bool;
        j jVar = this.f6957o1;
        if (jVar == null || (bool = jVar.f7006q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void o0(Fragment fragment) {
    }

    void o1() {
        P0(this.f6954l1, this.f6933b);
        this.f6928Y0.T();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f6950j1 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        s1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f6950j1 = true;
    }

    public boolean p() {
        Boolean bool;
        j jVar = this.f6957o1;
        if (jVar == null || (bool = jVar.f7005p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean p0(MenuItem menuItem) {
        return false;
    }

    View q() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f6990a;
    }

    public void q0(Bundle bundle) {
        this.f6950j1 = true;
        v1(bundle);
        if (this.f6928Y0.L0(1)) {
            return;
        }
        this.f6928Y0.A();
    }

    public final ActivityResultLauncher q1(AbstractC1600a abstractC1600a, InterfaceC1588a interfaceC1588a) {
        return p1(abstractC1600a, new h(), interfaceC1588a);
    }

    @Override // F0.f
    public final F0.d r() {
        return this.f6919A1.b();
    }

    public Animation r0(int i5, boolean z5, int i6) {
        return null;
    }

    public final Bundle s() {
        return this.f6943g;
    }

    public Animator s0(int i5, boolean z5, int i6) {
        return null;
    }

    public final AbstractActivityC0504h s1() {
        AbstractActivityC0504h n5 = n();
        if (n5 != null) {
            return n5;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public void startActivityForResult(Intent intent, int i5) {
        H1(intent, i5, null);
    }

    public final FragmentManager t() {
        if (this.f6926X0 != null) {
            return this.f6928Y0;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public void t0(Menu menu, MenuInflater menuInflater) {
    }

    public final Context t1() {
        Context u5 = u();
        if (u5 != null) {
            return u5;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f6941f);
        if (this.f6932a1 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6932a1));
        }
        if (this.f6936c1 != null) {
            sb.append(" tag=");
            sb.append(this.f6936c1);
        }
        sb.append(")");
        return sb.toString();
    }

    public Context u() {
        androidx.fragment.app.m mVar = this.f6926X0;
        if (mVar == null) {
            return null;
        }
        return mVar.j();
    }

    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5 = this.f6920B1;
        if (i5 != 0) {
            return layoutInflater.inflate(i5, viewGroup, false);
        }
        return null;
    }

    public final View u1() {
        View W5 = W();
        if (W5 != null) {
            return W5;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    int v() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f6992c;
    }

    public void v0() {
        this.f6950j1 = true;
    }

    void v1(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f6928Y0.b1(parcelable);
        this.f6928Y0.A();
    }

    public Object w() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f6999j;
    }

    public void w0() {
    }

    androidx.core.app.A x() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        jVar.getClass();
        return null;
    }

    public void x0() {
        this.f6950j1 = true;
    }

    final void x1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f6935c;
        if (sparseArray != null) {
            this.f6954l1.restoreHierarchyState(sparseArray);
            this.f6935c = null;
        }
        if (this.f6954l1 != null) {
            this.f6969x1.e(this.f6937d);
            this.f6937d = null;
        }
        this.f6950j1 = false;
        Q0(bundle);
        if (this.f6950j1) {
            if (this.f6954l1 != null) {
                this.f6969x1.a(AbstractC0515k.a.ON_CREATE);
            }
        } else {
            throw new H("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    int y() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return 0;
        }
        return jVar.f6993d;
    }

    public void y0() {
        this.f6950j1 = true;
    }

    void y1(int i5, int i6, int i7, int i8) {
        if (this.f6957o1 == null && i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            return;
        }
        j().f6992c = i5;
        j().f6993d = i6;
        j().f6994e = i7;
        j().f6995f = i8;
    }

    public Object z() {
        j jVar = this.f6957o1;
        if (jVar == null) {
            return null;
        }
        return jVar.f7001l;
    }

    public LayoutInflater z0(Bundle bundle) {
        return D(bundle);
    }

    public void z1(Bundle bundle) {
        if (this.f6924W0 != null && i0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f6943g = bundle;
    }
}
