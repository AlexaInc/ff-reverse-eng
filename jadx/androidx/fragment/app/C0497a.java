package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import java.io.PrintWriter;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0497a extends z implements FragmentManager.k {

    /* renamed from: t, reason: collision with root package name */
    final FragmentManager f7098t;

    /* renamed from: u, reason: collision with root package name */
    boolean f7099u;

    /* renamed from: v, reason: collision with root package name */
    int f7100v;

    /* renamed from: w, reason: collision with root package name */
    boolean f7101w;

    C0497a(FragmentManager fragmentManager) {
        super(fragmentManager.q0(), fragmentManager.s0() != null ? fragmentManager.s0().j().getClassLoader() : null);
        this.f7100v = -1;
        this.f7101w = false;
        this.f7098t = fragmentManager;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7232i) {
            return true;
        }
        this.f7098t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.z
    public int g() {
        return r(false);
    }

    @Override // androidx.fragment.app.z
    public int h() {
        return r(true);
    }

    @Override // androidx.fragment.app.z
    public void i() {
        k();
        this.f7098t.a0(this, false);
    }

    @Override // androidx.fragment.app.z
    public void j() {
        k();
        this.f7098t.a0(this, true);
    }

    @Override // androidx.fragment.app.z
    void l(int i5, Fragment fragment, String str, int i6) {
        super.l(i5, fragment, str, i6);
        fragment.f6924W0 = this.f7098t;
    }

    @Override // androidx.fragment.app.z
    public z m(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f6924W0;
        if (fragmentManager == null || fragmentManager == this.f7098t) {
            return super.m(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void q(int i5) {
        if (this.f7232i) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i5);
            }
            int size = this.f7226c.size();
            for (int i6 = 0; i6 < size; i6++) {
                z.a aVar = (z.a) this.f7226c.get(i6);
                Fragment fragment = aVar.f7244b;
                if (fragment != null) {
                    fragment.f6929Z += i5;
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f7244b + " to " + aVar.f7244b.f6929Z);
                    }
                }
            }
        }
    }

    int r(boolean z5) {
        if (this.f7099u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new E("FragmentManager"));
            s("  ", printWriter);
            printWriter.close();
        }
        this.f7099u = true;
        if (this.f7232i) {
            this.f7100v = this.f7098t.k();
        } else {
            this.f7100v = -1;
        }
        this.f7098t.X(this, z5);
        return this.f7100v;
    }

    public void s(String str, PrintWriter printWriter) {
        t(str, printWriter, true);
    }

    public void t(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7234k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f7100v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f7099u);
            if (this.f7231h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7231h));
            }
            if (this.f7227d != 0 || this.f7228e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7227d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7228e));
            }
            if (this.f7229f != 0 || this.f7230g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7229f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7230g));
            }
            if (this.f7235l != 0 || this.f7236m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7235l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f7236m);
            }
            if (this.f7237n != 0 || this.f7238o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7237n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7238o);
            }
        }
        if (this.f7226c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f7226c.size();
        for (int i5 = 0; i5 < size; i5++) {
            z.a aVar = (z.a) this.f7226c.get(i5);
            switch (aVar.f7243a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f7243a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i5);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f7244b);
            if (z5) {
                if (aVar.f7246d != 0 || aVar.f7247e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7246d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7247e));
                }
                if (aVar.f7248f != 0 || aVar.f7249g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7248f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7249g));
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f7100v >= 0) {
            sb.append(" #");
            sb.append(this.f7100v);
        }
        if (this.f7234k != null) {
            sb.append(" ");
            sb.append(this.f7234k);
        }
        sb.append("}");
        return sb.toString();
    }

    void u() {
        int size = this.f7226c.size();
        for (int i5 = 0; i5 < size; i5++) {
            z.a aVar = (z.a) this.f7226c.get(i5);
            Fragment fragment = aVar.f7244b;
            if (fragment != null) {
                fragment.f6966w = this.f7101w;
                fragment.D1(false);
                fragment.C1(this.f7231h);
                fragment.G1(this.f7239p, this.f7240q);
            }
            switch (aVar.f7243a) {
                case 1:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, false);
                    this.f7098t.h(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7243a);
                case 3:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.X0(fragment);
                    break;
                case 4:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.C0(fragment);
                    break;
                case 5:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, false);
                    this.f7098t.j1(fragment);
                    break;
                case 6:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.v(fragment);
                    break;
                case 7:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, false);
                    this.f7098t.m(fragment);
                    break;
                case 8:
                    this.f7098t.h1(fragment);
                    break;
                case 9:
                    this.f7098t.h1(null);
                    break;
                case 10:
                    this.f7098t.g1(fragment, aVar.f7251i);
                    break;
            }
        }
    }

    void v() {
        for (int size = this.f7226c.size() - 1; size >= 0; size--) {
            z.a aVar = (z.a) this.f7226c.get(size);
            Fragment fragment = aVar.f7244b;
            if (fragment != null) {
                fragment.f6966w = this.f7101w;
                fragment.D1(true);
                fragment.C1(FragmentManager.c1(this.f7231h));
                fragment.G1(this.f7240q, this.f7239p);
            }
            switch (aVar.f7243a) {
                case 1:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, true);
                    this.f7098t.X0(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7243a);
                case 3:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.h(fragment);
                    break;
                case 4:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.j1(fragment);
                    break;
                case 5:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, true);
                    this.f7098t.C0(fragment);
                    break;
                case 6:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.m(fragment);
                    break;
                case 7:
                    fragment.y1(aVar.f7246d, aVar.f7247e, aVar.f7248f, aVar.f7249g);
                    this.f7098t.f1(fragment, true);
                    this.f7098t.v(fragment);
                    break;
                case 8:
                    this.f7098t.h1(null);
                    break;
                case 9:
                    this.f7098t.h1(fragment);
                    break;
                case 10:
                    this.f7098t.g1(fragment, aVar.f7250h);
                    break;
            }
        }
    }

    Fragment w(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i5 = 0;
        while (i5 < this.f7226c.size()) {
            z.a aVar = (z.a) this.f7226c.get(i5);
            int i6 = aVar.f7243a;
            if (i6 != 1) {
                if (i6 == 2) {
                    Fragment fragment3 = aVar.f7244b;
                    int i7 = fragment3.f6934b1;
                    boolean z5 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = (Fragment) arrayList.get(size);
                        if (fragment4.f6934b1 == i7) {
                            if (fragment4 == fragment3) {
                                z5 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f7226c.add(i5, new z.a(9, fragment4, true));
                                    i5++;
                                    fragment2 = null;
                                }
                                z.a aVar2 = new z.a(3, fragment4, true);
                                aVar2.f7246d = aVar.f7246d;
                                aVar2.f7248f = aVar.f7248f;
                                aVar2.f7247e = aVar.f7247e;
                                aVar2.f7249g = aVar.f7249g;
                                this.f7226c.add(i5, aVar2);
                                arrayList.remove(fragment4);
                                i5++;
                            }
                        }
                    }
                    if (z5) {
                        this.f7226c.remove(i5);
                        i5--;
                    } else {
                        aVar.f7243a = 1;
                        aVar.f7245c = true;
                        arrayList.add(fragment3);
                    }
                } else if (i6 == 3 || i6 == 6) {
                    arrayList.remove(aVar.f7244b);
                    Fragment fragment5 = aVar.f7244b;
                    if (fragment5 == fragment2) {
                        this.f7226c.add(i5, new z.a(9, fragment5));
                        i5++;
                        fragment2 = null;
                    }
                } else if (i6 != 7) {
                    if (i6 == 8) {
                        this.f7226c.add(i5, new z.a(9, fragment2, true));
                        aVar.f7245c = true;
                        i5++;
                        fragment2 = aVar.f7244b;
                    }
                }
                i5++;
            }
            arrayList.add(aVar.f7244b);
            i5++;
        }
        return fragment2;
    }

    public String x() {
        return this.f7234k;
    }

    public void y() {
        if (this.f7242s != null) {
            for (int i5 = 0; i5 < this.f7242s.size(); i5++) {
                ((Runnable) this.f7242s.get(i5)).run();
            }
            this.f7242s = null;
        }
    }

    Fragment z(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f7226c.size() - 1; size >= 0; size--) {
            z.a aVar = (z.a) this.f7226c.get(size);
            int i5 = aVar.f7243a;
            if (i5 != 1) {
                if (i5 != 3) {
                    switch (i5) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f7244b;
                            break;
                        case 10:
                            aVar.f7251i = aVar.f7250h;
                            break;
                    }
                }
                arrayList.add(aVar.f7244b);
            }
            arrayList.remove(aVar.f7244b);
        }
        return fragment;
    }
}
