package x3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k0 extends Fragment implements LifecycleFragment {

    /* renamed from: H1, reason: collision with root package name */
    private static final WeakHashMap f23988H1 = new WeakHashMap();

    /* renamed from: G1, reason: collision with root package name */
    private final j0 f23989G1 = new j0();

    public static k0 J1(AbstractActivityC0504h abstractActivityC0504h) {
        k0 k0Var;
        FragmentManager g02 = abstractActivityC0504h.g0();
        WeakHashMap weakHashMap = f23988H1;
        WeakReference weakReference = (WeakReference) weakHashMap.get(abstractActivityC0504h);
        if (weakReference != null && (k0Var = (k0) weakReference.get()) != null) {
            return k0Var;
        }
        try {
            k0 k0Var2 = (k0) g02.g0("SLifecycleFragmentImpl");
            if (k0Var2 == null || k0Var2.g0()) {
                k0Var2 = new k0();
                g02.n().d(k0Var2, "SLifecycleFragmentImpl").h();
            }
            weakHashMap.put(abstractActivityC0504h, new WeakReference(k0Var2));
            return k0Var2;
        } catch (ClassCastException e5) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void L0() {
        super.L0();
        this.f23989G1.e();
    }

    @Override // androidx.fragment.app.Fragment
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        this.f23989G1.g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void N0() {
        super.N0();
        this.f23989G1.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void O0() {
        super.O0();
        this.f23989G1.h();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final AbstractC2481h a(String str, Class cls) {
        return this.f23989G1.a(str, cls);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final Activity c() {
        return n();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void d(String str, AbstractC2481h abstractC2481h) {
        this.f23989G1.b(str, abstractC2481h);
    }

    @Override // androidx.fragment.app.Fragment
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        this.f23989G1.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void l0(int i5, int i6, Intent intent) {
        super.l0(i5, i6, intent);
        this.f23989G1.f(i5, i6, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void q0(Bundle bundle) {
        super.q0(bundle);
        this.f23989G1.c(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void v0() {
        super.v0();
        this.f23989G1.i();
    }
}
