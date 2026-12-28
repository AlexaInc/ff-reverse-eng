package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x3.AbstractC2481h;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B extends AbstractC2481h {

    /* renamed from: b, reason: collision with root package name */
    private final List f16791b;

    private B(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment);
        this.f16791b = new ArrayList();
        this.f23979a.d("TaskOnStopCallback", this);
    }

    public static B l(Activity activity) {
        B b5;
        LifecycleFragment c5 = AbstractC2481h.c(activity);
        synchronized (c5) {
            try {
                b5 = (B) c5.a("TaskOnStopCallback", B.class);
                if (b5 == null) {
                    b5 = new B(c5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b5;
    }

    @Override // x3.AbstractC2481h
    public final void k() {
        synchronized (this.f16791b) {
            try {
                Iterator it = this.f16791b.iterator();
                while (it.hasNext()) {
                    w wVar = (w) ((WeakReference) it.next()).get();
                    if (wVar != null) {
                        wVar.a();
                    }
                }
                this.f16791b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(w wVar) {
        synchronized (this.f16791b) {
            this.f16791b.add(new WeakReference(wVar));
        }
    }
}
