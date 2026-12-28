package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h0 extends android.app.Fragment implements com.google.android.gms.common.api.internal.LifecycleFragment {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.WeakHashMap f32245b = new java.util.WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final x3.j0 f32246a = new x3.j0();

    public static x3.h0 b(android.app.Activity activity) {
        x3.h0 h0Var;
        java.util.WeakHashMap weakHashMap = f32245b;
        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (h0Var = (x3.h0) weakReference.get()) != null) {
            return h0Var;
        }
        try {
            x3.h0 h0Var2 = (x3.h0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (h0Var2 == null || h0Var2.isRemoving()) {
                h0Var2 = new x3.h0();
                activity.getFragmentManager().beginTransaction().add(h0Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new java.lang.ref.WeakReference(h0Var2));
            return h0Var2;
        } catch (java.lang.ClassCastException e9) {
            throw new java.lang.IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e9);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final x3.AbstractC3425h a(java.lang.String str, java.lang.Class cls) {
        return this.f32246a.a(str, cls);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final android.app.Activity c() {
        return getActivity();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleFragment
    public final void d(java.lang.String str, x3.AbstractC3425h abstractC3425h) {
        this.f32246a.b(str, abstractC3425h);
    }

    @Override // android.app.Fragment
    public final void dump(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f32246a.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i9, int i10, android.content.Intent intent) {
        super.onActivityResult(i9, i10, intent);
        this.f32246a.f(i9, i10, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        this.f32246a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f32246a.i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f32246a.e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f32246a.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f32246a.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f32246a.h();
    }
}
