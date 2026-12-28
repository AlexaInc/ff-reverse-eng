package androidx.fragment.app;

import F0.d;
import W.InterfaceC0395w;
import W.InterfaceC0400z;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.z;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import com.appff.haptic.base.Utils;
import g.InterfaceC1485A;
import i.AbstractC1590c;
import i.InterfaceC1588a;
import j$.util.DesugarCollections;
import j.AbstractC1600a;
import j.C1601b;
import j.C1602c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import n0.AbstractC2196b;
import o0.C2245c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FragmentManager {

    /* renamed from: S, reason: collision with root package name */
    private static boolean f7015S;

    /* renamed from: D, reason: collision with root package name */
    private ActivityResultLauncher f7019D;

    /* renamed from: E, reason: collision with root package name */
    private ActivityResultLauncher f7020E;

    /* renamed from: F, reason: collision with root package name */
    private ActivityResultLauncher f7021F;

    /* renamed from: H, reason: collision with root package name */
    private boolean f7023H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f7024I;

    /* renamed from: J, reason: collision with root package name */
    private boolean f7025J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f7026K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f7027L;

    /* renamed from: M, reason: collision with root package name */
    private ArrayList f7028M;

    /* renamed from: N, reason: collision with root package name */
    private ArrayList f7029N;

    /* renamed from: O, reason: collision with root package name */
    private ArrayList f7030O;

    /* renamed from: P, reason: collision with root package name */
    private v f7031P;

    /* renamed from: Q, reason: collision with root package name */
    private C2245c.C0241c f7032Q;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7035b;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f7037d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f7038e;

    /* renamed from: g, reason: collision with root package name */
    private g.y f7040g;

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f7046m;

    /* renamed from: v, reason: collision with root package name */
    private m f7055v;

    /* renamed from: w, reason: collision with root package name */
    private androidx.fragment.app.j f7056w;

    /* renamed from: x, reason: collision with root package name */
    private Fragment f7057x;

    /* renamed from: y, reason: collision with root package name */
    Fragment f7058y;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f7034a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final y f7036c = new y();

    /* renamed from: f, reason: collision with root package name */
    private final n f7039f = new n(this);

    /* renamed from: h, reason: collision with root package name */
    private final g.w f7041h = new b(false);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f7042i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    private final Map f7043j = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    private final Map f7044k = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    private final Map f7045l = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final o f7047n = new o(this);

    /* renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f7048o = new CopyOnWriteArrayList();

    /* renamed from: p, reason: collision with root package name */
    private final V.a f7049p = new V.a() { // from class: androidx.fragment.app.p
        @Override // V.a
        public final void accept(Object obj) {
            FragmentManager.e(FragmentManager.this, (Configuration) obj);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private final V.a f7050q = new V.a() { // from class: androidx.fragment.app.q
        @Override // V.a
        public final void accept(Object obj) {
            FragmentManager.a(FragmentManager.this, (Integer) obj);
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private final V.a f7051r = new V.a() { // from class: androidx.fragment.app.r
        @Override // V.a
        public final void accept(Object obj) {
            FragmentManager.d(FragmentManager.this, (androidx.core.app.n) obj);
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private final V.a f7052s = new V.a() { // from class: androidx.fragment.app.s
        @Override // V.a
        public final void accept(Object obj) {
            FragmentManager.c(FragmentManager.this, (androidx.core.app.y) obj);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final InterfaceC0400z f7053t = new c();

    /* renamed from: u, reason: collision with root package name */
    int f7054u = -1;

    /* renamed from: z, reason: collision with root package name */
    private androidx.fragment.app.l f7059z = null;

    /* renamed from: A, reason: collision with root package name */
    private androidx.fragment.app.l f7016A = new d();

    /* renamed from: B, reason: collision with root package name */
    private G f7017B = null;

    /* renamed from: C, reason: collision with root package name */
    private G f7018C = new e();

    /* renamed from: G, reason: collision with root package name */
    ArrayDeque f7022G = new ArrayDeque();

    /* renamed from: R, reason: collision with root package name */
    private Runnable f7033R = new f();

    class a implements InterfaceC1588a {
        a() {
        }

        @Override // i.InterfaceC1588a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                iArr[i5] = ((Boolean) arrayList.get(i5)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7022G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfo.f7060a;
            int i6 = launchedFragmentInfo.f7061b;
            Fragment i7 = FragmentManager.this.f7036c.i(str);
            if (i7 != null) {
                i7.K0(i6, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends g.w {
        b(boolean z5) {
            super(z5);
        }

        @Override // g.w
        public void d() {
            FragmentManager.this.B0();
        }
    }

    class c implements InterfaceC0400z {
        c() {
        }

        @Override // W.InterfaceC0400z
        public boolean a(MenuItem menuItem) {
            return FragmentManager.this.I(menuItem);
        }

        @Override // W.InterfaceC0400z
        public void b(Menu menu) {
            FragmentManager.this.J(menu);
        }

        @Override // W.InterfaceC0400z
        public void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.B(menu, menuInflater);
        }

        @Override // W.InterfaceC0400z
        public void d(Menu menu) {
            FragmentManager.this.N(menu);
        }
    }

    class d extends androidx.fragment.app.l {
        d() {
        }

        @Override // androidx.fragment.app.l
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.s0().c(FragmentManager.this.s0().j(), str, null);
        }
    }

    class e implements G {
        e() {
        }

        @Override // androidx.fragment.app.G
        public F a(ViewGroup viewGroup) {
            return new C0498b(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.Z(true);
        }
    }

    class g implements w {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f7068a;

        g(Fragment fragment) {
            this.f7068a = fragment;
        }

        @Override // androidx.fragment.app.w
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f7068a.o0(fragment);
        }
    }

    class h implements InterfaceC1588a {
        h() {
        }

        @Override // i.InterfaceC1588a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7022G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfo.f7060a;
            int i5 = launchedFragmentInfo.f7061b;
            Fragment i6 = FragmentManager.this.f7036c.i(str);
            if (i6 != null) {
                i6.l0(i5, activityResult.l(), activityResult.i());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements InterfaceC1588a {
        i() {
        }

        @Override // i.InterfaceC1588a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7022G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfo.f7060a;
            int i5 = launchedFragmentInfo.f7061b;
            Fragment i6 = FragmentManager.this.f7036c.i(str);
            if (i6 != null) {
                i6.l0(i5, activityResult.l(), activityResult.i());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends AbstractC1600a {
        j() {
        }

        @Override // j.AbstractC1600a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent i5 = intentSenderRequest.i();
            if (i5 != null && (bundleExtra = i5.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                i5.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (i5.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.n()).b(null).c(intentSenderRequest.m(), intentSenderRequest.l()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // j.AbstractC1600a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i5, Intent intent) {
            return new ActivityResult(i5, intent);
        }
    }

    interface k {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    private class l implements k {

        /* renamed from: a, reason: collision with root package name */
        final String f7072a;

        /* renamed from: b, reason: collision with root package name */
        final int f7073b;

        /* renamed from: c, reason: collision with root package name */
        final int f7074c;

        l(String str, int i5, int i6) {
            this.f7072a = str;
            this.f7073b = i5;
            this.f7074c = i6;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f7058y;
            if (fragment == null || this.f7073b >= 0 || this.f7072a != null || !fragment.t().T0()) {
                return FragmentManager.this.W0(arrayList, arrayList2, this.f7072a, this.f7073b, this.f7074c);
            }
            return false;
        }
    }

    public static boolean F0(int i5) {
        return f7015S || Log.isLoggable("FragmentManager", i5);
    }

    private boolean G0(Fragment fragment) {
        return (fragment.f6946h1 && fragment.f6948i1) || fragment.f6928Y0.o();
    }

    private boolean H0() {
        Fragment fragment = this.f7057x;
        if (fragment == null) {
            return true;
        }
        return fragment.b0() && this.f7057x.H().H0();
    }

    private void K(Fragment fragment) {
        if (fragment == null || !fragment.equals(d0(fragment.f6941f))) {
            return;
        }
        fragment.j1();
    }

    private void R(int i5) {
        try {
            this.f7035b = true;
            this.f7036c.d(i5);
            O0(i5, false);
            Iterator it = s().iterator();
            while (it.hasNext()) {
                ((F) it.next()).j();
            }
            this.f7035b = false;
            Z(true);
        } catch (Throwable th) {
            this.f7035b = false;
            throw th;
        }
    }

    private void U() {
        if (this.f7027L) {
            this.f7027L = false;
            k1();
        }
    }

    private boolean V0(String str, int i5, int i6) {
        Z(false);
        Y(true);
        Fragment fragment = this.f7058y;
        if (fragment != null && i5 < 0 && str == null && fragment.t().T0()) {
            return true;
        }
        boolean W02 = W0(this.f7028M, this.f7029N, str, i5, i6);
        if (W02) {
            this.f7035b = true;
            try {
                Y0(this.f7028M, this.f7029N);
            } finally {
                q();
            }
        }
        m1();
        U();
        this.f7036c.b();
        return W02;
    }

    private void W() {
        Iterator it = s().iterator();
        while (it.hasNext()) {
            ((F) it.next()).j();
        }
    }

    private void Y(boolean z5) {
        if (this.f7035b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f7055v == null) {
            if (!this.f7026K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f7055v.p().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z5) {
            p();
        }
        if (this.f7028M == null) {
            this.f7028M = new ArrayList();
            this.f7029N = new ArrayList();
        }
    }

    private void Y0(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            if (!((C0497a) arrayList.get(i5)).f7241r) {
                if (i6 != i5) {
                    c0(arrayList, arrayList2, i6, i5);
                }
                i6 = i5 + 1;
                if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                    while (i6 < size && ((Boolean) arrayList2.get(i6)).booleanValue() && !((C0497a) arrayList.get(i6)).f7241r) {
                        i6++;
                    }
                }
                c0(arrayList, arrayList2, i5, i6);
                i5 = i6 - 1;
            }
            i5++;
        }
        if (i6 != size) {
            c0(arrayList, arrayList2, i6, size);
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.H0() && num.intValue() == 80) {
            fragmentManager.E(false);
        }
    }

    private void a1() {
        ArrayList arrayList = this.f7046m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f7046m.get(0));
        throw null;
    }

    private static void b0(ArrayList arrayList, ArrayList arrayList2, int i5, int i6) {
        while (i5 < i6) {
            C0497a c0497a = (C0497a) arrayList.get(i5);
            if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                c0497a.q(-1);
                c0497a.v();
            } else {
                c0497a.q(1);
                c0497a.u();
            }
            i5++;
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, androidx.core.app.y yVar) {
        if (fragmentManager.H0()) {
            fragmentManager.M(yVar.a(), false);
        }
    }

    private void c0(ArrayList arrayList, ArrayList arrayList2, int i5, int i6) {
        boolean z5 = ((C0497a) arrayList.get(i5)).f7241r;
        ArrayList arrayList3 = this.f7030O;
        if (arrayList3 == null) {
            this.f7030O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f7030O.addAll(this.f7036c.o());
        Fragment w02 = w0();
        boolean z6 = false;
        for (int i7 = i5; i7 < i6; i7++) {
            C0497a c0497a = (C0497a) arrayList.get(i7);
            w02 = !((Boolean) arrayList2.get(i7)).booleanValue() ? c0497a.w(this.f7030O, w02) : c0497a.z(this.f7030O, w02);
            z6 = z6 || c0497a.f7232i;
        }
        this.f7030O.clear();
        if (!z5 && this.f7054u >= 1) {
            for (int i8 = i5; i8 < i6; i8++) {
                ArrayList arrayList4 = ((C0497a) arrayList.get(i8)).f7226c;
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList4.get(i9);
                    i9++;
                    Fragment fragment = ((z.a) obj).f7244b;
                    if (fragment != null && fragment.f6924W0 != null) {
                        this.f7036c.r(u(fragment));
                    }
                }
            }
        }
        b0(arrayList, arrayList2, i5, i6);
        boolean booleanValue = ((Boolean) arrayList2.get(i6 - 1)).booleanValue();
        for (int i10 = i5; i10 < i6; i10++) {
            C0497a c0497a2 = (C0497a) arrayList.get(i10);
            if (booleanValue) {
                for (int size2 = c0497a2.f7226c.size() - 1; size2 >= 0; size2--) {
                    Fragment fragment2 = ((z.a) c0497a2.f7226c.get(size2)).f7244b;
                    if (fragment2 != null) {
                        u(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList5 = c0497a2.f7226c;
                int size3 = arrayList5.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj2 = arrayList5.get(i11);
                    i11++;
                    Fragment fragment3 = ((z.a) obj2).f7244b;
                    if (fragment3 != null) {
                        u(fragment3).m();
                    }
                }
            }
        }
        O0(this.f7054u, true);
        for (F f5 : t(arrayList, i5, i6)) {
            f5.r(booleanValue);
            f5.p();
            f5.g();
        }
        while (i5 < i6) {
            C0497a c0497a3 = (C0497a) arrayList.get(i5);
            if (((Boolean) arrayList2.get(i5)).booleanValue() && c0497a3.f7100v >= 0) {
                c0497a3.f7100v = -1;
            }
            c0497a3.y();
            i5++;
        }
        if (z6) {
            a1();
        }
    }

    static int c1(int i5) {
        if (i5 == 4097) {
            return 8194;
        }
        if (i5 == 8194) {
            return Utils.TRANSIENT_EVENT;
        }
        if (i5 == 8197) {
            return 4100;
        }
        if (i5 != 4099) {
            return i5 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.n nVar) {
        if (fragmentManager.H0()) {
            fragmentManager.F(nVar.a(), false);
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.H0()) {
            fragmentManager.y(configuration, false);
        }
    }

    private int e0(String str, int i5, boolean z5) {
        ArrayList arrayList = this.f7037d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i5 < 0) {
            if (z5) {
                return 0;
            }
            return this.f7037d.size() - 1;
        }
        int size = this.f7037d.size() - 1;
        while (size >= 0) {
            C0497a c0497a = (C0497a) this.f7037d.get(size);
            if ((str != null && str.equals(c0497a.x())) || (i5 >= 0 && i5 == c0497a.f7100v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z5) {
            if (size == this.f7037d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0497a c0497a2 = (C0497a) this.f7037d.get(size - 1);
            if ((str == null || !str.equals(c0497a2.x())) && (i5 < 0 || i5 != c0497a2.f7100v)) {
                break;
            }
            size--;
        }
        return size;
    }

    static FragmentManager i0(View view) {
        AbstractActivityC0504h abstractActivityC0504h;
        Fragment j02 = j0(view);
        if (j02 != null) {
            if (j02.b0()) {
                return j02.t();
            }
            throw new IllegalStateException("The Fragment " + j02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC0504h = null;
                break;
            }
            if (context instanceof AbstractActivityC0504h) {
                abstractActivityC0504h = (AbstractActivityC0504h) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC0504h != null) {
            return abstractActivityC0504h.g0();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    private void i1(Fragment fragment) {
        ViewGroup p02 = p0(fragment);
        if (p02 == null || fragment.v() + fragment.y() + fragment.J() + fragment.K() <= 0) {
            return;
        }
        if (p02.getTag(AbstractC2196b.f22353c) == null) {
            p02.setTag(AbstractC2196b.f22353c, fragment);
        }
        ((Fragment) p02.getTag(AbstractC2196b.f22353c)).D1(fragment.I());
    }

    private static Fragment j0(View view) {
        while (view != null) {
            Fragment z02 = z0(view);
            if (z02 != null) {
                return z02;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void k0() {
        Iterator it = s().iterator();
        while (it.hasNext()) {
            ((F) it.next()).k();
        }
    }

    private void k1() {
        Iterator it = this.f7036c.k().iterator();
        while (it.hasNext()) {
            R0((x) it.next());
        }
    }

    private boolean l0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f7034a) {
            if (this.f7034a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f7034a.size();
                boolean z5 = false;
                for (int i5 = 0; i5 < size; i5++) {
                    z5 |= ((k) this.f7034a.get(i5)).a(arrayList, arrayList2);
                }
                return z5;
            } finally {
                this.f7034a.clear();
                this.f7055v.p().removeCallbacks(this.f7033R);
            }
        }
    }

    private void l1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new E("FragmentManager"));
        m mVar = this.f7055v;
        if (mVar != null) {
            try {
                mVar.s("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e5) {
                Log.e("FragmentManager", "Failed dumping state", e5);
                throw runtimeException;
            }
        }
        try {
            V("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e6) {
            Log.e("FragmentManager", "Failed dumping state", e6);
            throw runtimeException;
        }
    }

    private void m1() {
        synchronized (this.f7034a) {
            try {
                if (this.f7034a.isEmpty()) {
                    this.f7041h.j(m0() > 0 && K0(this.f7057x));
                } else {
                    this.f7041h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private v n0(Fragment fragment) {
        return this.f7031P.j(fragment);
    }

    private void p() {
        if (M0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private ViewGroup p0(Fragment fragment) {
        ViewGroup viewGroup = fragment.f6952k1;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f6934b1 > 0 && this.f7056w.f()) {
            View e5 = this.f7056w.e(fragment.f6934b1);
            if (e5 instanceof ViewGroup) {
                return (ViewGroup) e5;
            }
        }
        return null;
    }

    private void q() {
        this.f7035b = false;
        this.f7029N.clear();
        this.f7028M.clear();
    }

    private void r() {
        m mVar = this.f7055v;
        if (mVar instanceof b0 ? this.f7036c.p().n() : mVar.j() instanceof Activity ? !((Activity) this.f7055v.j()).isChangingConfigurations() : true) {
            Iterator it = this.f7043j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f6874a.iterator();
                while (it2.hasNext()) {
                    this.f7036c.p().g((String) it2.next());
                }
            }
        }
    }

    private Set s() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f7036c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((x) it.next()).k().f6952k1;
            if (viewGroup != null) {
                hashSet.add(F.o(viewGroup, x0()));
            }
        }
        return hashSet;
    }

    private Set t(ArrayList arrayList, int i5, int i6) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i5 < i6) {
            ArrayList arrayList2 = ((C0497a) arrayList.get(i5)).f7226c;
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                Fragment fragment = ((z.a) obj).f7244b;
                if (fragment != null && (viewGroup = fragment.f6952k1) != null) {
                    hashSet.add(F.n(viewGroup, this));
                }
            }
            i5++;
        }
        return hashSet;
    }

    static Fragment z0(View view) {
        Object tag = view.getTag(AbstractC2196b.f22351a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    void A() {
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        R(1);
    }

    a0 A0(Fragment fragment) {
        return this.f7031P.m(fragment);
    }

    boolean B(Menu menu, MenuInflater menuInflater) {
        if (this.f7054u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z5 = false;
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null && J0(fragment) && fragment.W0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z5 = true;
            }
        }
        if (this.f7038e != null) {
            for (int i5 = 0; i5 < this.f7038e.size(); i5++) {
                Fragment fragment2 = (Fragment) this.f7038e.get(i5);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.w0();
                }
            }
        }
        this.f7038e = arrayList;
        return z5;
    }

    void B0() {
        Z(true);
        if (this.f7041h.g()) {
            T0();
        } else {
            this.f7040g.k();
        }
    }

    void C() {
        this.f7026K = true;
        Z(true);
        W();
        r();
        R(-1);
        Object obj = this.f7055v;
        if (obj instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj).n(this.f7050q);
        }
        Object obj2 = this.f7055v;
        if (obj2 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj2).u(this.f7049p);
        }
        Object obj3 = this.f7055v;
        if (obj3 instanceof androidx.core.app.v) {
            ((androidx.core.app.v) obj3).d(this.f7051r);
        }
        Object obj4 = this.f7055v;
        if (obj4 instanceof androidx.core.app.w) {
            ((androidx.core.app.w) obj4).v(this.f7052s);
        }
        Object obj5 = this.f7055v;
        if ((obj5 instanceof InterfaceC0395w) && this.f7057x == null) {
            ((InterfaceC0395w) obj5).w(this.f7053t);
        }
        this.f7055v = null;
        this.f7056w = null;
        this.f7057x = null;
        if (this.f7040g != null) {
            this.f7041h.h();
            this.f7040g = null;
        }
        ActivityResultLauncher activityResultLauncher = this.f7019D;
        if (activityResultLauncher != null) {
            activityResultLauncher.c();
            this.f7020E.c();
            this.f7021F.c();
        }
    }

    void C0(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f6938d1) {
            return;
        }
        fragment.f6938d1 = true;
        fragment.f6960r1 = true ^ fragment.f6960r1;
        i1(fragment);
    }

    void D() {
        R(1);
    }

    void D0(Fragment fragment) {
        if (fragment.f6953l && G0(fragment)) {
            this.f7023H = true;
        }
    }

    void E(boolean z5) {
        if (z5 && (this.f7055v instanceof androidx.core.content.f)) {
            l1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.c1();
                if (z5) {
                    fragment.f6928Y0.E(true);
                }
            }
        }
    }

    public boolean E0() {
        return this.f7026K;
    }

    void F(boolean z5, boolean z6) {
        if (z6 && (this.f7055v instanceof androidx.core.app.v)) {
            l1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.d1(z5);
                if (z6) {
                    fragment.f6928Y0.F(z5, true);
                }
            }
        }
    }

    void G(Fragment fragment) {
        Iterator it = this.f7048o.iterator();
        while (it.hasNext()) {
            ((w) it.next()).a(this, fragment);
        }
    }

    void H() {
        for (Fragment fragment : this.f7036c.l()) {
            if (fragment != null) {
                fragment.A0(fragment.c0());
                fragment.f6928Y0.H();
            }
        }
    }

    boolean I(MenuItem menuItem) {
        if (this.f7054u < 1) {
            return false;
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null && fragment.e1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean I0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.c0();
    }

    void J(Menu menu) {
        if (this.f7054u < 1) {
            return;
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.f1(menu);
            }
        }
    }

    boolean J0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.e0();
    }

    boolean K0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f6924W0;
        return fragment.equals(fragmentManager.w0()) && K0(fragmentManager.f7057x);
    }

    void L() {
        R(5);
    }

    boolean L0(int i5) {
        return this.f7054u >= i5;
    }

    void M(boolean z5, boolean z6) {
        if (z6 && (this.f7055v instanceof androidx.core.app.w)) {
            l1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.h1(z5);
                if (z6) {
                    fragment.f6928Y0.M(z5, true);
                }
            }
        }
    }

    public boolean M0() {
        return this.f7024I || this.f7025J;
    }

    boolean N(Menu menu) {
        boolean z5 = false;
        if (this.f7054u < 1) {
            return false;
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null && J0(fragment) && fragment.i1(menu)) {
                z5 = true;
            }
        }
        return z5;
    }

    void N0(Fragment fragment, Intent intent, int i5, Bundle bundle) {
        if (this.f7019D == null) {
            this.f7055v.y(fragment, intent, i5, bundle);
            return;
        }
        this.f7022G.addLast(new LaunchedFragmentInfo(fragment.f6941f, i5));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f7019D.a(intent);
    }

    void O() {
        m1();
        K(this.f7058y);
    }

    void O0(int i5, boolean z5) {
        m mVar;
        if (this.f7055v == null && i5 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z5 || i5 != this.f7054u) {
            this.f7054u = i5;
            this.f7036c.t();
            k1();
            if (this.f7023H && (mVar = this.f7055v) != null && this.f7054u == 7) {
                mVar.z();
                this.f7023H = false;
            }
        }
    }

    void P() {
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        R(7);
    }

    void P0() {
        if (this.f7055v == null) {
            return;
        }
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.j0();
            }
        }
    }

    void Q() {
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        R(5);
    }

    void Q0(FragmentContainerView fragmentContainerView) {
        View view;
        for (x xVar : this.f7036c.k()) {
            Fragment k5 = xVar.k();
            if (k5.f6934b1 == fragmentContainerView.getId() && (view = k5.f6954l1) != null && view.getParent() == null) {
                k5.f6952k1 = fragmentContainerView;
                xVar.b();
            }
        }
    }

    void R0(x xVar) {
        Fragment k5 = xVar.k();
        if (k5.f6955m1) {
            if (this.f7035b) {
                this.f7027L = true;
            } else {
                k5.f6955m1 = false;
                xVar.m();
            }
        }
    }

    void S() {
        this.f7025J = true;
        this.f7031P.p(true);
        R(4);
    }

    void S0(int i5, int i6, boolean z5) {
        if (i5 >= 0) {
            X(new l(null, i5, i6), z5);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i5);
    }

    void T() {
        R(2);
    }

    public boolean T0() {
        return V0(null, -1, 0);
    }

    public boolean U0(int i5, int i6) {
        if (i5 >= 0) {
            return V0(null, i5, i6);
        }
        throw new IllegalArgumentException("Bad id: " + i5);
    }

    public void V(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f7036c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f7038e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i5 = 0; i5 < size2; i5++) {
                Fragment fragment = (Fragment) this.f7038e.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f7037d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i6 = 0; i6 < size; i6++) {
                C0497a c0497a = (C0497a) this.f7037d.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(c0497a.toString());
                c0497a.s(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f7042i.get());
        synchronized (this.f7034a) {
            try {
                int size3 = this.f7034a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i7 = 0; i7 < size3; i7++) {
                        k kVar = (k) this.f7034a.get(i7);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i7);
                        printWriter.print(": ");
                        printWriter.println(kVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f7055v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f7056w);
        if (this.f7057x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f7057x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f7054u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f7024I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f7025J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f7026K);
        if (this.f7023H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f7023H);
        }
    }

    boolean W0(ArrayList arrayList, ArrayList arrayList2, String str, int i5, int i6) {
        int e02 = e0(str, i5, (i6 & 1) != 0);
        if (e02 < 0) {
            return false;
        }
        for (int size = this.f7037d.size() - 1; size >= e02; size--) {
            arrayList.add((C0497a) this.f7037d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void X(k kVar, boolean z5) {
        if (!z5) {
            if (this.f7055v == null) {
                if (!this.f7026K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f7034a) {
            try {
                if (this.f7055v == null) {
                    if (!z5) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f7034a.add(kVar);
                    e1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void X0(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f6929Z);
        }
        boolean d02 = fragment.d0();
        if (fragment.f6940e1 && d02) {
            return;
        }
        this.f7036c.u(fragment);
        if (G0(fragment)) {
            this.f7023H = true;
        }
        fragment.f6964v = true;
        i1(fragment);
    }

    boolean Z(boolean z5) {
        Y(z5);
        boolean z6 = false;
        while (l0(this.f7028M, this.f7029N)) {
            z6 = true;
            this.f7035b = true;
            try {
                Y0(this.f7028M, this.f7029N);
            } finally {
                q();
            }
        }
        m1();
        U();
        this.f7036c.b();
        return z6;
    }

    void Z0(Fragment fragment) {
        this.f7031P.o(fragment);
    }

    void a0(k kVar, boolean z5) {
        if (z5 && (this.f7055v == null || this.f7026K)) {
            return;
        }
        Y(z5);
        if (kVar.a(this.f7028M, this.f7029N)) {
            this.f7035b = true;
            try {
                Y0(this.f7028M, this.f7029N);
            } finally {
                q();
            }
        }
        m1();
        U();
        this.f7036c.b();
    }

    void b1(Parcelable parcelable) {
        x xVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f7055v.j().getClassLoader());
                this.f7044k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f7055v.j().getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        this.f7036c.x(arrayList);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f7036c.v();
        ArrayList arrayList2 = fragmentManagerState.f7076a;
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            FragmentState B5 = this.f7036c.B((String) obj, null);
            if (B5 != null) {
                Fragment i6 = this.f7031P.i(B5.f7085b);
                if (i6 != null) {
                    if (F0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + i6);
                    }
                    xVar = new x(this.f7047n, this.f7036c, i6, B5);
                } else {
                    xVar = new x(this.f7047n, this.f7036c, this.f7055v.j().getClassLoader(), q0(), B5);
                }
                Fragment k5 = xVar.k();
                k5.f6924W0 = this;
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + k5.f6941f + "): " + k5);
                }
                xVar.o(this.f7055v.j().getClassLoader());
                this.f7036c.r(xVar);
                xVar.t(this.f7054u);
            }
        }
        for (Fragment fragment : this.f7031P.l()) {
            if (!this.f7036c.c(fragment.f6941f)) {
                if (F0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f7076a);
                }
                this.f7031P.o(fragment);
                fragment.f6924W0 = this;
                x xVar2 = new x(this.f7047n, this.f7036c, fragment);
                xVar2.t(1);
                xVar2.m();
                fragment.f6964v = true;
                xVar2.m();
            }
        }
        this.f7036c.w(fragmentManagerState.f7077b);
        if (fragmentManagerState.f7078c != null) {
            this.f7037d = new ArrayList(fragmentManagerState.f7078c.length);
            int i7 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f7078c;
                if (i7 >= backStackRecordStateArr.length) {
                    break;
                }
                C0497a l5 = backStackRecordStateArr[i7].l(this);
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i7 + " (index " + l5.f7100v + "): " + l5);
                    PrintWriter printWriter = new PrintWriter(new E("FragmentManager"));
                    l5.t("  ", printWriter, false);
                    printWriter.close();
                }
                this.f7037d.add(l5);
                i7++;
            }
        } else {
            this.f7037d = null;
        }
        this.f7042i.set(fragmentManagerState.f7079d);
        String str3 = fragmentManagerState.f7080e;
        if (str3 != null) {
            Fragment d02 = d0(str3);
            this.f7058y = d02;
            K(d02);
        }
        ArrayList arrayList3 = fragmentManagerState.f7081f;
        if (arrayList3 != null) {
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                this.f7043j.put((String) arrayList3.get(i8), (BackStackState) fragmentManagerState.f7082g.get(i8));
            }
        }
        this.f7022G = new ArrayDeque(fragmentManagerState.f7083h);
    }

    Fragment d0(String str) {
        return this.f7036c.f(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle d1() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        k0();
        W();
        Z(true);
        this.f7024I = true;
        this.f7031P.p(true);
        ArrayList y5 = this.f7036c.y();
        ArrayList m5 = this.f7036c.m();
        if (!m5.isEmpty()) {
            ArrayList z5 = this.f7036c.z();
            ArrayList arrayList = this.f7037d;
            int i5 = 0;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i6 = 0; i6 < size; i6++) {
                    backStackRecordStateArr[i6] = new BackStackRecordState((C0497a) this.f7037d.get(i6));
                    if (F0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i6 + ": " + this.f7037d.get(i6));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f7076a = y5;
            fragmentManagerState.f7077b = z5;
            fragmentManagerState.f7078c = backStackRecordStateArr;
            fragmentManagerState.f7079d = this.f7042i.get();
            Fragment fragment = this.f7058y;
            if (fragment != null) {
                fragmentManagerState.f7080e = fragment.f6941f;
            }
            fragmentManagerState.f7081f.addAll(this.f7043j.keySet());
            fragmentManagerState.f7082g.addAll(this.f7043j.values());
            fragmentManagerState.f7083h = new ArrayList(this.f7022G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f7044k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f7044k.get(str));
            }
            int size2 = m5.size();
            while (i5 < size2) {
                Object obj = m5.get(i5);
                i5++;
                FragmentState fragmentState = (FragmentState) obj;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", fragmentState);
                bundle.putBundle("fragment_" + fragmentState.f7085b, bundle2);
            }
        } else if (F0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    void e1() {
        synchronized (this.f7034a) {
            try {
                if (this.f7034a.size() == 1) {
                    this.f7055v.p().removeCallbacks(this.f7033R);
                    this.f7055v.p().post(this.f7033R);
                    m1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Fragment f0(int i5) {
        return this.f7036c.g(i5);
    }

    void f1(Fragment fragment, boolean z5) {
        ViewGroup p02 = p0(fragment);
        if (p02 == null || !(p02 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) p02).setDrawDisappearingViewsLast(!z5);
    }

    void g(C0497a c0497a) {
        if (this.f7037d == null) {
            this.f7037d = new ArrayList();
        }
        this.f7037d.add(c0497a);
    }

    public Fragment g0(String str) {
        return this.f7036c.h(str);
    }

    void g1(Fragment fragment, AbstractC0515k.b bVar) {
        if (fragment.equals(d0(fragment.f6941f)) && (fragment.f6926X0 == null || fragment.f6924W0 == this)) {
            fragment.f6965v1 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    x h(Fragment fragment) {
        String str = fragment.f6963u1;
        if (str != null) {
            C2245c.f(fragment, str);
        }
        if (F0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        x u5 = u(fragment);
        fragment.f6924W0 = this;
        this.f7036c.r(u5);
        if (!fragment.f6940e1) {
            this.f7036c.a(fragment);
            fragment.f6964v = false;
            if (fragment.f6954l1 == null) {
                fragment.f6960r1 = false;
            }
            if (G0(fragment)) {
                this.f7023H = true;
            }
        }
        return u5;
    }

    Fragment h0(String str) {
        return this.f7036c.i(str);
    }

    void h1(Fragment fragment) {
        if (fragment == null || (fragment.equals(d0(fragment.f6941f)) && (fragment.f6926X0 == null || fragment.f6924W0 == this))) {
            Fragment fragment2 = this.f7058y;
            this.f7058y = fragment;
            K(fragment2);
            K(this.f7058y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void i(w wVar) {
        this.f7048o.add(wVar);
    }

    void j(Fragment fragment) {
        this.f7031P.e(fragment);
    }

    void j1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f6938d1) {
            fragment.f6938d1 = false;
            fragment.f6960r1 = !fragment.f6960r1;
        }
    }

    int k() {
        return this.f7042i.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void l(m mVar, androidx.fragment.app.j jVar, Fragment fragment) {
        String str;
        if (this.f7055v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f7055v = mVar;
        this.f7056w = jVar;
        this.f7057x = fragment;
        if (fragment != null) {
            i(new g(fragment));
        } else if (mVar instanceof w) {
            i((w) mVar);
        }
        if (this.f7057x != null) {
            m1();
        }
        if (mVar instanceof InterfaceC1485A) {
            InterfaceC1485A interfaceC1485A = (InterfaceC1485A) mVar;
            g.y b5 = interfaceC1485A.b();
            this.f7040g = b5;
            androidx.lifecycle.r rVar = interfaceC1485A;
            if (fragment != null) {
                rVar = fragment;
            }
            b5.h(rVar, this.f7041h);
        }
        if (fragment != null) {
            this.f7031P = fragment.f6924W0.n0(fragment);
        } else if (mVar instanceof b0) {
            this.f7031P = v.k(((b0) mVar).m());
        } else {
            this.f7031P = new v(false);
        }
        this.f7031P.p(M0());
        this.f7036c.A(this.f7031P);
        Object obj = this.f7055v;
        if ((obj instanceof F0.f) && fragment == null) {
            F0.d r5 = ((F0.f) obj).r();
            r5.h("android:support:fragments", new d.c() { // from class: androidx.fragment.app.t
                @Override // F0.d.c
                public final Bundle a() {
                    Bundle d12;
                    d12 = FragmentManager.this.d1();
                    return d12;
                }
            });
            Bundle b6 = r5.b("android:support:fragments");
            if (b6 != null) {
                b1(b6);
            }
        }
        Object obj2 = this.f7055v;
        if (obj2 instanceof i.d) {
            AbstractC1590c h5 = ((i.d) obj2).h();
            if (fragment != null) {
                str = fragment.f6941f + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f7019D = h5.m(str2 + "StartActivityForResult", new C1602c(), new h());
            this.f7020E = h5.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f7021F = h5.m(str2 + "RequestPermissions", new C1601b(), new a());
        }
        Object obj3 = this.f7055v;
        if (obj3 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj3).k(this.f7049p);
        }
        Object obj4 = this.f7055v;
        if (obj4 instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj4).o(this.f7050q);
        }
        Object obj5 = this.f7055v;
        if (obj5 instanceof androidx.core.app.v) {
            ((androidx.core.app.v) obj5).i(this.f7051r);
        }
        Object obj6 = this.f7055v;
        if (obj6 instanceof androidx.core.app.w) {
            ((androidx.core.app.w) obj6).q(this.f7052s);
        }
        Object obj7 = this.f7055v;
        if ((obj7 instanceof InterfaceC0395w) && fragment == null) {
            ((InterfaceC0395w) obj7).l(this.f7053t);
        }
    }

    void m(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f6940e1) {
            fragment.f6940e1 = false;
            if (fragment.f6953l) {
                return;
            }
            this.f7036c.a(fragment);
            if (F0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (G0(fragment)) {
                this.f7023H = true;
            }
        }
    }

    public int m0() {
        ArrayList arrayList = this.f7037d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public z n() {
        return new C0497a(this);
    }

    boolean o() {
        boolean z5 = false;
        for (Fragment fragment : this.f7036c.l()) {
            if (fragment != null) {
                z5 = G0(fragment);
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }

    androidx.fragment.app.j o0() {
        return this.f7056w;
    }

    public androidx.fragment.app.l q0() {
        androidx.fragment.app.l lVar = this.f7059z;
        if (lVar != null) {
            return lVar;
        }
        Fragment fragment = this.f7057x;
        return fragment != null ? fragment.f6924W0.q0() : this.f7016A;
    }

    public List r0() {
        return this.f7036c.o();
    }

    public m s0() {
        return this.f7055v;
    }

    LayoutInflater.Factory2 t0() {
        return this.f7039f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f7057x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f7057x)));
            sb.append("}");
        } else {
            m mVar = this.f7055v;
            if (mVar != null) {
                sb.append(mVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f7055v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    x u(Fragment fragment) {
        x n5 = this.f7036c.n(fragment.f6941f);
        if (n5 != null) {
            return n5;
        }
        x xVar = new x(this.f7047n, this.f7036c, fragment);
        xVar.o(this.f7055v.j().getClassLoader());
        xVar.t(this.f7054u);
        return xVar;
    }

    o u0() {
        return this.f7047n;
    }

    void v(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.f6940e1) {
            return;
        }
        fragment.f6940e1 = true;
        if (fragment.f6953l) {
            if (F0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f7036c.u(fragment);
            if (G0(fragment)) {
                this.f7023H = true;
            }
            i1(fragment);
        }
    }

    Fragment v0() {
        return this.f7057x;
    }

    void w() {
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        R(4);
    }

    public Fragment w0() {
        return this.f7058y;
    }

    void x() {
        this.f7024I = false;
        this.f7025J = false;
        this.f7031P.p(false);
        R(0);
    }

    G x0() {
        G g5 = this.f7017B;
        if (g5 != null) {
            return g5;
        }
        Fragment fragment = this.f7057x;
        return fragment != null ? fragment.f6924W0.x0() : this.f7018C;
    }

    void y(Configuration configuration, boolean z5) {
        if (z5 && (this.f7055v instanceof androidx.core.content.e)) {
            l1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null) {
                fragment.T0(configuration);
                if (z5) {
                    fragment.f6928Y0.y(configuration, true);
                }
            }
        }
    }

    public C2245c.C0241c y0() {
        return this.f7032Q;
    }

    boolean z(MenuItem menuItem) {
        if (this.f7054u < 1) {
            return false;
        }
        for (Fragment fragment : this.f7036c.o()) {
            if (fragment != null && fragment.U0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        String f7060a;

        /* renamed from: b, reason: collision with root package name */
        int f7061b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i5) {
                return new LaunchedFragmentInfo[i5];
            }
        }

        LaunchedFragmentInfo(String str, int i5) {
            this.f7060a = str;
            this.f7061b = i5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f7060a);
            parcel.writeInt(this.f7061b);
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f7060a = parcel.readString();
            this.f7061b = parcel.readInt();
        }
    }
}
