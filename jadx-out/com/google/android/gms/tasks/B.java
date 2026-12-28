package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class B extends x3.AbstractC3425h {

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f19874b;

    private B(com.google.android.gms.common.api.internal.LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment);
        this.f19874b = new java.util.ArrayList();
        this.f32244a.d("TaskOnStopCallback", this);
    }

    public static com.google.android.gms.tasks.B l(android.app.Activity activity) {
        com.google.android.gms.tasks.B b9;
        com.google.android.gms.common.api.internal.LifecycleFragment c9 = x3.AbstractC3425h.c(activity);
        synchronized (c9) {
            try {
                b9 = (com.google.android.gms.tasks.B) c9.a("TaskOnStopCallback", com.google.android.gms.tasks.B.class);
                if (b9 == null) {
                    b9 = new com.google.android.gms.tasks.B(c9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return b9;
    }

    @Override // x3.AbstractC3425h
    public final void k() {
        synchronized (this.f19874b) {
            try {
                java.util.Iterator it = this.f19874b.iterator();
                while (it.hasNext()) {
                    com.google.android.gms.tasks.w wVar = (com.google.android.gms.tasks.w) ((java.lang.ref.WeakReference) it.next()).get();
                    if (wVar != null) {
                        wVar.a();
                    }
                }
                this.f19874b.clear();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void m(com.google.android.gms.tasks.w wVar) {
        synchronized (this.f19874b) {
            this.f19874b.add(new java.lang.ref.WeakReference(wVar));
        }
    }
}
