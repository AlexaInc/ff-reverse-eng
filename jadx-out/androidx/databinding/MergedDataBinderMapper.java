package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MergedDataBinderMapper extends androidx.databinding.e {

    /* renamed from: a, reason: collision with root package name */
    private java.util.Set f9321a = new java.util.HashSet();

    /* renamed from: b, reason: collision with root package name */
    private java.util.List f9322b = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private java.util.List f9323c = new java.util.concurrent.CopyOnWriteArrayList();

    private boolean e() {
        boolean z9 = false;
        for (java.lang.String str : this.f9323c) {
            try {
                java.lang.Class<?> cls = java.lang.Class.forName(str);
                if (androidx.databinding.e.class.isAssignableFrom(cls)) {
                    d((androidx.databinding.e) cls.newInstance());
                    this.f9323c.remove(str);
                    z9 = true;
                }
            } catch (java.lang.ClassNotFoundException unused) {
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e9);
            } catch (java.lang.InstantiationException e10) {
                android.util.Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e10);
            }
        }
        return z9;
    }

    @Override // androidx.databinding.e
    public androidx.databinding.n b(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, int i9) {
        java.util.Iterator it = this.f9322b.iterator();
        while (it.hasNext()) {
            androidx.databinding.n b9 = ((androidx.databinding.e) it.next()).b(dataBindingComponent, view, i9);
            if (b9 != null) {
                return b9;
            }
        }
        if (e()) {
            return b(dataBindingComponent, view, i9);
        }
        return null;
    }

    @Override // androidx.databinding.e
    public androidx.databinding.n c(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View[] viewArr, int i9) {
        java.util.Iterator it = this.f9322b.iterator();
        while (it.hasNext()) {
            androidx.databinding.n c9 = ((androidx.databinding.e) it.next()).c(dataBindingComponent, viewArr, i9);
            if (c9 != null) {
                return c9;
            }
        }
        if (e()) {
            return c(dataBindingComponent, viewArr, i9);
        }
        return null;
    }

    public void d(androidx.databinding.e eVar) {
        if (this.f9321a.add(eVar.getClass())) {
            this.f9322b.add(eVar);
            java.util.Iterator it = eVar.a().iterator();
            while (it.hasNext()) {
                d((androidx.databinding.e) it.next());
            }
        }
    }
}
