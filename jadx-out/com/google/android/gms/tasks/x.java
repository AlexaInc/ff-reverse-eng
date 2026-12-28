package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class x {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f19932a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private java.util.Queue f19933b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19934c;

    x() {
    }

    public final void a(com.google.android.gms.tasks.w wVar) {
        synchronized (this.f19932a) {
            try {
                if (this.f19933b == null) {
                    this.f19933b = new java.util.ArrayDeque();
                }
                this.f19933b.add(wVar);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void b(com.google.android.gms.tasks.Task task) {
        com.google.android.gms.tasks.w wVar;
        synchronized (this.f19932a) {
            if (this.f19933b != null && !this.f19934c) {
                this.f19934c = true;
                while (true) {
                    synchronized (this.f19932a) {
                        try {
                            wVar = (com.google.android.gms.tasks.w) this.f19933b.poll();
                            if (wVar == null) {
                                this.f19934c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    wVar.b(task);
                }
            }
        }
    }
}
