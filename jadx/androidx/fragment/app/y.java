package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class y {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f7220a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f7221b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f7222c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private v f7223d;

    y() {
    }

    void A(v vVar) {
        this.f7223d = vVar;
    }

    FragmentState B(String str, FragmentState fragmentState) {
        return fragmentState != null ? (FragmentState) this.f7222c.put(str, fragmentState) : (FragmentState) this.f7222c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f7220a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f7220a) {
            this.f7220a.add(fragment);
        }
        fragment.f6953l = true;
    }

    void b() {
        this.f7221b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f7221b.get(str) != null;
    }

    void d(int i5) {
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                xVar.t(i5);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f7221b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (x xVar : this.f7221b.values()) {
                printWriter.print(str);
                if (xVar != null) {
                    Fragment k5 = xVar.k();
                    printWriter.println(k5);
                    k5.i(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f7220a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i5 = 0; i5 < size; i5++) {
                Fragment fragment = (Fragment) this.f7220a.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        x xVar = (x) this.f7221b.get(str);
        if (xVar != null) {
            return xVar.k();
        }
        return null;
    }

    Fragment g(int i5) {
        for (int size = this.f7220a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f7220a.get(size);
            if (fragment != null && fragment.f6932a1 == i5) {
                return fragment;
            }
        }
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                Fragment k5 = xVar.k();
                if (k5.f6932a1 == i5) {
                    return k5;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f7220a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f7220a.get(size);
                if (fragment != null && str.equals(fragment.f6936c1)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                Fragment k5 = xVar.k();
                if (str.equals(k5.f6936c1)) {
                    return k5;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment k5;
        for (x xVar : this.f7221b.values()) {
            if (xVar != null && (k5 = xVar.k().k(str)) != null) {
                return k5;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f6952k1;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f7220a.indexOf(fragment);
        for (int i5 = indexOf - 1; i5 >= 0; i5--) {
            Fragment fragment2 = (Fragment) this.f7220a.get(i5);
            if (fragment2.f6952k1 == viewGroup && (view2 = fragment2.f6954l1) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f7220a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f7220a.get(indexOf);
            if (fragment3.f6952k1 == viewGroup && (view = fragment3.f6954l1) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                arrayList.add(xVar);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                arrayList.add(xVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    ArrayList m() {
        return new ArrayList(this.f7222c.values());
    }

    x n(String str) {
        return (x) this.f7221b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f7220a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f7220a) {
            arrayList = new ArrayList(this.f7220a);
        }
        return arrayList;
    }

    v p() {
        return this.f7223d;
    }

    FragmentState q(String str) {
        return (FragmentState) this.f7222c.get(str);
    }

    void r(x xVar) {
        Fragment k5 = xVar.k();
        if (c(k5.f6941f)) {
            return;
        }
        this.f7221b.put(k5.f6941f, xVar);
        if (k5.f6944g1) {
            if (k5.f6942f1) {
                this.f7223d.e(k5);
            } else {
                this.f7223d.o(k5);
            }
            k5.f6944g1 = false;
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + k5);
        }
    }

    void s(x xVar) {
        Fragment k5 = xVar.k();
        if (k5.f6942f1) {
            this.f7223d.o(k5);
        }
        if (((x) this.f7221b.put(k5.f6941f, null)) != null && FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k5);
        }
    }

    void t() {
        ArrayList arrayList = this.f7220a;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            x xVar = (x) this.f7221b.get(((Fragment) obj).f6941f);
            if (xVar != null) {
                xVar.m();
            }
        }
        for (x xVar2 : this.f7221b.values()) {
            if (xVar2 != null) {
                xVar2.m();
                Fragment k5 = xVar2.k();
                if (k5.f6964v && !k5.d0()) {
                    if (k5.f6966w && !this.f7222c.containsKey(k5.f6941f)) {
                        xVar2.r();
                    }
                    s(xVar2);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f7220a) {
            this.f7220a.remove(fragment);
        }
        fragment.f6953l = false;
    }

    void v() {
        this.f7221b.clear();
    }

    void w(List list) {
        this.f7220a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment f5 = f(str);
                if (f5 == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + f5);
                }
                a(f5);
            }
        }
    }

    void x(ArrayList arrayList) {
        this.f7222c.clear();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            FragmentState fragmentState = (FragmentState) obj;
            this.f7222c.put(fragmentState.f7085b, fragmentState);
        }
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f7221b.size());
        for (x xVar : this.f7221b.values()) {
            if (xVar != null) {
                Fragment k5 = xVar.k();
                xVar.r();
                arrayList.add(k5.f6941f);
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k5 + ": " + k5.f6933b);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f7220a) {
            try {
                if (this.f7220a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f7220a.size());
                ArrayList arrayList2 = this.f7220a;
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.f6941f);
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f6941f + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
