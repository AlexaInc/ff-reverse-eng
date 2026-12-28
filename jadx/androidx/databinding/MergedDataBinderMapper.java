package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MergedDataBinderMapper extends e {

    /* renamed from: a, reason: collision with root package name */
    private Set f6355a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private List f6356b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private List f6357c = new CopyOnWriteArrayList();

    private boolean e() {
        boolean z5 = false;
        for (String str : this.f6357c) {
            try {
                Class<?> cls = Class.forName(str);
                if (e.class.isAssignableFrom(cls)) {
                    d((e) cls.newInstance());
                    this.f6357c.remove(str);
                    z5 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e5) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e5);
            } catch (InstantiationException e6) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e6);
            }
        }
        return z5;
    }

    @Override // androidx.databinding.e
    public n b(DataBindingComponent dataBindingComponent, View view, int i5) {
        Iterator it = this.f6356b.iterator();
        while (it.hasNext()) {
            n b5 = ((e) it.next()).b(dataBindingComponent, view, i5);
            if (b5 != null) {
                return b5;
            }
        }
        if (e()) {
            return b(dataBindingComponent, view, i5);
        }
        return null;
    }

    @Override // androidx.databinding.e
    public n c(DataBindingComponent dataBindingComponent, View[] viewArr, int i5) {
        Iterator it = this.f6356b.iterator();
        while (it.hasNext()) {
            n c5 = ((e) it.next()).c(dataBindingComponent, viewArr, i5);
            if (c5 != null) {
                return c5;
            }
        }
        if (e()) {
            return c(dataBindingComponent, viewArr, i5);
        }
        return null;
    }

    public void d(e eVar) {
        if (this.f6355a.add(eVar.getClass())) {
            this.f6356b.add(eVar);
            Iterator it = eVar.a().iterator();
            while (it.hasNext()) {
                d((e) it.next());
            }
        }
    }
}
