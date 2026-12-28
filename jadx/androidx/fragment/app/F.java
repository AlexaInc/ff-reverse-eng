package androidx.fragment.app;

import R.d;
import W.X;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC2196b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class F {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f6889a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f6890b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f6891c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    boolean f6892d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f6893e = false;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f6894a;

        a(d dVar) {
            this.f6894a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (F.this.f6890b.contains(this.f6894a)) {
                this.f6894a.e().a(this.f6894a.f().f6954l1);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f6896a;

        b(d dVar) {
            this.f6896a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            F.this.f6890b.remove(this.f6896a);
            F.this.f6891c.remove(this.f6896a);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6898a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6899b;

        static {
            int[] iArr = new int[e.b.values().length];
            f6899b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6899b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6899b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f6898a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6898a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6898a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6898a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class d extends e {

        /* renamed from: h, reason: collision with root package name */
        private final x f6900h;

        d(e.c cVar, e.b bVar, x xVar, R.d dVar) {
            super(cVar, bVar, xVar.k(), dVar);
            this.f6900h = xVar;
        }

        @Override // androidx.fragment.app.F.e
        public void c() {
            super.c();
            this.f6900h.m();
        }

        @Override // androidx.fragment.app.F.e
        void l() {
            if (g() != e.b.ADDING) {
                if (g() == e.b.REMOVING) {
                    Fragment k5 = this.f6900h.k();
                    View u12 = k5.u1();
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + u12.findFocus() + " on view " + u12 + " for Fragment " + k5);
                    }
                    u12.clearFocus();
                    return;
                }
                return;
            }
            Fragment k6 = this.f6900h.k();
            View findFocus = k6.f6954l1.findFocus();
            if (findFocus != null) {
                k6.A1(findFocus);
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k6);
                }
            }
            View u13 = f().u1();
            if (u13.getParent() == null) {
                this.f6900h.b();
                u13.setAlpha(0.0f);
            }
            if (u13.getAlpha() == 0.0f && u13.getVisibility() == 0) {
                u13.setVisibility(4);
            }
            u13.setAlpha(k6.L());
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private c f6901a;

        /* renamed from: b, reason: collision with root package name */
        private b f6902b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f6903c;

        /* renamed from: d, reason: collision with root package name */
        private final List f6904d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        private final HashSet f6905e = new HashSet();

        /* renamed from: f, reason: collision with root package name */
        private boolean f6906f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f6907g = false;

        class a implements d.a {
            a() {
            }

            @Override // R.d.a
            public void a() {
                e.this.b();
            }
        }

        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static c b(int i5) {
                if (i5 == 0) {
                    return VISIBLE;
                }
                if (i5 == 4) {
                    return INVISIBLE;
                }
                if (i5 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i5);
            }

            static c c(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            void a(View view) {
                int i5 = c.f6898a[ordinal()];
                if (i5 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i5 == 2) {
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i5 == 3) {
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i5 != 4) {
                    return;
                }
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        e(c cVar, b bVar, Fragment fragment, R.d dVar) {
            this.f6901a = cVar;
            this.f6902b = bVar;
            this.f6903c = fragment;
            dVar.b(new a());
        }

        final void a(Runnable runnable) {
            this.f6904d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f6906f = true;
            if (this.f6905e.isEmpty()) {
                c();
                return;
            }
            ArrayList arrayList = new ArrayList(this.f6905e);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                ((R.d) obj).a();
            }
        }

        public void c() {
            if (this.f6907g) {
                return;
            }
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f6907g = true;
            Iterator it = this.f6904d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void d(R.d dVar) {
            if (this.f6905e.remove(dVar) && this.f6905e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f6901a;
        }

        public final Fragment f() {
            return this.f6903c;
        }

        b g() {
            return this.f6902b;
        }

        final boolean h() {
            return this.f6906f;
        }

        final boolean i() {
            return this.f6907g;
        }

        public final void j(R.d dVar) {
            l();
            this.f6905e.add(dVar);
        }

        final void k(c cVar, b bVar) {
            int i5 = c.f6899b[bVar.ordinal()];
            if (i5 == 1) {
                if (this.f6901a == c.REMOVED) {
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6903c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f6902b + " to ADDING.");
                    }
                    this.f6901a = c.VISIBLE;
                    this.f6902b = b.ADDING;
                    return;
                }
                return;
            }
            if (i5 == 2) {
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6903c + " mFinalState = " + this.f6901a + " -> REMOVED. mLifecycleImpact  = " + this.f6902b + " to REMOVING.");
                }
                this.f6901a = c.REMOVED;
                this.f6902b = b.REMOVING;
                return;
            }
            if (i5 == 3 && this.f6901a != c.REMOVED) {
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f6903c + " mFinalState = " + this.f6901a + " -> " + cVar + ". ");
                }
                this.f6901a = cVar;
            }
        }

        abstract void l();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f6901a + "} {mLifecycleImpact = " + this.f6902b + "} {mFragment = " + this.f6903c + "}";
        }
    }

    F(ViewGroup viewGroup) {
        this.f6889a = viewGroup;
    }

    private void a(e.c cVar, e.b bVar, x xVar) {
        synchronized (this.f6890b) {
            try {
                R.d dVar = new R.d();
                e h5 = h(xVar.k());
                if (h5 != null) {
                    h5.k(cVar, bVar);
                    return;
                }
                d dVar2 = new d(cVar, bVar, xVar, dVar);
                this.f6890b.add(dVar2);
                dVar2.a(new a(dVar2));
                dVar2.a(new b(dVar2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e h(Fragment fragment) {
        ArrayList arrayList = this.f6890b;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            e eVar = (e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        ArrayList arrayList = this.f6891c;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            e eVar = (e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    static F n(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return o(viewGroup, fragmentManager.x0());
    }

    static F o(ViewGroup viewGroup, G g5) {
        Object tag = viewGroup.getTag(AbstractC2196b.f22352b);
        if (tag instanceof F) {
            return (F) tag;
        }
        F a5 = g5.a(viewGroup);
        viewGroup.setTag(AbstractC2196b.f22352b, a5);
        return a5;
    }

    private void q() {
        ArrayList arrayList = this.f6890b;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            e eVar = (e) obj;
            if (eVar.g() == e.b.ADDING) {
                eVar.k(e.c.b(eVar.f().u1().getVisibility()), e.b.NONE);
            }
        }
    }

    void b(e.c cVar, x xVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + xVar.k());
        }
        a(cVar, e.b.ADDING, xVar);
    }

    void c(x xVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + xVar.k());
        }
        a(e.c.GONE, e.b.NONE, xVar);
    }

    void d(x xVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + xVar.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, xVar);
    }

    void e(x xVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + xVar.k());
        }
        a(e.c.VISIBLE, e.b.NONE, xVar);
    }

    abstract void f(List list, boolean z5);

    void g() {
        if (this.f6893e) {
            return;
        }
        if (!X.S(this.f6889a)) {
            j();
            this.f6892d = false;
            return;
        }
        synchronized (this.f6890b) {
            try {
                if (!this.f6890b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f6891c);
                    this.f6891c.clear();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        e eVar = (e) obj;
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.b();
                        if (!eVar.i()) {
                            this.f6891c.add(eVar);
                        }
                    }
                    q();
                    ArrayList arrayList2 = new ArrayList(this.f6890b);
                    this.f6890b.clear();
                    this.f6891c.addAll(arrayList2);
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        ((e) obj2).l();
                    }
                    f(arrayList2, this.f6892d);
                    this.f6892d = false;
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void j() {
        String str;
        String str2;
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean S5 = X.S(this.f6889a);
        synchronized (this.f6890b) {
            try {
                q();
                ArrayList arrayList = this.f6890b;
                int size = arrayList.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((e) obj).l();
                }
                ArrayList arrayList2 = new ArrayList(this.f6891c);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    e eVar = (e) obj2;
                    if (FragmentManager.F0(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (S5) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f6889a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(eVar);
                        Log.v("FragmentManager", sb.toString());
                    }
                    eVar.b();
                }
                ArrayList arrayList3 = new ArrayList(this.f6890b);
                int size3 = arrayList3.size();
                while (i5 < size3) {
                    Object obj3 = arrayList3.get(i5);
                    i5++;
                    e eVar2 = (e) obj3;
                    if (FragmentManager.F0(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (S5) {
                            str = "";
                        } else {
                            str = "Container " + this.f6889a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(eVar2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    eVar2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        if (this.f6893e) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f6893e = false;
            g();
        }
    }

    e.b l(x xVar) {
        e h5 = h(xVar.k());
        e.b g5 = h5 != null ? h5.g() : null;
        e i5 = i(xVar.k());
        return (i5 == null || !(g5 == null || g5 == e.b.NONE)) ? g5 : i5.g();
    }

    public ViewGroup m() {
        return this.f6889a;
    }

    void p() {
        synchronized (this.f6890b) {
            try {
                q();
                this.f6893e = false;
                int size = this.f6890b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) this.f6890b.get(size);
                    e.c c5 = e.c.c(eVar.f().f6954l1);
                    e.c e5 = eVar.e();
                    e.c cVar = e.c.VISIBLE;
                    if (e5 == cVar && c5 != cVar) {
                        this.f6893e = eVar.f().f0();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void r(boolean z5) {
        this.f6892d = z5;
    }
}
