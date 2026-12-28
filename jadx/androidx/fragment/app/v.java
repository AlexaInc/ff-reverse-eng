package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import t0.AbstractC2364a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v extends V {

    /* renamed from: i, reason: collision with root package name */
    private static final X.c f7204i = new a();

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7208e;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f7205b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f7206c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f7207d = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private boolean f7209f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7210g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7211h = false;

    class a implements X.c {
        a() {
        }

        @Override // androidx.lifecycle.X.c
        public V a(Class cls) {
            return new v(true);
        }

        @Override // androidx.lifecycle.X.c
        public /* synthetic */ V b(Class cls, AbstractC2364a abstractC2364a) {
            return Y.c(this, cls, abstractC2364a);
        }

        @Override // androidx.lifecycle.X.c
        public /* synthetic */ V c(L7.b bVar, AbstractC2364a abstractC2364a) {
            return Y.a(this, bVar, abstractC2364a);
        }
    }

    v(boolean z5) {
        this.f7208e = z5;
    }

    private void h(String str) {
        v vVar = (v) this.f7206c.get(str);
        if (vVar != null) {
            vVar.d();
            this.f7206c.remove(str);
        }
        a0 a0Var = (a0) this.f7207d.get(str);
        if (a0Var != null) {
            a0Var.a();
            this.f7207d.remove(str);
        }
    }

    static v k(a0 a0Var) {
        return (v) new X(a0Var, f7204i).b(v.class);
    }

    @Override // androidx.lifecycle.V
    protected void d() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f7209f = true;
    }

    void e(Fragment fragment) {
        if (this.f7211h) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f7205b.containsKey(fragment.f6941f)) {
                return;
            }
            this.f7205b.put(fragment.f6941f, fragment);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v.class == obj.getClass()) {
            v vVar = (v) obj;
            if (this.f7205b.equals(vVar.f7205b) && this.f7206c.equals(vVar.f7206c) && this.f7207d.equals(vVar.f7207d)) {
                return true;
            }
        }
        return false;
    }

    void f(Fragment fragment) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        h(fragment.f6941f);
    }

    void g(String str) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        h(str);
    }

    public int hashCode() {
        return (((this.f7205b.hashCode() * 31) + this.f7206c.hashCode()) * 31) + this.f7207d.hashCode();
    }

    Fragment i(String str) {
        return (Fragment) this.f7205b.get(str);
    }

    v j(Fragment fragment) {
        v vVar = (v) this.f7206c.get(fragment.f6941f);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.f7208e);
        this.f7206c.put(fragment.f6941f, vVar2);
        return vVar2;
    }

    Collection l() {
        return new ArrayList(this.f7205b.values());
    }

    a0 m(Fragment fragment) {
        a0 a0Var = (a0) this.f7207d.get(fragment.f6941f);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0();
        this.f7207d.put(fragment.f6941f, a0Var2);
        return a0Var2;
    }

    boolean n() {
        return this.f7209f;
    }

    void o(Fragment fragment) {
        if (this.f7211h) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f7205b.remove(fragment.f6941f) == null || !FragmentManager.F0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void p(boolean z5) {
        this.f7211h = z5;
    }

    boolean q(Fragment fragment) {
        if (this.f7205b.containsKey(fragment.f6941f)) {
            return this.f7208e ? this.f7209f : !this.f7210g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f7205b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f7206c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f7207d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
